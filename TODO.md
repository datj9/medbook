# MedBook TODO

Details for every step: ROADMAP.md. Tick a box when its "done when" check passes, then commit.
**Hard date: apply before 06/01/2027 (after M4).**

## M0 Setup (2 h), target 14 Dec
- [x] Install JDK 21+, Quarkus CLI, Docker, mongosh
- [x] Ask Claude Code for `docker-compose.yml` (Postgres, Mongo replica set, Kafka, RabbitMQ, Redis, Keycloak)
- [x] `docker compose up -d`, then confirm `docker compose ps` shows everything healthy
- [x] Create a public GitHub/GitLab repo and push the first commit

## M-0.5 Java bridge (10 h), target 18 Dec
- [x] Records, sealed + pattern switch (add a 4th case, read the compile error), stream + Optional
- [ ] `labs/java-bridge/` Maven + JUnit 5; map pom.xml/JUnit to package.json/Jest in NOTES.md (JUnit part skipped 15/12; learn it in M1 via @QuarkusTest)
- [x] Races: shared `counter++` and parallel `ArrayList.add`, record wrong counts, fix + test
- [ ] CompletableFuture: port a Promise.all/.then example, print the thread in every stage
- [ ] 10k sleeping tasks: 200 platform threads vs virtual threads, record times; CPU-bound case
- [ ] Spring self-invocation `@Transactional` bug, then the same code on Quarkus
- [ ] JPA N+1: count queries, fix with JOIN FETCH and @BatchSize
- [ ] Break it: `synchronized` pinning on virtual threads
- [ ] NOTES.md: Node vs Spring MVC vs Vert.x thread-model table
- [ ] Redo the diagnostic quiz, score at least 24/30

## M1 patient-service (7 h), target 20 Dec
- [ ] `quarkus create app` with rest-jackson, hibernate-orm-panache, jdbc-postgresql, validator, health, openapi
- [ ] `Patient` entity + `PatientRepository` (repository style)
- [ ] `PatientResource` CRUD; `@RunOnVirtualThread` on the list endpoint
- [ ] Bean Validation + exception mapper
- [ ] `@QuarkusTest` + RestAssured with Dev Services (no manual DB config)
- [ ] Break it: POST without `@Transactional`, note the error in NOTES.md
- [ ] L2: same endpoint in Express/NestJS and Quarkus; README table of start time + RSS
- [ ] Answer Q82-Q91 out loud

## M2 appointment-service on MongoDB (6.5 h), target 23 Dec
- [ ] Create the service with mongodb-panache (blocking first)
- [ ] `Appointment` model; ADR 001 embed vs reference
- [ ] Seed 200k appointments (Claude Code may write the script)
- [ ] `explain` before the index, record docsExamined/nReturned/ms
- [ ] ESR compound index, record `explain` again
- [ ] Partial unique slot index; 50-parallel test, exactly 1 succeeds; 409 on duplicate
- [ ] Break it: drop the unique index, count double bookings
- [ ] Answer Q102-Q109

## M3 Reactive appointment-service (8 h), target 27 Dec
- [ ] Switch to reactive Panache Mongo; endpoints return `Uni`
- [ ] REST client to patient-service returning `Uni`
- [ ] Booking flow with `Uni.combine()` for parallel calls
- [ ] Timeout 1 s + retry with backoff + fallback 503
- [ ] L5: `UniAssertSubscriber` tests for timeout, retry, fallback
- [ ] L3: `/lab/slow` blocking endpoint + k6 at 50 users, record p95 + log
- [ ] Fix with `@Blocking`, `runSubscriptionOn`, `@RunOnVirtualThread`, record p95 for each
- [ ] Try `.await().indefinitely()` on the I/O thread, note the error
- [ ] NOTES.md: reactive vs virtual threads in your own words
- [ ] Answer Q92-Q101

## M4 audit-service in plain Vert.x 5 (7 h), target 03 Jan
- [ ] Maven project: vertx-core, web, kafka-client, mongo-client, junit5
- [ ] KafkaIngestVerticle, sends to `audit.write`
- [ ] MongoWriterVerticle, inserts + replies
- [ ] HttpVerticle `GET /audit` + `{patientId:1, at:-1}` index
- [ ] Draw the event loops and verticles in NOTES.md (single instance)
- [ ] vertx-junit5 tests + no-blocked-thread test
- [ ] Break it: sleep inside MongoWriterVerticle, observe the effect
- [ ] End-to-end check: appointment → Kafka → audit → Mongo
- [ ] README up to date

## Apply (1 h), by 04 Jan, deadline 06 Jan
- [ ] Update CV with the repo link + measured numbers (§12 CV line)
- [ ] Submit the JobsGo application
- [ ] Ask about the degree requirement if needed (§0)

## M4+ Deferred extras (3.5 h), target 08 Jan
- [ ] M2: 5-stage aggregation (top doctors) + test
- [ ] M4: ReportWorkerVerticle (WORKER threading model)
- [ ] M4: deploy 4 HttpVerticle instances; redraw the event loops in NOTES.md

## M5 Security (6 h), target 11 Jan
- [ ] `quarkus-oidc` + Keycloak realm (patient/doctor/admin/auditor)
- [ ] `@RolesAllowed` + ownership check (`sub` == patientId)
- [ ] audit-service JWT validation via JWKS
- [ ] Client Credentials for service-to-service calls
- [ ] Envelope encryption for `reason` (AES-GCM)
- [ ] No-PII-in-logs test
- [ ] L7: 5-case table (valid, expired, wrong aud, bad signature, wrong role)
- [ ] Break it: disable the aud check, show the bypass
- [ ] Answer Q110-Q115, Q140-Q142

## M6 Distributed patterns (11 h), target 25 Jan
- [ ] payment-service with random failures and delays
- [ ] Saga orchestration + compensation + 30 s timeout
- [ ] Embedded outbox + relay (polling, then change streams)
- [ ] Idempotent consumers (`processed_events`) + `Idempotency-Key` header
- [ ] MicroProfile FT on the patient client
- [ ] Redis: schedule cache, rate limit, fencing lock
- [ ] RabbitMQ reminder queue + DLQ
- [ ] L8: stop payment-service, 100 bookings, 0 lost / 0 duplicated
- [ ] L12: toxiproxy chaos + breaker state chart
- [ ] Break it: remove the dedupe, replay the topic, count duplicates
- [ ] ADR 002 (orchestration, embedded outbox)
- [ ] Answer Q116-Q129

## M7 Observability (4 h), target 30 Jan
- [ ] OTel in all services (incl. vertx-opentelemetry)
- [ ] Collector + Tempo/Jaeger + Prometheus + Grafana + Loki in compose
- [ ] traceId in JSON logs, check it survives the Kafka hop
- [ ] Grafana dashboard (rate, p95, errors, breaker)
- [ ] `docs/incident-01.md` STAR write-up

## M8 Ship (7 h), target 01 Feb
- [ ] L9: native build; JVM vs native table (start, RSS, p95)
- [ ] Dockerfiles + k8s manifests + `.gitlab-ci.yml` (read every line)
- [ ] kind + Argo CD Application (auto sync, selfHeal)
- [ ] Push → auto deploy; revert → rollback under 5 min
- [ ] `kubectl edit` reverted by selfHeal
- [ ] Answer Q135-Q139

## M9 Interview packaging (5 h), target 08 Feb
- [ ] Clean Architecture refactor of appointment-service + ADR 003
- [ ] List 5 patterns you used, with file paths
- [ ] README: diagram, run steps, all measured tables, ADR links
- [ ] Mock 1: Quarkus/Vert.x
- [ ] Mock 2: distributed patterns
- [ ] Mock 3: behavioral EN/VI
- [ ] Final pass Q82-Q142; redo anything scored below 3
- [ ] Tick every item in the §14 checklist

## Daily
- [ ] 15 min `jobsgo-` flashcards
