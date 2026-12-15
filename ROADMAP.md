# MedBook: learn the META MED backend stack by building one project

A project-first roadmap built from `docs/java_job_interview.md`, the JobsGo Back-End Developer JD for META MED.
You build one healthcare booking platform called **MedBook**. Every JD requirement gets built into it, then you explain it out loud.
Section references like **§2.5** point back to `java_job_interview.md`. Lab IDs (L1-L12) and question IDs (Q82-Q142) come from that file too.

> **Deadline check.** Applications for the JD close on **06/01/2027**, and today is 14/12/2026. That leaves 23 days.
> The full roadmap is about 66 hours, roughly 7 weeks at 10 h/week. You can't finish it before the deadline, so split it:
> - **Before you apply (by about 04/01/2027):** M0, M-0.5, M1-M4, about 40 h (pace: about 2 h/day). M-0.5 was added after a 5/30 diagnostic quiz; to keep the dates, M2 step 7 and M4 steps 5-6 moved to after you apply. That covers the core JD stack: Quarkus, MongoDB, Mutiny and Vert.x. Put the repo link in your CV.
> - **After you apply, while you wait for the interview:** M5-M9.

---

## Part A. How to learn with this roadmap

### A.1 The loop for every milestone

```
1. READ      the § sections listed for the milestone          (20-40 min)
2. PREDICT   write 3 lines in NOTES.md: "I think X works like..." (5 min)
3. BUILD     the milestone by hand, following the steps          (most of the time)
4. BREAK     the "break it" exercise; watch what fails and why  (30 min)
5. MEASURE   record the numbers in the README                    (15 min)
6. EXPLAIN   answer the listed Q-numbers out loud, no notes      (30 min)
7. TICK      the "done when" boxes; commit                       (5 min)
```

**Why this order works:** if you read and then copy, the knowledge fades within a few days. Predicting first gives you something concrete to be wrong about. Breaking things on purpose shows you the failure modes interviewers ask about ("what happens if you block the event loop?"). Measuring gives you real numbers for your CV, and the JD file insists you only put numbers you actually measured on it.

### A.2 Rules for Claude Code: tutor, not author

The danger is that Claude Code writes MedBook for you and you learn nothing. Use this split:

| Claude Code MAY write | YOU must write |
| --- | --- |
| `docker-compose.yml`, k8s YAML, GitLab CI YAML, k6 scripts, Keycloak realm JSON | Every REST resource, service, verticle, Mutiny pipeline |
| Test data generators and seed scripts | Mongo schema, indexes, aggregation pipelines |
| README tables you dictate | Outbox, saga, idempotency and lock logic |
| Explanations, quizzes, code review | Answers to the Q-numbers |

Rule of thumb: if the code is the **concept you're learning**, write it yourself. If it's **plumbing around the concept**, delegate it.

### A.3 Put this `CLAUDE.md` in the MedBook repo root (do this in M0)

This file makes every Claude Code session in the repo run in tutor mode automatically:

```markdown
# MedBook: tutor mode

I am learning Quarkus, Vert.x, Mutiny and MongoDB for a job interview.
Learning matters more than finished code.

## How to help me
- Do NOT write code in src/main unless I say "write it".
  Give hints first, then pseudocode, then code, one level per time I ask.
- When I ask "why", answer with: the mechanism, then a 5-line example,
  then the failure mode (what breaks if done wrong).
- For every reactive method, tell me which thread it runs on
  (event loop / worker / virtual thread) and why.
- When reviewing, list problems ranked by severity; do not fix them.
- You MAY write: docker-compose, k8s/CI YAML, k6 scripts, seed data, Keycloak realm JSON.

## Comment protocol (I leave these in code)
- `// ASK: <question>`  -> answer in chat, quote file:line, do not edit code.
- `// CHECK:`           -> review the code below it for bugs and thread safety.
- `// QUIZ:`            -> ask me 3 questions about the code below, wait for my answers, then grade them.
- `// TODO(me):`        -> mine to do; never implement it.

## Stack
Java 21+, Quarkus (current major; check migration guide), Vert.x 5, MongoDB,
PostgreSQL, Kafka, RabbitMQ, Redis, Keycloak, Docker, kind, GitLab CI, Argo CD.
```

### A.4 The comment protocol in practice

While you code, leave questions where they come up instead of breaking your focus:

```java
@GET @Path("/{id}")
public Uni<AppointmentDto> get(@RestPath String id) {
  // ASK: this returns Uni, so is it on the event loop? What if repo.findById blocks?
  return repo.findById(new ObjectId(id))
      // CHECK: is the null handling correct here?
      .onItem().ifNull().failWith(NotFoundException::new)
      .map(AppointmentDto::from);
}
```

Then run one prompt to collect them all:

```
Find every ASK, CHECK and QUIZ comment under services/ and handle each per CLAUDE.md. Group answers by file.
```

After you understand an answer, delete the `ASK` comment and write the insight in `NOTES.md` in your own words. That rewrite is where the learning happens.

### A.5 Prompts you'll reuse

| When | Prompt |
| --- | --- |
| Before reading a § | `Read java_job_interview.md §2.1-2.2. I come from Node.js/TypeScript and know Spring only vaguely. Explain the event loop using Node comparisons, point out where Vert.x differs from Node, then ask me 3 questions. Wait for my answers.` |
| Stuck while building | `I'm stuck on <X>. Here's what I tried: <Y>. Give me a hint only, not code.` |
| After building | `/code-review` or `Review services/appointment for blocking calls on I/O threads. Rank problems by severity. Don't fix them.` |
| Interview drill | `Ask me Q92-Q101 from java_job_interview.md one at a time. Grade each answer 1-5 against the reference answer and tell me what I missed.` |
| Daily recall | `level up`. Your learning-coach skill can quiz you on yesterday's milestone. |

---

## Part B. The project

### B.1 What MedBook is

It's a small version of a META MED product (similar to "You Med" appointment booking): patients book doctor slots, pay a deposit, and get notified, and every action is audited for privacy compliance.

```mermaid
flowchart LR
  C[Client / Postman] -->|JWT from Keycloak| AP[appointment-service<br/>Quarkus + Mutiny + MongoDB]
  C --> PS[patient-service<br/>Quarkus + Panache + PostgreSQL]
  AP -->|REST client: timeout/retry/CB| PS
  AP -->|outbox -> Kafka| K[(Kafka)]
  K --> PAY[payment-service<br/>Quarkus, fake gateway]
  PAY -->|result event| K
  K --> AU[audit-service<br/>pure Vert.x 5 + MongoDB]
  AP -->|RabbitMQ| N[notification worker]
  AP --> R[(Redis: cache, rate limit, lock)]
  KC[Keycloak] -.-> AP & PS & AU
  subgraph Ops
    OT[OTel Collector -> Tempo/Jaeger, Prometheus, Grafana, Loki]
    CI[GitLab CI -> Argo CD -> kind]
  end
```

**Why these service choices:**

| Service | Tech | Why this tech here |
| --- | --- | --- |
| patient-service | Quarkus + Panache + Postgres (blocking, virtual threads) | Simple CRUD on relational data. It's the easiest first Quarkus service and shows you can mix blocking and reactive code. |
| appointment-service | Quarkus REST + Mutiny + Mongo (reactive) | It sees the most traffic, has flexible documents (slots, notes), and is where the JD's reactive emphasis matters. |
| payment-service | Quarkus + Reactive Messaging | Gives the saga a participant that can fail. |
| audit-service | **pure Vert.x 5**, no Quarkus | The JD asks for verticles, the event bus and Vert.x clients directly, and Quarkus hides those. This service proves you know the layer underneath. |

### B.2 Repo layout

```
medbook/
  CLAUDE.md  NOTES.md  README.md
  docker-compose.yml          # Postgres, Mongo, Kafka, RabbitMQ, Redis, Keycloak
  labs/java-bridge/           # M-0.5 exercises (plain Maven + JUnit 5)
  services/
    patient-service/
    appointment-service/
    payment-service/
    audit-service/
  deploy/                     # k8s manifests (watched by Argo CD), added in M8
  load/                       # k6 scripts
  docs/adr/                   # architecture decision records
```

Make the repo **public on GitHub or GitLab** from day 1. The README with measured numbers is what you show the interviewer.

### B.3 Milestone map

| # | Milestone | JD items proved | Labs | Hours | Cumulative |
| --- | --- | --- | --- | --- | --- |
| M0 | Setup | Git, Docker | - | 2 | 2 |
| M-0.5 | Java bridge | Java 21, concurrency, CompletableFuture, virtual threads, DI/proxy, JPA basics | - | 10 | 12 |
| M1 | patient-service | Quarkus REST, Panache, CDI, MicroProfile Health, tests | L1, L2 | 7 | 19 |
| M2 | appointment-service on MongoDB | Mongo schema, index, explain, aggregation | L6 | 6.5 | 25.5 |
| M3 | Go reactive with Mutiny | Uni/Multi, event-loop rules, fixing blocking code | L3, L5 | 8 | 33.5 |
| M4 | audit-service in pure Vert.x 5 | verticle, event bus, Vert.x Kafka/Mongo client | L4 | 7 | **40.5 (apply here)** |
| M4+ | Deferred extras | M2 aggregation, M4 worker verticle + 4 instances | - | 3.5 | 44 |
| M5 | Security and privacy | JWT, OAuth2/OIDC, encryption, healthcare data | L7 | 6 | 50 |
| M6 | Distributed patterns | Saga, outbox, idempotency, FT, Redis, RabbitMQ | L8, L12 | 11 | 61 |
| M7 | Observability | tracing, central logging, Prometheus/Grafana | L11 | 4 | 65 |
| M8 | Ship it | GraalVM native, K8s, GitLab CI, Argo CD | L9, L10 | 7 | 72 |
| M9 | Interview packaging | Clean Architecture, patterns, Scrum, STAR, mocks | - | 5 | 77 |

---

## Part C. Milestones

Each milestone follows the same structure: **Goal → Concepts (read first) → Build steps → Break it → Done when → Explain (Qs) → Claude Code prompts**.

---

### M0. Setup (2 h)

**Goal:** a repo where every infrastructure dependency starts with one command and Claude Code runs in tutor mode.

**Build steps**
1. Install the JDK (21+, or 25 if the Quarkus version you pick supports it), the Quarkus CLI (`brew install quarkusio/tap/quarkus`), Docker, and `mongosh`.
2. Create the `medbook/` layout from B.2, add the `CLAUDE.md` from A.3, and create an empty `NOTES.md`.
3. Ask Claude Code to write `docker-compose.yml` (allowed, it's plumbing):
   ```
   Write docker-compose.yml for medbook: Postgres 17, MongoDB 8 as a single-node replica set
   (needed for transactions), Kafka in KRaft mode, RabbitMQ with management UI, Redis 7,
   Keycloak in dev mode. Add healthchecks. Explain why Mongo needs a replica set for transactions.
   ```
4. Run `docker compose up -d`, then `docker compose ps`. All services should be healthy.

**Why the replica set matters:** MongoDB transactions need the oplog, which only exists on a replica set. Learning this now saves you a confusing error in M6.

**Done when:** [ ] compose is healthy [ ] repo is public [ ] first commit pushed.

---

### M-0.5. Java bridge: the gaps a Node/TS developer brings (10 h)

**Why this exists:** a diagnostic quiz on 15/12/2026 scored 5/30. The weak spots were shared-memory concurrency, Java 17-21 syntax, `CompletableFuture`, virtual threads, and the DI/proxy/transaction mechanism. M1-M4 assume all of these. TypeScript knowledge transfers well (sealed types map to discriminated unions), so lean on Node analogies.

**Goal:** you can predict which thread runs a piece of code, spot a race condition, and read modern Java without stopping.

**Where the code goes:** `labs/java-bridge/`, a plain Maven project with JUnit 5. No framework except in step 5.

**Explained: what Node never taught you**
- **Many threads share one heap.** In Node, one thread runs your JS, so `counter++` is safe. In Java, a singleton bean is hit by many threads at once. `counter++` is read, add, write, so two threads can both read 5 and both write 6. The fix is to keep no mutable state in singletons, or use `AtomicInteger` / concurrent collections.
- **`CompletableFuture` is an eager Promise.** `thenApply` = `.then(x => value)` (map). `thenCompose` = `.then(x => promise)` (flatMap). Java doesn't auto-flatten, so the wrong one gives `CompletableFuture<CompletableFuture<T>>`. `supplyAsync` runs on `ForkJoinPool.commonPool()` unless you pass an executor. Mutiny's `Uni` (M3) is the *lazy* version.
- **Three thread models.** Spring MVC/Tomcat: one platform thread per request, about 200 in the pool, blocking only hurts that request until the pool runs out. Node: one event loop, blocking hurts everyone. Vert.x/Quarkus: a few event loops plus a worker pool, so it has both behaviours depending on where your code runs.
- **Virtual threads.** Cheap JVM-managed threads that unmount from their carrier thread while blocked on I/O. You write blocking code that scales like `await`. They don't help CPU-bound work, they shouldn't be pooled, and on Java 21 blocking inside `synchronized` pins the carrier (fixed in Java 24, JEP 491).
- **Proxies make annotations work.** Spring and Quarkus wrap beans in a proxy, and the proxy opens the transaction for `@Transactional`. In Spring, `this.save()` skips the proxy, so no transaction starts and nothing warns you. Private methods can't be proxied at all. Quarkus ArC supports self-interception, so the same code works there (§1.2).

**Build steps**
1. **Modern syntax (1.5 h).** Model `Patient` as a `record`, and `BookingResult` as `sealed interface` with `Booked`, `SlotTaken` and `Invalid` records. Write a `switch` pattern over it with no `default`. Add a fourth record and read the compile error. Use `stream()` + `Optional` to find the oldest patient.
2. **Maven + JUnit 5 (1 h).** `pom.xml` from scratch, `./mvnw test`, one parameterised test. Map each part to `package.json` / Jest in NOTES.md.
3. **Races (2 h).** (a) A shared `int counter`, 100 tasks on an `ExecutorService`, each doing `counter++` 1000 times. Print the result 5 times. (b) `IntStream.range(0, 10_000).parallel().forEach(list::add)` on an `ArrayList`. Record the sizes. Fix (a) with `AtomicInteger` and (b) with `.boxed().toList()`. Test both fixes.
4. **Async + virtual threads (3 h).** (a) Rewrite a Node `Promise.all` + chained `.then` example with `CompletableFuture`: `supplyAsync`, `thenApply`, `thenCompose`, `allOf`. Print `Thread.currentThread()` in every stage. (b) Run 10,000 tasks that each `Thread.sleep(100)`: first on a fixed pool of 200 platform threads, then on `Executors.newVirtualThreadPerTaskExecutor()`. Record wall-clock time for both. (c) Do a CPU-bound loop on virtual threads and note that nothing gets faster.
5. **DI, proxy and transactions (1.5 h).** A tiny Spring Boot app with H2: `BookingService.book()` calling `this.save()`, where `save` is `@Transactional` and throws after an insert. Check whether the row stays. Then move `save` into another bean and check again. Port the same thing to Quarkus and compare.
6. **JPA basics (1 h).** `Doctor` 1-N `Appointment` with LAZY fetch. Turn on SQL logging, loop over doctors and touch `appointments`, and count the queries (N+1). Fix with `JOIN FETCH`, then with `@BatchSize`. Write the query counts in NOTES.md.

**Break it:** in step 4(b), wrap the `sleep` in `synchronized`, run with `-Djdk.tracePinnedThreads=full` on Java 21 (or read JEP 491 if you're on 24+), and explain the timing change.

**Done when**
- [ ] `./mvnw test` passes in `labs/java-bridge/`
- [ ] NOTES.md: the wrong counts from step 3, the timing table from step 4(b), the query counts from step 6
- [ ] NOTES.md: a 3-column table comparing Node, Spring MVC and Vert.x thread models, in your words
- [ ] You can redo the 10 diagnostic quiz questions and score at least 24/30

**Explain:** Q82 (proxy part), Q85 (N+1 part), Q100 (virtual threads), §2.3 Future/Promise.

**Claude Code prompts**
```
Redo the 10-question Java diagnostic quiz from 15/12, in a new random order and wording. Grade 0-3 each.
```
```
Give me 5 snippets. For each, I say whether it has a race condition and which thread runs it. Then grade me.
```

---

### M1. patient-service: first Quarkus service, the Node → Quarkus bridge (7 h)

**Goal:** a CRUD `Patient` API in Quarkus that you can compare with an Express/NestJS endpoint you already know. Spring comparisons stay in the notes because interviewers ask them (Q82, Q87), but you learn them from §1.2, not from memory.

**Concepts (read first):** §1.1 build-time augmentation, §1.2 Spring ⇄ Quarkus table, §1.3 CDI, §1.4 thread model, §1.5 Panache, §1.6 MicroProfile.

**Explained: what's new compared with Spring**
- **Build-time augmentation.** Spring scans classes and wires beans at *startup*, using reflection. Quarkus does that work at *build time* and generates bytecode, so startup is fast and memory use is low. The cost: features that depend on runtime reflection or classpath scanning have to be declared up front. Interviewers ask this because it's the reason Quarkus exists.
- **CDI scopes.** `@ApplicationScoped` is the default choice: a single instance created lazily behind a *client proxy*. `@Singleton` has no proxy, which makes it slightly faster but impossible to mock with `@InjectMock` in the usual way. `@RequestScoped` gives one instance per request. Compare with Spring: `@Component` is an eager singleton. Compare with NestJS: providers are singletons by default too. In every case a singleton is shared by many threads in Java, so it must hold no mutable state (M-0.5 step 3).
- **Panache.** It comes in two styles. *Active record* (`Patient extends PanacheEntity`, `Patient.findById(id)`) and *repository* (`PatientRepository implements PanacheRepository<Patient>`). Use the **repository** style. It fits Clean Architecture (M9) and is easier to mock.

**Build steps**
1. Create the service:
   `quarkus create app com.medbook:patient-service --extension=rest-jackson,hibernate-orm-panache,jdbc-postgresql,hibernate-validator,smallrye-health,smallrye-openapi`
2. Write `Patient` as an entity (id, fullName, dateOfBirth, phone, nationalId) and `PatientRepository`.
3. Write `PatientResource` with GET list (paged), GET by id, POST, PUT and DELETE. Return plain types, so they run on **worker threads**.
4. Add `@RunOnVirtualThread` to the list endpoint only. Then write in NOTES.md which thread each endpoint runs on.
5. Validation: `@Valid` plus Bean Validation on a DTO. Map errors with an `ExceptionMapper` or `@ServerExceptionMapper`.
6. Tests: `@QuarkusTest` with RestAssured. Don't configure any DB yourself; **Dev Services** starts Postgres through Testcontainers.
7. **L2 comparison:** write the same `GET /patients/{id}` in Express or NestJS (20 lines, in-memory data is fine) and in Quarkus JVM mode. Record start time and RSS for both in the README. Native mode comes in M8.

**Break it:** remove the `@Transactional` from POST and call it. Read the error and write down in NOTES.md why Panache refuses writes outside a transaction.

**Done when**
- [ ] `./mvnw verify` passes with no DB configuration
- [ ] `/q/health/ready` returns UP and `/q/swagger-ui` shows the API
- [ ] README table: Node vs Quarkus (JVM) start time and RSS (measured)
- [ ] NOTES.md: your own Node/NestJS ⇄ Spring ⇄ Quarkus mapping (3 columns, Spring column from §1.2), in your words

**Explain:** Q82-Q91.

**Claude Code prompts**
```
Quiz me on CDI scopes: give 4 scenarios, I pick the scope, you grade.
```
```
Review PatientResource: for each method, tell me which thread runs it and whether that's correct. Don't fix anything.
```

---

### M2. appointment-service on MongoDB (6.5 h)

**Goal:** model appointments in MongoDB correctly, prevent double booking with an index, and show an index speedup with real `explain` numbers.

**Concepts (read first):** §3.1-3.6.

**Explained: thinking in documents**
- **Embed vs reference.** Embed data you always read together and that doesn't grow without limit. Reference data that is shared or unbounded. For MedBook: embed a small `doctorSnapshot {id, name, specialty}` in the appointment, because the booking list shows it without a join. Reference `patientId`, because patients live in another service and DB. Write this as `docs/adr/001-appointment-schema.md`. Interviewers love "why did you embed?".
- **ESR rule for compound indexes: Equality, Sort, Range.** For the query "doctor X's appointments between dates, sorted by start", the index is `{doctorId: 1, start: 1}`: equality first, then the field used for both sort and range. If you put the range field before the equality field, Mongo scans more index keys than needed.
- **Unique index as a concurrency guard.** `{doctorId: 1, start: 1}` with `unique: true` (and a partial filter `status: {$ne: "CANCELLED"}`) means two simultaneous bookings for the same slot can't both succeed. The database enforces it, so you don't need application locks.
- **Reading `explain("executionStats")`.** Compare `totalDocsExamined` with `nReturned`. If 50,000 docs are examined to return 20, the index is missing or wrong. The ideal ratio is close to 1:1. A `COLLSCAN` stage means no index was used; `IXSCAN` means one was.

**Build steps**
1. `quarkus create app com.medbook:appointment-service --extension=rest-jackson,mongodb-panache,smallrye-health`. Start with the **blocking** Panache Mongo API; M3 makes it reactive.
2. Model `Appointment {id, doctorId, doctorSnapshot, patientId, start, end, status, reason, createdAt}`.
3. Ask Claude Code for a seed script with 200k appointments (allowed: seed data).
4. Write the query "doctor's appointments in a date range, sorted". Run `explain` **before** creating any index and record the numbers.
5. Create the ESR index, run `explain` again, and record the new numbers.
6. Create the partial unique index for slots. Write a test that fires 50 parallel bookings at one slot and asserts that **exactly 1** succeeds. Map the duplicate key error to HTTP 409.
7. **(After you apply, M4+.)** Aggregation: "top 5 doctors by completed appointments last month, with average duration", using `$match` → `$group` → `$sort` → `$limit` → `$project`. Put `$match` first so it can use an index.

**Break it:** drop the unique index and re-run the 50-parallel test. Count the double bookings. This is your interview story for "why not check-then-insert in code?" (answer: a race between the check and the insert).

**Done when**
- [ ] README table: `totalDocsExamined / nReturned / ms` before and after the index
- [ ] The concurrency test passes: exactly 1 of 50 succeeds
- [ ] ADR 001 written: embed vs reference, with reasons
- [ ] (M4+, after you apply) Aggregation pipeline with 5 stages and a test

**Explain:** Q102-Q109.

**Claude Code prompts**
```
Here's my schema and my 3 main queries. Don't suggest a design. Ask me 5 questions that expose weaknesses in it.
```
```
// ASK: why does $match before $group matter for index use?
```

---

### M3. Make appointment-service reactive (8 h), the core of the JD

**Goal:** convert appointment-service to non-blocking Mutiny, call patient-service with timeout, retry and fallback, and learn by experiment exactly what blocking the event loop does.

**Concepts (read first):** §1.4 thread dispatch, §2.3 Future/Promise, §2.4 Mutiny, §2.5 detecting blocking, §2.7 reactive vs virtual threads.

**Explained: the one idea you must own**
Quarkus runs on Vert.x. A few **event loop threads** (about 2 × CPU cores) serve *all* requests. Each thread runs a loop: take an event, run its handler *briefly*, then take the next one. If one handler blocks (a JDBC call, `Thread.sleep`, a blocking HTTP call), **every other request queued on that thread waits too**. That's why the symptom is "latency goes up for every endpoint while CPU stays low". Vert.x logs a `Thread blocked` warning once a handler has run longer than 2 s.

In Quarkus REST, a method's **return type picks its thread** (§1.4):
- `Uni`/`Multi` → event loop. You must not block.
- A plain type → worker thread. Blocking is fine.
- `@Blocking`, `@NonBlocking` and `@RunOnVirtualThread` override that default.

**Mutiny in one paragraph.** A `Uni<T>` is a *lazy recipe* that eventually produces one item or a failure. Nothing runs until something subscribes, and Quarkus subscribes for you when you return it. Build pipelines with `.onItem().transform(...)` (sync map), `.onItem().transformToUni(...)` (async flatMap), `.onFailure().recoverWithItem(...)`, `.ifNoItem().after(Duration).fail()` (timeout) and `.onFailure().retry().withBackOff(...).atMost(n)`. Two operators get confused all the time: **`runSubscriptionOn(executor)`** moves the *upstream work* (the subscription) to another thread, which is how you wrap a blocking call. **`emitOn(executor)`** moves the *downstream* processing after the item is emitted.

**Build steps**
1. Switch to `mongodb-panache` reactive (`ReactivePanacheMongoRepository`) and make endpoints return `Uni`.
2. Add a REST client (`@RegisterRestClient`) to patient-service that returns `Uni<PatientDto>`.
3. Booking flow: `validate slot → fetch patient (Uni) → insert appointment (Uni) → return 201`. Use `Uni.combine().all().unis(...)` to fetch the patient and the doctor's schedule **in parallel**.
4. Resilience on the patient call: timeout 1 s, retry 3× with backoff, then fall back to "patient service unavailable, try again" (503). **L5:** unit test each branch with `UniAssertSubscriber`.
5. **L3 blocking lab.** Add a temporary endpoint `GET /lab/slow` that returns `Uni` but calls `Thread.sleep(3000)` inside it.
   - Run k6 with 50 concurrent users hitting `/lab/slow` **and** a normal endpoint. Record p95 for both, plus the `blocked` warning from the log.
   - Fix 1: `@Blocking`. Fix 2: `Uni.createFrom().item(...).runSubscriptionOn(Infrastructure.getDefaultWorkerPool())`. Fix 3: `@RunOnVirtualThread` with a plain return type. Measure p95 after each fix.
6. Write the trade-off table from §2.7 in your own words in NOTES.md, and say why patient-service uses virtual threads while appointment-service uses Mutiny.

**Break it:** step 5 already is the break exercise. Also try calling `.await().indefinitely()` inside a `Uni` endpoint. Read the exception Quarkus throws and write down why it prevents a deadlock.

**Done when**
- [ ] All appointment endpoints return `Uni` with no blocking calls
- [ ] README: p95 table for "blocked / @Blocking / runSubscriptionOn / virtual thread", plus the log excerpt
- [ ] Tests cover the timeout, retry and fallback branches
- [ ] You can draw the event loop on paper and explain the 3 fixes

**Explain:** Q92-Q101.

**Claude Code prompts**
```
I'll paste a Mutiny pipeline. For every operator, tell me which thread runs it. Then ask me to predict what happens if patient-service hangs for 5 s.
```
```
Give me 5 short code snippets. Some block the event loop and some don't. I classify each one, then you grade me.
```

---

### M4. audit-service in pure Vert.x 5 (7 h)

**Goal:** prove you understand the layer under Quarkus: verticles, the event bus, Vert.x clients and worker verticles, with no framework magic.

**Concepts (read first):** §2.1-2.2, §2.6.

**Explained**
- **Verticle.** A deployable unit of code that's bound to **one event loop** for its lifetime. Its handlers always run on that same thread, so the verticle's own state needs no locks, the same way an actor works. To use more cores, deploy *N instances*. Vert.x spreads them over event loops, and HTTP servers on the same port are load-balanced automatically.
- **Event bus.** The verticles' internal messaging system, using addresses as strings. It has three modes: `send` (point to point, one consumer), `publish` (all consumers) and `request` (send and wait for a reply as a `Future`). It decouples the HTTP verticle from the DB-writing verticle, and can be clustered across JVMs.
- **Worker verticle.** It runs on the worker pool, so it *may* block. Use it for a legacy blocking library. In Vert.x 5 you deploy it with `DeploymentOptions().setThreadingModel(ThreadingModel.WORKER)`.
- **Vert.x 5 is Future-based.** The callback-style APIs from Vert.x 4 are gone. You compose with `future.compose(...)`, `.map(...)`, `.recover(...)` and `Future.all(...)`. It's the same idea as `CompletableFuture`, with Vert.x context semantics.

**Build steps**
1. Plain Maven project with `vertx-core`, `vertx-web`, `vertx-kafka-client`, `vertx-mongo-client` and `vertx-junit5`. No Quarkus.
2. **KafkaIngestVerticle** consumes `appointment.events` and **sends** each event over the event bus to `audit.write`.
3. **MongoWriterVerticle** consumes `audit.write` and inserts into Mongo `audit_log` with the reactive Mongo client. It replies with the inserted id.
4. **HttpVerticle** serves `GET /audit?patientId=...&from=...` and queries Mongo. Index `{patientId:1, at:-1}`, following the ESR rule from M2.
5. **(After you apply, M4+.)** **ReportWorkerVerticle** (WORKER) produces a "CSV export" with a deliberately blocking file write. It shows the correct home for blocking code.
6. **(After you apply, M4+.)** Deploy 4 instances of HttpVerticle. In NOTES.md, draw which event loop serves what.
7. Tests with `vertx-junit5` (`VertxTestContext`). Add a test that fails if a blocked-thread warning appears: set `setMaxEventLoopExecuteTime` low and assert that no warning shows up under a burst of load.

**Break it:** do a blocking Mongo-style call (simulate it with `Thread.sleep`) inside MongoWriterVerticle. Watch the HTTP verticle on the *same* event loop slow down while other event loops stay fine. That proves the "one verticle, one thread" model.

**Done when**
- [ ] Event flow works end to end: appointment-service → Kafka → audit-service → Mongo. For now, publish events directly from appointment-service; M6 replaces this with an outbox.
- [ ] `vertx-junit5` tests pass, including the no-blocking test
- [ ] NOTES.md has a diagram of the event loops and verticles, drawn by you (single instance now; redraw with 4 instances in M4+)
- [ ] **Commit, update the README, and apply for the job.** You can now show the whole core stack.

**Explain:** Q92-Q101 again, now with your own audit-service as the example.

**Claude Code prompts**
```
Explain Vert.x context vs event loop vs verticle with a diagram. Then quiz me: "verticle A deployed 4 times, how many threads may run its handlers concurrently?"
```
```
// QUIZ: (above MongoWriterVerticle.start)
```

---

### M5. Security and privacy for health data (6 h)

**Goal:** protect MedBook the way a healthcare company must. That means OIDC login, role checks, encryption of sensitive fields, and no PII in logs.

**Concepts (read first):** §4.1-4.4, §9.1-9.3.

**Explained**
- **OAuth2 vs OIDC.** OAuth2 handles *authorization* ("this app may call the API"). OIDC adds *authentication* on top ("this is who the user is", via the ID token). Your services are **resource servers**: they only *validate* access tokens and never handle passwords.
- **Authorization Code + PKCE.** The browser or mobile app gets a code. The app swaps the code plus a `code_verifier` for tokens, and the verifier proves the same app that started the login is finishing it. This stops stolen codes from being used. It's the current standard for public clients.
- **What a resource server must check on a JWT:** signature (using the JWKS key), `iss`, `aud` (meant for *this* API), `exp`/`nbf`, then roles or scopes. A missing `aud` check is a classic interview trap.
- **Client Credentials** for service-to-service calls (appointment → patient). No user is involved.
- **Envelope encryption.** Encrypt each sensitive field (for example `appointment.reason`, which can reveal a diagnosis) with a per-record *data key* using AES-GCM, and encrypt the data key with a *master key* (KMS). Rotating the master key only re-encrypts data keys, not all the data.
- **Healthcare context (§9).** Vietnam's Personal Data Protection Law has been in force since 01/01/2026, and health data is *sensitive* personal data. Least privilege, audit trails (your M4 audit-service) and minimal logging aren't optional here.

**Build steps**
1. Add `quarkus-oidc` to the Quarkus services. Dev Services starts Keycloak for you. Ask Claude Code for the realm JSON (allowed) with roles `patient`, `doctor`, `admin`, `auditor`.
2. `@RolesAllowed` on endpoints: patients see only *their own* appointments, which you enforce in code by comparing the token `sub` to `patientId`. Doctors see their own schedule, and only `auditor` can call audit-service.
3. audit-service: validate JWTs with the Vert.x `JWTAuth` handler using Keycloak's JWKS.
4. appointment → patient calls use Client Credentials (`quarkus-oidc-client`).
5. Encrypt `reason` with AES-GCM and an envelope key. Use a local master key from config for now, and note that a real deployment would use KMS.
6. Logging: make sure there are no tokens, phone numbers or national IDs in logs. Write a test that captures log output and asserts on it.
7. **L7 table.** Use curl with PKCE to get a token, then try 5 cases: valid, expired, wrong `aud`, tampered signature, wrong role. Record expected vs actual HTTP codes.

**Break it:** turn off the `aud` check and show that a token issued for another client is accepted. That's your story for why the check matters.

**Done when:** [ ] the 5-case table matches expectations [ ] `reason` is encrypted at rest (show the raw doc in mongosh) [ ] the no-PII log test passes.

**Explain:** Q110-Q115, Q140-Q142.

**Claude Code prompts**
```
Act as a security reviewer at a healthcare company. Review my auth setup and data handling against OWASP API Top 10 and Vietnam's personal-data rules. Rank the findings and don't fix anything.
```

---

### M6. Distributed patterns: saga, outbox, idempotency, fault tolerance, Redis, RabbitMQ (11 h)

**Goal:** make booking correct across services while things fail. This is the "distributed systems" heart of the JD.

**Concepts (read first):** §5.1-5.3, §6.1-6.5.

**Explained**
- **Why there's no distributed transaction.** 2PC locks resources across services, and a coordinator crash leaves them stuck. Microservices give up atomicity across services and use *eventual consistency* plus *compensation*.
- **The booking saga (orchestration style):**
  `reserve slot (PENDING)` → `payment: hold deposit` → success: `CONFIRMED` / failure or timeout: **compensate** → `CANCELLED` and release the slot.
  appointment-service is the orchestrator and stores the saga state in the appointment document. The other style is *choreography*, where each service reacts to events with no central coordinator. Know when each fits: orchestration is easier to follow for 3+ steps, choreography has less coupling for 2 steps.
- **Outbox.** The bug it fixes is "saved to DB, then crashed before publishing to Kafka", which loses the event. The fix is to write the event to an `outbox` in the **same atomic write** as the business data, and have a relay publish it later. With Mongo you have a neat option: embed `pendingEvents[]` *inside the appointment document*. A single-document write is atomic without needing a transaction. The relay can poll, or use **change streams** (Mongo's CDC). Know both relay types (§6.3).
- **Idempotency.** Kafka delivers *at least once*, so consumers see duplicates. Every consumer keeps a `processed_events` collection with a unique `eventId`: an insert that fails as a duplicate means "already done, skip". On the API side, accept an `Idempotency-Key` header on POST /appointments and store it in Redis with a TTL.
- **Fault tolerance (MicroProfile FT, §6.4):** `@Timeout`, `@Retry` (only for idempotent operations), `@CircuitBreaker` (CLOSED → OPEN after failures → HALF_OPEN trial → CLOSED), `@Fallback`, `@Bulkhead`. Retries without a circuit breaker amplify outages (a retry storm).
- **Redis.** Use cache-aside for the doctor schedule (with a TTL, and evict on change), a rate limit per patient (INCR + EXPIRE), and a **lock with fencing token** for "close day's schedule". `SET NX PX` alone isn't safe when a process pauses. The fencing token, an increasing number checked by the writer, prevents a stale lock holder from writing.
- **RabbitMQ vs Kafka.** RabbitMQ is a *queue*: a message goes to a consumer and is acked and removed, with routing by exchanges. That fits "send an SMS reminder" tasks. Kafka is a *log*: retained and replayable, with per-partition ordering. That fits domain events and audit. MedBook uses both for those reasons, and saying so in the interview scores well.

**Build steps**
1. payment-service (Quarkus + `messaging-kafka`): consumes `payment.requested` and replies with `payment.succeeded` or `payment.failed`. Inject random failures (20%) and slow responses.
2. appointment-service: saga state machine plus outbox embedded in the appointment doc, and a relay (start with polling, then try change streams).
3. A saga timeout: if there's no payment reply within 30 s, compensate.
4. Idempotent consumers in payment-service and audit-service, plus the `Idempotency-Key` header on the API.
5. `@Timeout/@Retry/@CircuitBreaker/@Fallback` on the patient-service client (migrate from M3's manual Mutiny version and compare the two).
6. Redis: schedule cache, rate limit, and a fencing lock.
7. RabbitMQ: on CONFIRMED, publish a "reminder" message, and have a small worker log a "sent SMS". Add a dead-letter queue.
8. **L8 test:** stop payment-service, book 100 appointments, start it again. Assert in Mongo that no bookings were lost, no deposits were taken twice, and the audit has all events.
9. **L12 chaos:** put toxiproxy in front of patient-service, add latency and then cut the connection, and watch the breaker states through `/q/metrics`.

**Break it:** remove the `processed_events` check and replay the Kafka topic from offset 0. Count the double deposits.

**Done when**
- [ ] The L8 assertions pass (0 lost, 0 duplicates)
- [ ] Chart or screenshot of the breaker going CLOSED → OPEN → HALF_OPEN → CLOSED
- [ ] The saga compensation path has a test
- [ ] ADR 002: why orchestration, and why the embedded outbox

**Explain:** Q116-Q129.

**Claude Code prompts**
```
I'll describe my saga. Play a chaos monkey: name 5 failure timings (crash after X, before Y) and I'll explain what my code does in each. Grade me.
```
```
// CHECK: (above the outbox relay loop)
```

---

### M7. Observability (4 h)

**Goal:** follow one booking through 4 services in one trace, and jump from a slow trace to its logs.

**Concepts (read first):** §6.6, §8.5.

**Explained:** **metrics** tell you *that* something is wrong (p95 went up), **traces** tell you *where* (which span is slow), and **logs** tell you *why* (the error detail). The thing that connects them is the **traceId**, carried in the W3C `traceparent` header across HTTP and in Kafka headers across messages. An **OTel Collector** receives all the telemetry and routes it: traces to Tempo or Jaeger, metrics to Prometheus, logs to Loki or ELK. That way services don't hard-code the backends.

**Build steps**
1. Add `quarkus-opentelemetry` and `micrometer-registry-prometheus` to the Quarkus services. For audit-service, add `vertx-opentelemetry`.
2. Ask Claude Code to extend compose with the OTel Collector, Tempo or Jaeger, Prometheus, Grafana and Loki (allowed, it's plumbing).
3. JSON logs that include `traceId`. Check that it survives the Kafka hop.
4. A Grafana dashboard with request rate, p95, error rate and breaker state.
5. Incident drill: inject latency with toxiproxy, then write a STAR-format incident report that goes metrics → trace → logs → root cause.

**Done when:** [ ] screenshot of 1 trace with 4+ services [ ] a log search by traceId returns lines from every service [ ] incident write-up in `docs/incident-01.md`.

**Explain:** Q126-Q129 plus your incident story (Q80-style STAR).

---

### M8. Ship it: native image, K8s, GitLab CI, Argo CD (7 h)

**Goal:** `git push` takes code to a running cluster automatically, and a rollback is a `git revert`.

**Concepts (read first):** §8.1-8.4.

**Explained**
- **GraalVM native image.** It compiles ahead of time to a standalone binary. Startup takes milliseconds and memory is small, but builds are slow, peak throughput can be lower than the JIT-compiled JVM, and reflection has to be registered. It's good for scale-to-zero and serverless, and less good for long-running, CPU-heavy services. Have this trade-off ready in your own words.
- **GitOps with Argo CD.** CI *builds* and *pushes an image*, then commits the new image tag to a **manifest repo**. Argo CD *pulls* that repo and makes the cluster match it. Git is the single source of truth, so a rollback is `git revert`. `selfHeal` undoes manual `kubectl edit` changes.

**Build steps**
1. **L9:** `./mvnw package -Dnative -Dquarkus.native.container-build=true` for patient-service. Measure start time, RSS, and p95 under a short k6 run, JVM vs native.
2. Ask Claude Code to write Dockerfiles, k8s manifests (Deployment, Service, probes on `/q/health/*`) and `.gitlab-ci.yml` (test → build image → bump tag in `deploy/`). Allowed, but **read every line**, and add `// ASK:` comments on anything you couldn't explain.
3. Set up a kind cluster and install Argo CD. Create an Application that watches `deploy/` with automated sync and selfHeal.
4. Push a change, watch it deploy, revert it, and time the rollback.
5. Run `kubectl edit` to change the replica count and watch Argo CD revert it.

**Done when:** [ ] JVM vs native table (3 measured numbers) [ ] push → auto deploy works [ ] rollback under 5 minutes, documented in the README.

**Explain:** Q135-Q139.

---

### M9. Interview packaging (5 h)

**Goal:** turn the project into interview answers.

**Concepts (read first):** §7.1-7.4, §12 (CV line and questions for the company), §14 checklist.

**Build steps**
1. **Clean Architecture refactor of appointment-service:** `domain/` (Appointment, BookingPolicy, no framework imports) → `application/` (use cases, ports) → `adapters/` (REST, Mongo, Kafka). Write ADR 003 and be ready to say what got better (testable domain) and what it cost (more files).
2. List 5 design patterns *you actually used*, with file paths: Saga, Outbox, Repository, Circuit Breaker, Strategy (fallback). §7.2.
3. Polish the README: architecture diagram, how to run it, every measured table from M1-M8, and links to the ADRs.
4. Write the CV line from §12 with **your** numbers.
5. Mocks (ask Claude Code to interview you):
   ```
   Be a senior backend interviewer at a Vietnamese healthcare tech company hiring for Quarkus/Vert.x/MongoDB.
   Run a 30-minute technical interview using my medbook repo as context. One question at a time, with
   follow-ups that dig deeper. At the end, score me per JD requirement and list my 3 weakest areas.
   ```
   Do 3 mocks: (1) Quarkus/Vert.x, (2) distributed patterns, (3) behavioral, bilingual EN/VI.
6. Prepare the 5 questions for the company from §12.

**Done when:** every box in the §14 checklist is ticked. Copy that checklist into the README and tick it there.

**Explain:** Q130-Q134, then all of Q82-Q142 as a final pass. Mark any question you score below 3 and redo it the next day.

---

## Part D. Calendar (14/12/2026 → early Feb 2027)

Dates are fixed. Until you apply, the pace is about 14 h/week (2 h every day); after that, about 10 h/week.

| Dates | Milestones | Checkpoint |
| --- | --- | --- |
| 14-20 Dec | M0, M-0.5, M1 | bridge labs green, then patient-service green |
| 21-27 Dec | finish M2, M3 | **p95 table for the blocking lab** |
| 28 Dec-04 Jan | M4, README | **Apply before 06/01/2027** |
| 05-11 Jan | M4+, M5 | aggregation test + 5-case auth table |
| 12-25 Jan | M6 | L8 test: 0 lost, 0 duplicates |
| 26 Jan-01 Feb | M7, M8 | push → deploy works |
| 02-08 Feb | M9 | 3 mocks done |

If an interview gets scheduled early, skip to M9 step 5 and do the mocks using whatever is built so far.

Daily: 15 min of `jobsgo-` flashcards (§0.2).

## Part E. Progress tracker

- [ ] M0 Setup
- [ ] M-0.5 Java bridge
- [ ] M1 patient-service
- [ ] M2 Mongo appointment-service
- [ ] M3 Reactive + blocking lab
- [ ] M4 Vert.x audit-service, **then apply**
- [ ] M4+ Deferred extras (M2 aggregation, M4 worker + instances)
- [ ] M5 Security
- [ ] M6 Distributed patterns
- [ ] M7 Observability
- [ ] M8 Ship
- [ ] M9 Interview packaging
