# Java — phụ lục theo JD JobsGo (Back-End Developer, META MED)

**Bổ sung theo JD JobsGo.** Đây là phần mở rộng cho bộ ôn Java ([ROADMAP](https://app.notion.com/p/Java-Backend-l-tr-nh-l-n-m-c-3-n-m-kinh-nghi-m-431e7ad287f181f48ad5eca2089775be?pvs=21) · [DEEP_TOPICS](https://app.notion.com/p/Java-ch-i-s-u-m-c-3-n-m-431e7ad287f18121afd6c45611faea72?pvs=21) · [PROJECTS](https://app.notion.com/p/Java-3-project-th-c-h-nh-junior-3-n-m-431e7ad287f18180bfeecf0e6f183757?pvs=21) · [INTERVIEW](https://app.notion.com/p/Java-c-u-h-i-ph-ng-v-n-m-c-3-n-m-431e7ad287f181059a42d90e5cf82d29?pvs=21) · [flashcards.csv](https://app.notion.com/p/431e7ad287f181d19344d31805fd0d83?pvs=21)), viết theo yêu cầu của một tin tuyển dụng cụ thể. Cập nhật 13/12/2026. Mọi thứ trong file này là **thêm vào**, không thay thế phần cũ. Bản học offline có tô nổi phần này: [java-study.html](https://app.notion.com/p/Java-431e7ad287f181449063f64b2c258b43?pvs=21).

> **Lưu ý trung thực.** JD yêu cầu **Quarkus + Vert.x + MongoDB**, trong khi lộ trình Java hiện tại xây trên **Spring Boot + JPA/PostgreSQL**. Nhiều kiến thức chuyển được (Java, SQL, concurrency, Kafka, Docker/K8s, testing, design) nhưng Quarkus/CDI, mô hình event loop của Vert.x/Mutiny và MongoDB là **kỹ năng mới**. Khối lượng ước tính để đạt mức phỏng vấn được: **~55–65 giờ** thêm (mục 10); đó là ước lượng của tôi, không phải số liệu có nguồn.
> 

## 0. Tóm tắt JD

Nguồn: [JobsGo — Back-End Developer](https://jobsgo.vn/viec-lam/back-end-developer-30021919732.html) (đọc 13/12/2026; đăng 07/12/2026, hạn nộp 06/01/2027). Chỉ ghi điều có trong tin.

| Mục | Nội dung trong tin |
| --- | --- |
| Công ty | **META MED** — hệ sinh thái giải pháp y tế số (You Med đặt lịch khám, Doctor Workspace cho bác sĩ, Y360 cho dược sĩ, HEDIMA marketing y tế) |
| Vị trí | Back-End Developer, 1 người, toàn thời gian, cấp Nhân viên/Chuyên viên |
| Nơi làm | TP.HCM (An Cư Đức Phú, Thành Thái, phường Diên Hồng — trước sáp nhập Q.10); T2–T6, 8:30–17:30 |
| Kinh nghiệm / bằng | **3–5 năm**; bằng **Cao đẳng trở lên** (tin ghi như vậy — nếu Dat không có bằng cần hỏi lại công ty) |
| Lương | Thoả thuận; có lương tháng 13, bảo hiểm sức khỏe tư nhân, 12 ngày phép |

**Công việc:** thiết kế/phát triển/bảo trì backend + REST API cho web/mobile bằng **Quarkus/Vert.x** (mô hình reactive, non-blocking, hiệu năng cao); sở hữu module end-to-end (phân tích yêu cầu → thiết kế giải pháp & DB → code → test → deploy production); tham gia thiết kế **microservices**; tối ưu query/DB/API, phối hợp DevOps xử lý sự cố production; bảo mật dữ liệu (authN, authZ, mã hoá, tuân thủ chính sách dữ liệu); phối hợp Frontend/Mobile/PO/QA, ước lượng; viết unit + integration test, **code review**, đề xuất coding convention; viết tài liệu kỹ thuật và API spec.

**Bắt buộc (Requirements)**

1. ≥ 3 năm backend, đã build và vận hành hệ thống thật ở production.
2. **Java** + hệ **Quarkus**: RESTEasy Reactive, Hibernate/Panache, CDI, MicroProfile, Quarkus extension.
3. **Vert.x** (tin ghi nhầm nhãn là "x:"; nội dung nói về Vert.x): event loop, verticle, event bus, async non-blocking với Future/Promise và **Mutiny**; nhận biết và sửa code block event loop; dùng Vert.x client cho HTTP, SQL, Redis, Kafka.
4. **MongoDB**: schema design, index, aggregation pipeline, tối ưu query/hiệu năng; PostgreSQL/MySQL là điểm cộng.
5. API & tích hợp: thiết kế RESTful, authN/authZ (**JWT, OAuth2/OIDC**), **Redis**, **Kafka/RabbitMQ**.
6. Microservices và distributed systems thực tế.
7. Pattern phân tán: nhất quán dữ liệu liên service (**Saga, Outbox, idempotency**), chịu lỗi (**retry, timeout, circuit breaker**), **distributed caching, distributed tracing, centralized logging**.
8. **OOP, Design Patterns, Clean Architecture**; Git; làm việc Agile/Scrum.
9. Soft skills: tư duy logic, chủ động, giao tiếp rõ, làm việc nhóm.

**Điểm cộng (Nice to have)**

- Domain **y tế**, đặc biệt **HIS/CIS**, nhấn mạnh bảo mật và quyền riêng tư dữ liệu người dùng.
- Build **native image bằng GraalVM**; Docker, Kubernetes, CI/CD bằng **GitLab CI** và **ArgoCD**.
- Vận hành microservice production với **Grafana, Prometheus, ELK, OpenTelemetry**.

## 0.1 Bảng phân tích khoảng trống (gap analysis)

Cột "đã có": **Đủ** = bộ hiện tại đã dạy đủ cho yêu cầu; **Một phần** = có nền nhưng thiếu phần JD đòi; **Chưa** = không có (kiểm bằng grep và đọc ngày 13/12/2026). Cột cuối chỉ nơi học phần thiếu.

| # | Yêu cầu JD | Đã có trong bộ cũ | Mức | Học phần thiếu ở |
| --- | --- | --- | --- | --- |
| 1 | Java thành thạo, 3+ năm | DEEP_TOPICS §1–6, §13; INTERVIEW (Language, Collections, Concurrency, JVM) | **Đủ** | — |
| 2 | Quarkus: Quarkus REST (RESTEasy Reactive) | chỉ Spring MVC (ROADMAP tuần 6) | **Chưa** | §1.2, §1.4 |
| 3 | Hibernate/Panache | JPA/Hibernate đầy đủ (DEEP_TOPICS §8, tuần 8); Panache chưa | **Một phần** | §1.5 |
| 4 | CDI | Spring DI/AOP (§7) — khái niệm tương đương, API khác | **Một phần** | §1.3 |
| 5 | MicroProfile, Quarkus extension | không có | **Chưa** | §1.6 |
| 6 | Vert.x: event loop, verticle, event bus | chỉ nhắc Vert.x/WebFlux ở Q42 | **Chưa** | §2.1–2.2 |
| 7 | Future/Promise, Mutiny | `CompletableFuture` (tuần 14) — khái niệm gần; Mutiny/Vert.x Future chưa | **Một phần** | §2.3–2.4 |
| 8 | Phát hiện/sửa code block event loop | không | **Chưa** | §2.5 |
| 9 | Vert.x client HTTP/SQL/Redis/Kafka | Spring Kafka/Redis; Vert.x client chưa | **Chưa** | §2.6 |
| 10 | MongoDB (schema, index, aggregation, tối ưu) | không (SQL/JPA/B-tree có) | **Chưa** | §3 |
| 11 | PostgreSQL/MySQL (plus) | ROADMAP tuần 7–8, Q75, cs-concepts 07–09 | **Đủ** | — |
| 12 | RESTful API design | Spring MVC, ProblemDetail, idempotency, pagination (tuần 6, Q76) | **Đủ** | §1.4 (cú pháp JAX-RS) |
| 13 | JWT, OAuth2/OIDC | Spring Security JWT (tuần 9); OAuth2/OIDC lý thuyết ở cs-concepts/12-security | **Một phần** | §4.1–4.3 |
| 14 | Mã hoá, quyền riêng tư dữ liệu | cs-concepts/12 (hash vs encrypt vs sign) | **Một phần** | §4.4 |
| 15 | Redis | cache-aside, Spring Cache (tuần 10, Q78) | **Một phần** | §5.3 |
| 16 | Kafka | tuần 17, PROJECTS M2–M3, Q76–77 | **Đủ cơ bản** | §5.1 (bổ sung) |
| 17 | RabbitMQ | không | **Chưa** | §5.2 |
| 18 | Microservices thực tế | capstone order-platform (PROJECTS) | **Một phần** | §6, §12 |
| 19 | Saga | Q77 nhắc, PROJECTS M3 (choreography) | **Một phần** | §6.2 |
| 20 | Outbox, idempotency | Q76–77, PROJECTS M2 | **Đủ cơ bản** | §6.3 (CDC, inbox) |
| 21 | Retry/timeout/circuit breaker | Resilience4j (tuần 10), PROJECTS M5 | **Một phần** | §6.4 (MicroProfile FT) |
| 22 | Distributed caching | Q78, tuần 10 | **Một phần** | §6.5, §5.3 |
| 23 | Distributed tracing, centralized logging | OTel, Micrometer, log JSON + traceId (tuần 16, Q ở Observability) | **Một phần** | §6.6, §8.5 (ELK, Collector) |
| 24 | OOP, Design Patterns | SOLID Q79; cs-concepts/14 | **Một phần** | §7.2 |
| 25 | Clean Architecture | hexagonal nhắc trong competency matrix | **Một phần** | §7.1 |
| 26 | Git, Agile/Scrum | cs-concepts/15 (Git, CI/CD); Scrum chưa | **Một phần** | §7.3–7.4 |
| 27 | Unit + integration test, code review, coding convention | Testing (tuần 11), Q81, bài code-review | **Đủ** | §1.6 (`@QuarkusTest`) |
| 28 | Tối ưu query/DB/API, xử lý sự cố production | JPA, EXPLAIN, JFR, STAR incident (Q80) | **Đủ** | §8.5 (quy trình sự cố) |
| 29 | Tài liệu kỹ thuật, API spec | OpenAPI (tuần 6), ADR | **Một phần** | §7.4 |
| 30 | Domain y tế, HIS/CIS | không | **Chưa** | §9 |
| 31 | GraalVM native image | chỉ "stretch" trong PROJECTS Project 2 | **Chưa** | §8.1 |
| 32 | Docker, Kubernetes | tuần 18, cs-concepts/16 | **Đủ cơ bản** | §8.2 |
| 33 | GitLab CI, ArgoCD | chỉ GitHub Actions (tuần 11) | **Chưa** | §8.3–8.4 |
| 34 | Grafana, Prometheus, ELK, OpenTelemetry | Prometheus/Grafana/OTel (tuần 16); ELK chưa | **Một phần** | §6.6, §8.5 |
| 35 | Soft skills, giao tiếp, teamwork | Behavioral Q80–81, STAR | **Một phần** | §7.4, §12 |

**Tổng:** 8 mục Đủ (kể cả "Đủ cơ bản"), 17 mục Một phần, 10 mục Chưa. Ưu tiên cao nhất (JD nhấn mạnh và bộ cũ chưa có): **Vert.x/Mutiny/event loop (6–9), Quarkus (2–5), MongoDB (10)**.

```mermaid
flowchart LR
  A[Java core, Spring, JPA, Kafka... đã có] --> B[Cầu nối Spring → Quarkus/CDI §1]
  B --> C[Event loop, Vert.x, Mutiny §2]
  A --> D[MongoDB §3]
  A --> E[OIDC, mã hoá §4]
  A --> F[RabbitMQ, Redis sâu §5]
  F --> G[Saga, outbox, FT, tracing §6]
  C --> H[Capstone Track Q §12]
  D --> H
  G --> H
  H --> I[GraalVM, GitLab CI, ArgoCD §8]
  I --> J[Mock + câu hỏi §13]
```

## 0.2 Cách dùng

1. Đọc §1 (cầu nối Spring → Quarkus) và §2 (Vert.x) trước, vì đây là phần JD nhấn mạnh và có nhiều bẫy phỏng vấn.
2. Với mỗi mục làm **lab** tương ứng (§11), sau đó trả lời câu hỏi (§13) không nhìn đáp án.
3. Flashcards mới có trong [flashcards.csv](https://app.notion.com/p/431e7ad287f181d19344d31805fd0d83?pvs=21) (topic bắt đầu bằng `jobsgo-`); 15 phút/ngày.
4. Câu hỏi cũng nằm trong [INTERVIEW.md](https://app.notion.com/p/Java-c-u-h-i-ph-ng-v-n-m-c-3-n-m-431e7ad287f181059a42d90e5cf82d29?pvs=21) mục "Bổ sung theo JD JobsGo" (Q82–Q142).

---

## 1. Quarkus — framework JD đòi ("RESTEasy Reactive, Hibernate/Panache, CDI, MicroProfile, extensions")

**Cần hiểu tới đâu:** giải thích Quarkus khác Spring Boot ở đâu, viết được REST + persistence + config + test bằng Quarkus, và biết khi nào code chạy trên I/O thread hay worker thread. Với người đã quen Spring, phần khó nhất là **CDI** và **mô hình thread**, không phải annotation.

**Phiên bản (kiểm 13/12/2026):** Quarkus **4.0** GA ngày 25/11/2026 (patch mới nhất thấy trên GitHub: **4.0.2**, 9/12/2026). Quarkus 4 đòi **Java 21** tối thiểu (khuyến nghị Java 25), chuyển lớp mạng sang **Vert.x 5 + Netty 4.2**, lên **CDI 5.0, Jakarta REST 4, Hibernate ORM 8, Jackson 3**, thêm *Quarkus Data* (experimental, không dùng chung với Panache cổ điển) ([blog Quarkus 4.0](https://quarkus.io/blog/quarkus-4-0-released/), [InfoQ 11/12/2026](https://www.infoq.com/news/2026/12/quarkus-4-0/)). JD không nêu phiên bản; nhiều hệ thống đang chạy vẫn là Quarkus 3.x ⇒ học khái niệm chung, nhớ danh sách thay đổi của 4.0 để nói chuyện.
*Tên gọi:* "RESTEasy Reactive" nay là **Quarkus REST** (artifact `quarkus-rest`, `quarkus-rest-jackson`). JD vẫn dùng tên cũ.

### 1.1 Vì sao Quarkus khởi động nhanh — build-time augmentation

- Lúc **build**, Quarkus phân tích code/annotation, dựng sẵn DI graph (**ArC**, bản CDI Lite của Quarkus), cấu hình, proxy; lúc **chạy** gần như không còn reflection/classpath scanning.
- Hệ quả: khởi động nhanh, RSS thấp, **thân thiện GraalVM native image** (mục 8).
- Cái giá: CDI của Quarkus là **CDI Lite**, không đầy đủ như Jakarta EE server; bean không dùng bị **loại bỏ lúc build** (cần `@Unremovable` nếu chỉ lookup động bằng `CDI.current()`); library dùng reflection nặng cần extension hoặc `@RegisterForReflection` khi build native.
- **Dev mode** (`quarkus dev` / `./mvnw quarkus:dev`): live reload, Dev UI (`/q/dev-ui`), **Dev Services** tự bật Postgres/Mongo/Kafka/Keycloak bằng container (cần Docker) — gần như Testcontainers không cần cấu hình.

```mermaid
flowchart LR
  subgraph Build["Build time (Maven/Gradle)"]
    A[Code + annotations] --> B[Jandex index + build steps]
    B --> C[ArC: DI graph, proxy, config đã resolve]
    C --> D[Runnable JAR hoặc native executable]
  end
  D --> E[Runtime: start nhanh, ít reflection]
```

### 1.2 Bảng quy đổi Spring Boot ⇄ Quarkus (học theo cái đã biết)

| Spring Boot | Quarkus | Ghi chú |
| --- | --- | --- |
| `@RestController`, `@GetMapping` | Jakarta REST: `@Path`, `@GET`, `@POST`, `@Produces` (Quarkus REST) | package `jakarta.ws.rs.*`; `@RestPath`, `@RestQuery` ngắn hơn `@PathParam` |
| `@Autowired` / constructor injection | `@Inject` (constructor, field, method) | field package-private được; không cần `private`+reflection |
| `@Component`, `@Service` | `@ApplicationScoped` (hoặc `@Singleton`, `@RequestScoped`) | scope mặc định CDI là `@Dependent` |
| `@Configuration`  • `@Bean` | Class có method `@Produces` | producer method |
| `@Value`, `@ConfigurationProperties` | `@ConfigProperty(name="…")`, `@ConfigMapping(prefix="…")` (interface) | MicroProfile Config / SmallRye Config |
| `application.yml`  • profile | `application.properties` với tiền tố `%dev.` `%test.` `%prod.` | cũng hỗ trợ YAML qua extension |
| Spring Data JPA | **Hibernate ORM with Panache** (active record hoặc repository) | Quarkus 4 thêm Quarkus Data (experimental) |
| `@Transactional` (Spring) | `jakarta.transaction.@Transactional` (Narayana) | ArC hỗ trợ **self-interception** (khác Spring proxy) |
| `@SpringBootTest` | `@QuarkusTest`, `@QuarkusIntegrationTest`, RestAssured | Dev Services cấp DB cho test |
| Actuator | **SmallRye Health** (`/q/health/live|ready|started`), Micrometer (`/q/metrics`) |  |
| Resilience4j | **SmallRye Fault Tolerance** (MicroProfile FT) | `@Retry`, `@Timeout`, `@CircuitBreaker`, `@Fallback`, `@Bulkhead` |
| `RestClient` / WebClient | **Quarkus REST Client** (`@RegisterRestClient`, interface) | trả `Uni<T>` nếu muốn non-blocking |
| Spring Kafka | **SmallRye Reactive Messaging** (`@Incoming`, `@Outgoing`, `Emitter`) |  |
| Spring Security + OAuth2 resource server | `quarkus-oidc` (bearer), `quarkus-smallrye-jwt` | mục 4 |
| springdoc | **SmallRye OpenAPI** (`/q/openapi`, `/q/swagger-ui`) |  |

### 1.3 CDI — phần cần chắc

- **Scope:** `@ApplicationScoped` (1 instance/app, có *client proxy*, khởi tạo **lazy**), `@Singleton` (không proxy, tạo khi inject lần đầu), `@RequestScoped`, `@Dependent` (mặc định, vòng đời theo bean nhận inject), `@SessionScoped` (ít dùng).
- **Client proxy** của `@ApplicationScoped` ⇒ class không được `final` và cần constructor không tham số (Quarkus tự thêm nếu bạn dùng constructor injection).
- **Qualifier** (`@Named` hoặc annotation tự định nghĩa), **producer** (`@Produces` + `@Disposes`), **interceptor** (`@InterceptorBinding`), **event** (`Event<T>.fire()` / `@Observes`, `fireAsync`/`@ObservesAsync`), **lifecycle** (`@PostConstruct`, `@PreDestroy`, `@Startup` / CDI 5 `@Eager`).
- **ArC khác CDI đầy đủ:** không hỗ trợ một số tính năng (portable extensions, `@SessionScoped` đầy đủ…), bean không dùng bị xoá, có `@DefaultBean` (CDI 5 thêm `@Reserve` tương đương).
- Sai lầm hay gặp: inject `@RequestScoped` vào code chạy ngoài request (Vert.x event, scheduler) ⇒ `ContextNotActiveException`; xem [CDI reference](https://quarkus.io/guides/cdi-reference).

### 1.4 REST với Quarkus REST và mô hình thread

```java
@Path("/appointments")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AppointmentResource {

  @Inject AppointmentService service;

  // trả Uni => chạy trên I/O (event-loop) thread: KHÔNG được block
  @GET @Path("/{id}")
  public Uni<AppointmentDto> get(@RestPath String id) {
    return service.find(id)
        .onItem().ifNull().failWith(() -> new NotFoundException("appointment " + id));
  }

  // trả giá trị thường => chạy trên worker thread: được block (JDBC, file...)
  @POST
  @ResponseStatus(201)
  public AppointmentDto create(@Valid CreateAppointment cmd) {
    return service.create(cmd);
  }
}
```

**Quy tắc dispatch (Quarkus REST):** method trả `Uni`/`Multi`/`CompletionStage` ⇒ mặc định chạy trên **I/O thread**; trả giá trị thường ⇒ **worker thread**. Ghi đè bằng `@Blocking` / `@NonBlocking` (cấp method, class hoặc `Application`) — [guide Quarkus REST](https://quarkus.io/guides/rest). `@RunOnVirtualThread` chạy endpoint blocking trên **virtual thread** (Java 21+); Quarkus 4 có thêm một property bật mặc định cho mọi endpoint blocking; `quarkus.virtual-threads.enabled=false` để quay lại worker thread khi cần so sánh ([guide](https://quarkus.io/guides/rest-virtual-threads/)).

```mermaid
flowchart TD
  R[HTTP request] --> IO[I/O thread = Vert.x event loop]
  IO --> Q{Method trả gì / có @Blocking?}
  Q -->|"Uni, Multi, @NonBlocking"| H1[Chạy ngay trên I/O thread]
  Q -->|"giá trị thường, @Blocking"| W[Chuyển sang worker thread]
  Q -->|"@RunOnVirtualThread"| V[Virtual thread]
  H1 -.->|nếu code block| X[Cảnh báo Thread blocked sau 2 giây]
```

### 1.5 Persistence: Hibernate ORM + Panache

```java
@Entity
public class Patient extends PanacheEntity {       // active record: id Long tự sinh
  public String fullName;
  public LocalDate birthDate;

  public static Optional<Patient> byName(String n) {
    return find("fullName", n).firstResultOptional();
  }
}

@ApplicationScoped
public class PatientService {
  @Transactional                                   // jakarta.transaction.Transactional
  public Patient register(String name, LocalDate dob) {
    var p = new Patient(); p.fullName = name; p.birthDate = dob;
    p.persist();
    return p;
  }
}
```

- Hai kiểu Panache: **active record** (`extends PanacheEntity`) và **repository** (`implements PanacheRepository<T>`). Repository dễ test/mock hơn và gần Clean Architecture hơn; active record gọn cho CRUD.
- Panache chỉ là lớp tiện ích trên Hibernate ORM ⇒ **N+1, lazy loading, dirty checking, `@Version` y như phần JPA trong [DEEP_TOPICS §8](https://app.notion.com/p/Java-ch-i-s-u-m-c-3-n-m-431e7ad287f18121afd6c45611faea72?pvs=21)**. Query: `find("status = ?1 and date > ?2", …)`, `Sort`, `page(Page.of(0, 20))`, projection `.project(Dto.class)`.
- **Reactive:** `quarkus-hibernate-reactive-panache` trả `Uni`/`Multi`, dùng `@WithTransaction`/`@WithSession`; không trộn blocking ORM và reactive trong cùng persistence unit.
- Migration: Flyway/Liquibase extension chạy lúc start; Dev Services dựng DB cho dev/test.

### 1.6 MicroProfile & extension

| Spec/extension | Dùng để | Điểm nhớ |
| --- | --- | --- |
| **MicroProfile Config** (SmallRye Config) | đọc cấu hình, nhiều nguồn | thứ tự ưu tiên: system property > env var > `.env` > `application.properties`; `MY_PROP` ánh xạ `my.prop` |
| **Health** | liveness/readiness/startup | `@Liveness`, `@Readiness` trả `HealthCheckResponse`; K8s probe trỏ `/q/health/live|ready` |
| **Fault Tolerance** | retry/timeout/circuit breaker/bulkhead/fallback | mục 6.4 |
| **JWT RBAC** / **OIDC** | xác thực | mục 4 |
| **REST Client** | gọi service khác | interface + `@RegisterRestClient(configKey="…")` |
| **OpenAPI** | sinh spec từ code | contract-first cũng được |
| **Metrics → Micrometer** | metric | Quarkus dùng Micrometer (`quarkus-micrometer-registry-prometheus`) |
| **OpenTelemetry** | trace/metric/log | mục 8.5 |
| **Scheduler**, **Cache**, **Mailer**, **Qute** | cron, cache, mail, template | extension chính chủ |

Testing: `@QuarkusTest` khởi động app thật một lần cho cả class test; `@InjectMock` (Mockito) thay bean; `@TestHTTPEndpoint` + RestAssured; `@QuarkusIntegrationTest` chạy trên artifact đã build (kể cả native). `%test.` profile + Dev Services thay H2.

**Gotcha**

- Quên rằng method trả `Uni` chạy trên event loop rồi gọi JDBC/`Thread.sleep` bên trong ⇒ treo cả I/O thread (mục 2.4).
- `@ApplicationScoped` bean không thread-safe nếu giữ state mutable: 1 instance cho mọi request.
- Property đặt sai lúc **build** vs **runtime**: một số property "fixed at build time" (đổi khi chạy không có tác dụng).
- Quarkus 3 → 4: Jackson 3 (package `tools.jackson` cho core/databind; annotation giữ nguyên), Java 21+, API callback của Vert.x bị bỏ (migration guide: [wiki](https://github.com/quarkusio/quarkus/wiki/Migration-Guide-4.0)).

**Câu hỏi:** Q82–Q91 (bên dưới). **Tài liệu:** [Quarkus guides](https://quarkus.io/guides/), [Quarkus REST](https://quarkus.io/guides/rest), [CDI reference](https://quarkus.io/guides/cdi-reference), [Hibernate ORM with Panache](https://quarkus.io/guides/hibernate-orm-panache), [SmallRye Fault Tolerance](https://quarkus.io/guides/smallrye-fault-tolerance), [Quarkus reactive architecture](https://quarkus.io/guides/quarkus-reactive-architecture).

---

## 2. Vert.x và lập trình reactive — JD gọi là "deep and solid mastery"

JD: *event loops, verticles, event bus, async non-blocking với Future/Promise và Mutiny; xác định và sửa code block event-loop; client Vert.x cho HTTP, SQL, Redis, Kafka.* Đây là mục **đòi sâu nhất** trong JD và gần như chưa có trong bộ Java hiện tại (chỉ có so sánh virtual threads vs WebFlux ở Q42).

### 2.1 Mô hình event loop

- Vert.x dùng **multi-reactor**: nhiều **event loop thread** (mỗi thread một vòng lặp lấy event và chạy handler). Một connection/verticle gắn với **một** event loop ⇒ code trong handler chạy **tuần tự, không cần lock** cho state của verticle.
- Số event loop mặc định của Vert.x thuần là **2 × số core**; Quarkus cấu hình mặc định bằng **số CPU** (`quarkus.vertx.event-loops-pool-size`) — [Vert.x reference Quarkus](https://quarkus.io/guides/vertx-reference).
- **Golden rule:** không bao giờ block event loop. Block = một event loop đứng ⇒ mọi connection gắn vào nó đứng theo. Vert.x có **blocked thread checker**: cảnh báo khi handler chạy quá **2 giây** (`quarkus.vertx.max-event-loop-execute-time` mặc định `2S`, checker quét mỗi `1S`; worker thread ngưỡng `60S`).
- **Việc gây block thường gặp:** JDBC/blocking driver, `Thread.sleep`, `Future.get()`/`Uni.await().indefinitely()` (Mutiny ném `IllegalStateException: The current thread cannot be blocked trên I/O thread), đọc file lớn đồng bộ, CPU nặng (parse JSON khổng lồ, mã hoá, regex xấu),` synchronized` tranh chấp, gọi HTTP blocking.

```mermaid
flowchart LR
  C1[Connection 1] --> EL1((Event loop 1))
  C2[Connection 2] --> EL1
  C3[Connection 3] --> EL2((Event loop 2))
  EL1 -->|executeBlocking / worker verticle| WP[Worker pool]
  WP -->|kết quả về đúng context| EL1
```

### 2.2 Verticle, context, event bus (Vert.x 5)

- **Verticle** = đơn vị triển khai; deploy nhiều **instance** (`DeploymentOptions().setInstances(n)`) để rải ra nhiều event loop. **Standard verticle** chạy trên event loop; **worker verticle** chạy trên worker pool (được block, nhưng mỗi instance vẫn xử lý tuần tự).
- **Context:** mỗi handler chạy trong một `Context` gắn với event loop; callback/Future từ một verticle quay lại **đúng context đó** — nền tảng của "không cần lock".
- **Event bus:** truyền message giữa verticle (cùng JVM hoặc cluster): `send` (point-to-point, round-robin), `publish` (broadcast), `request` (request-reply trả `Future<Message<T>>`). Địa chỉ là chuỗi; có codec cho object tuỳ chỉnh. Mặc định **best-effort, không bền** (không persist) ⇒ không thay Kafka/RabbitMQ.
- **Vert.x 5:** `Future` là abstraction bất đồng bộ **duy nhất**, **callback bị gỡ**; `VerticleBase` với `Future<?> start()` (cạnh `AbstractVerticle` cũ); hỗ trợ HTTP/3, QUIC, gRPC first-class ([blog Quarkus 4.0 tóm tắt Vert.x 5](https://quarkus.io/blog/quarkus-4-0-released/)). Code Vert.x 4 kiểu callback phải chuyển sang Future khi lên Quarkus 4.

```java
public class OrderVerticle extends VerticleBase {                 // Vert.x 5
  @Override
  public Future<?> start() {
    var eb = vertx.eventBus();
    eb.<JsonObject>consumer("order.validate", msg -> {
      var order = msg.body();
      validate(order)                                             // Future<JsonObject>
        .onSuccess(msg::reply)
        .onFailure(err -> msg.fail(400, err.getMessage()));
    });
    return Future.succeededFuture();
  }
}

// gọi từ verticle khác
vertx.eventBus().<JsonObject>request("order.validate", order)     // Future<Message<JsonObject>>
     .map(Message::body)
     .onFailure(err -> log.error("validate failed", err));
```

### 2.3 Future / Promise — composition

- `Promise<T>` là phía **ghi** (complete/fail), `Future<T>` là phía **đọc** (map/compose/recover/onSuccess). Hay dùng: `map` (đổi giá trị), `compose` (nối bước bất đồng bộ tiếp theo, giống `flatMap`), `recover` (khôi phục từ lỗi), `Future.all(f1, f2, …)` (đợi tất cả; lỗi đầu tiên làm cả nhóm fail), `Future.any`, `Future.join`.
- **Callback hell → chuỗi compose:** mỗi bước trả Future, lỗi chảy xuống `onFailure`/`recover` một chỗ.
- Một Future đã hoàn thành sẽ gọi handler **trên context của nó**; đừng giữ handle ngoài context rồi gọi từ thread lạ nếu có thể tránh.

```java
Future<Receipt> checkout(String orderId) {
  return orders.find(orderId)                                  // Future<Order>
      .compose(o -> Future.all(pricing.quote(o), stock.reserve(o))
          .map(cf -> new Quote(cf.<Price>resultAt(0), cf.<Reservation>resultAt(1))))
      .compose(q -> payments.charge(q))                         // Future<Receipt>
      .recover(err -> err instanceof StockException
          ? Future.failedFuture(new ConflictException(err))
          : Future.failedFuture(err));
}
```

### 2.4 Mutiny — API reactive của Quarkus

- **`Uni<T>`**: 0 hoặc 1 item (hoặc lỗi) — dành cho request/response. **`Multi<T>`**: stream 0..N item, có **backpressure** (Reactive Streams). **Lazy:** không subscribe thì không chạy gì.
- API đọc được theo "event": `.onItem()`, `.onFailure()`, `.onCompletion()`, `.onSubscription()`. Ví dụ `uni.onItem().transform(f)` (map đồng bộ), `.onItem().transformToUni(f)` (flatMap), `.onFailure(X.class).recoverWithItem(v)`, `.onFailure().retry().withBackOff(…).atMost(3)`, `.ifNoItem().after(Duration).fail()` (timeout), `Uni.combine().all().unis(a, b).asTuple()` (song song).
- **Thread switching:** `runSubscriptionOn(executor)` chuyển nơi **subscribe**; `emitOn(executor)` chuyển nơi **phát item downstream**. Dùng để đưa phần blocking ra worker: `Uni.createFrom().item(() -> blockingCall()).runSubscriptionOn(Infrastructure.getDefaultWorkerPool()).
- **Không** gọi `.await().indefinitely()` trong code reactive/I-O thread; chỉ dùng ở main/test hoặc trên worker.
- **Bắt đầu pipeline thì phải có subscriber.** Trả `Uni` từ REST method ⇒ framework subscribe. Một `Uni` mà bạn tạo rồi quên trả về = không chạy.

```java
Uni<Receipt> pay(String orderId) {
  return orderClient.get(orderId)                                   // Uni<Order>
      .onItem().ifNull().failWith(() -> new NotFoundException(orderId))
      .onItem().transformToUni(o -> gateway.charge(o))              // Uni<Receipt>
      .ifNoItem().after(Duration.ofSeconds(2)).fail()
      .onFailure(TimeoutException.class).retry().withBackOff(Duration.ofMillis(100)).atMost(2)
      .onFailure().recoverWithUni(e -> queueForLater(orderId));
}
```

### 2.5 Phát hiện và sửa code block event loop

1. **Triệu chứng:** latency tăng đột biến cho *mọi* endpoint, CPU thấp; log `Thread vertx-eventloop-thread-N has been blocked for … ms` kèm stack trace.
2. **Tìm:** đọc stack của cảnh báo blocked thread; thread dump (`jcmd <pid> Thread.print`) thấy event-loop thread đứng ở JDBC/socket read/`sleep`; async-profiler/JFR (xem DEEP_TOPICS §12) lọc theo thread `vert.x-eventloop*`. Có thư viện **BlockHound** phát hiện lời gọi blocking trong test.
3. **Sửa (theo thứ tự ưu tiên):** (a) dùng client **thật sự non-blocking** (Vert.x SQL client, reactive Mongo/Redis); (b) đẩy việc blocking ra **worker**: `@Blocking` (Quarkus REST/messaging), `vertx.executeBlocking(…)`, worker verticle; (c) chạy endpoint trên **virtual thread** (`@RunOnVirtualThread`) nếu code là blocking/JDBC; (d) việc CPU nặng ⇒ worker pool riêng, không phải event loop.
4. **Phòng:** test với `quarkus.vertx.max-event-loop-execute-time` thấp hơn, code review checklist "method này chạy trên thread nào?".

### 2.6 Client Vert.x cho HTTP, SQL, Redis, Kafka

| Client | Ghi chú |
| --- | --- |
| **HTTP** — `WebClient` (`vertx-web-client`) | Quarkus: `io.vertx.mutiny.ext.web.client.WebClient` trả `Uni`; đặt timeout, pool size, keep-alive; gọi tuần tự dùng `compose`, song song dùng `Future.all` |
| **SQL** — `Pool` (PostgreSQL `PgPool`, MySQL `MySQLPool`) | pipelining, prepared statement cache; transaction qua `pool.withTransaction(conn -> …)`; **không** dùng chung connection giữa nhiều request |
| **Redis** — `io.vertx.redis.client.Redis` hoặc Quarkus `RedisDataSource` | non-blocking, có pub/sub, pipelining; xem mục 5.3 |
| **Kafka** — `vertx-kafka-client` (KafkaProducer/KafkaConsumer) hoặc Reactive Messaging | consumer chạy trên context; backpressure bằng `pause()/resume()`; commit offset thủ công |

```java
// Vert.x 5 + PostgreSQL client: transaction non-blocking
pool.withTransaction(conn ->
    conn.preparedQuery("INSERT INTO appointment(id, slot, patient_id) VALUES ($1, $2, $3)")
        .execute(Tuple.of(id, slot, patientId))
        .compose(r -> conn.preparedQuery("UPDATE slot SET taken = true WHERE id = $1").execute(Tuple.of(slotId))))
  .onFailure(e -> log.error("booking failed", e));
```

### 2.7 Reactive vs virtual threads — chọn gì (bổ sung Q42)

| Tiêu chí | Event loop/Mutiny (Vert.x) | Virtual threads |
| --- | --- | --- |
| Code | async/callback/pipeline, khó debug stack trace | imperative, giống code blocking |
| Tài nguyên | ít thread, **backpressure** end-to-end | nhiều thread nhẹ, không backpressure sẵn |
| Library | cần client non-blocking | dùng được JDBC/blocking library |
| Rủi ro | block event loop, chuỗi pipeline sai thread | pinning (đã giảm từ JDK 24), tài nguyên hạ nguồn (pool DB) vẫn là giới hạn |
| Hợp | streaming, WebSocket/SSE, gateway, nhiều I/O song song nhỏ | CRUD + JDBC, migrate code blocking |

Quarkus cho phép **trộn trong một app**: endpoint trả `Uni` (I/O thread), endpoint khác `@RunOnVirtualThread`. JD mô tả "high-performance, non-blocking, reactive model" ⇒ chuẩn bị nói được cả hai và lý do chọn.

**Câu hỏi:** Q92–Q101. **Tài liệu:** [Vert.x Core manual](https://vertx.io/docs/vertx-core/java/), [Mutiny](https://smallrye.io/smallrye-mutiny/), [Quarkus Vert.x reference](https://quarkus.io/guides/vertx-reference), [Using Vert.x API from Quarkus](https://quarkus.io/guides/vertx).

---

## 3. MongoDB — JD: "schema design, indexing, aggregation pipelines, query/performance optimization"

**Cần hiểu tới đâu:** thiết kế document theo **access pattern**, đọc được `explain`, viết aggregation pipeline có index hỗ trợ, nêu được khi nào chọn Mongo thay vì PostgreSQL. Bộ hiện tại chỉ có SQL/JPA/index B-tree (ROADMAP tuần 7–8) — **chưa có gì về MongoDB**.

### 3.1 Schema design: embed hay reference

- Document BSON (JSON nhị phân), tối đa **16 MB** mỗi document. Không có join mặc định; có `$lookup` trong aggregation nhưng đắt hơn join SQL.
- **Embed** khi: dữ liệu đọc **cùng nhau**, quan hệ 1–ít, con không sống độc lập, cần cập nhật nguyên tử trong 1 document (thao tác trên 1 document luôn atomic). **Reference** khi: quan hệ 1–rất nhiều/nhiều–nhiều, con được truy cập riêng, document sẽ phình vô hạn (**unbounded array** là anti-pattern), dữ liệu con đổi thường xuyên.
- Quy tắc: **thiết kế theo câu query phổ biến nhất**, chấp nhận **denormalize** (nhân bản vài field như tên bác sĩ trong lịch hẹn) và tự giữ nhất quán khi dữ liệu gốc đổi. Pattern hay dùng: *subset* (nhúng 10 review mới nhất), *bucket* (gom time-series theo giờ), *computed* (lưu sẵn tổng), *schema versioning* (field `schemaVersion`).
- Có thể ép cấu trúc bằng **`$jsonSchema` validator** trên collection (schema-flexible ≠ schema-less).

```mermaid
flowchart LR
  subgraph Embed["Embed: 1 document"]
    A["appointment: {_id, patient:{id,name}, doctor:{id,name}, slot, status, notes:[...ít]}"]
  end
  subgraph Ref["Reference: nhiều collection"]
    P[patients] --- AP[appointments] --- D[doctors]
  end
```

Ví dụ (lịch hẹn phòng khám — ghi trong JD là domain y tế, chỉ là ví dụ minh hoạ, không phải schema của công ty):

```jsx
db.appointments.insertOne({
  _id: ObjectId(), clinicId: "c1", doctorId: "d9",
  patient: { id: "p77", name: "Nguyen A" },        // denormalize có chủ đích
  slotStart: ISODate("2026-12-20T02:00:00Z"), status: "BOOKED", createdAt: new Date()
})
```

### 3.2 Index

| Loại | Dùng cho |
| --- | --- |
| Single field, **compound** | truy vấn lọc/sắp xếp; thứ tự field quan trọng |
| **Multikey** | field là array (mỗi phần tử một entry) |
| **Unique** | chống trùng (vd. cặp `doctorId+slotStart` chống double-booking) |
| **TTL** | tự xoá document sau thời gian (session, OTP) |
| **Partial / Sparse** | chỉ index tập con (vd. `status: "BOOKED"`) ⇒ index nhỏ |
| **Text**, **2dsphere** | tìm văn bản, địa lý |
- **Quy tắc ESR** cho compound index: **E**quality field trước, rồi **S**ort, rồi **R**ange. Ví dụ query `{doctorId: X, slotStart: {$gte: a, $lt: b}}` sort `slotStart` ⇒ index `{doctorId: 1, slotStart: 1}`.
- **Covered query:** mọi field cần nằm trong index (và loại `_id` nếu không có trong index) ⇒ không đọc document.
- Index có giá: tốn RAM và làm chậm ghi; index không dùng thì xoá (`$indexStats`).

### 3.3 Đọc `explain`

```jsx
db.appointments.find({doctorId:"d9", slotStart:{$gte:ISODate("2026-12-20"), $lt:ISODate("2026-12-21")}})
  .sort({slotStart:1}).explain("executionStats")
```

- Xem **winningPlan**: `IXSCAN` (dùng index) vs **`COLLSCAN`** (quét cả collection — thường là lỗi). Có stage `SORT` trong memory ⇒ index chưa phục vụ sort.
- So **`totalKeysExamined`**, **`totalDocsExamined`** với **`nReturned`**: tỷ lệ gần 1:1 là tốt; docsExamined ≫ nReturned ⇒ index kém chọn lọc.
- Công cụ: **Profiler** (`db.setProfilingLevel`), slow query log, MongoDB Compass, Atlas Performance Advisor.

### 3.4 Aggregation pipeline

Các stage chạy tuần tự, output stage trước là input stage sau: `$match` (lọc), `$project/$addFields`, `$group`, `$sort`, `$limit/$skip`, `$unwind` (xoè array), `$lookup` (join), `$facet` (nhiều pipeline song song), `$merge/$out` (ghi kết quả), `$bucket`.

```jsx
// số lịch hẹn theo bác sĩ trong tuần, chỉ trạng thái đã đặt, top 10
db.appointments.aggregate([
  { $match: { status: "BOOKED", slotStart: { $gte: start, $lt: end } } },   // đặt $match + $sort đầu để dùng index
  { $group: { _id: "$doctorId", total: { $sum: 1 }, firstSlot: { $min: "$slotStart" } } },
  { $sort: { total: -1 } },
  { $limit: 10 },
  { $lookup: { from: "doctors", localField: "_id", foreignField: "_id", as: "doctor" } },
  { $unwind: "$doctor" }
])
```

- **Tối ưu:** `$match` càng sớm càng tốt (mới dùng được index); `$project` bỏ field thừa trước `$group`; `$sort+$limit` kề nhau được tối ưu thành top-k; mỗi stage có giới hạn RAM 100 MB ⇒ `allowDiskUse: true` khi cần; tránh `$lookup` trên collection lớn không có index ở `foreignField`.
- **Phân trang:** `skip(n)` chậm khi n lớn (phải duyệt qua n document) ⇒ dùng **range-based** (`{_id: {$gt: lastId}}` + `limit`).

### 3.5 Giao dịch, nhất quán, nhân bản

- **Replica set**: 1 primary + nhiều secondary; failover bầu primary mới. **Multi-document transaction** (ACID) cần replica set (hoặc sharded cluster); dùng khi thật cần, vì đắt hơn atomic 1 document.
- **Write concern** (`w: "majority"` = ghi được xác nhận bởi đa số node, chống mất dữ liệu khi failover), **read concern** (`majority`, `snapshot`), **read preference** (primary/secondary — đọc secondary có thể trễ).
- **Sharding:** chia dữ liệu theo **shard key**; chọn key có cardinality cao, phân phối đều, không đơn điệu tăng (tránh hot shard) — khó đổi sau này.
- **Change streams** để phản ứng theo thay đổi (nền cho CDC/outbox).
- Mongo hợp: dữ liệu dạng document lồng, schema thay đổi nhanh, đọc theo một khoá, log/event. Postgres hợp: quan hệ phức tạp, join nhiều, ràng buộc toàn vẹn mạnh, giao dịch đa bảng. JD ghi "PostgreSQL/MySQL is a plus" ⇒ hai loại cùng tồn tại.

### 3.6 Mongo trong Quarkus

- **MongoDB with Panache** (`quarkus-mongodb-panache`): `extends PanacheMongoEntity` hoặc repository, `@MongoEntity(collection="…")`, `@BsonProperty`; có bản **reactive** (`ReactivePanacheMongoEntity`) trả `Uni`. Cấu hình `quarkus.mongodb.connection-string=mongodb://…`. Dev Services dựng Mongo container cho dev/test. Với aggregation phức tạp dùng `MongoCollection` (client gốc) hoặc `mongoCollection().aggregate(…)`.
- Panache Mongo **không** có transaction/dirty-checking như JPA: gọi `update()`/`persistOrUpdate()` tường minh.

**Câu hỏi:** Q102–Q109. **Tài liệu:** [MongoDB manual](https://www.mongodb.com/docs/manual/), [Data modeling](https://www.mongodb.com/docs/manual/data-modeling/), [Aggregation pipeline](https://www.mongodb.com/docs/manual/core/aggregation-pipeline/), [Indexes](https://www.mongodb.com/docs/manual/indexes/), [MongoDB with Panache](https://quarkus.io/guides/mongodb-panache), [MongoDB University (free)](https://learn.mongodb.com/).

---

## 4. Bảo mật — JWT, OAuth2/OIDC, mã hoá, quyền riêng tư

JD: *authentication, authorization, encryption, tuân thủ chính sách bảo vệ dữ liệu; JWT, OAuth2/OIDC; nhấn mạnh dữ liệu người dùng (y tế).* Bộ hiện có chỉ dạy Spring Security + JWT ở mức resource server (ROADMAP tuần 9); chưa có OIDC flow, mã hoá, hay Quarkus.

### 4.1 JWT

- **Cấu trúc:** `header.payload.signature` (base64url). Claim thường gặp: `iss` (issuer), `sub`, `aud` (audience), `exp`, `nbf`, `iat`, `jti`, `scope`/`roles`.
- **Ký ≠ mã hoá:** payload chỉ được base64url, **ai cũng đọc được** ⇒ không đặt dữ liệu nhạy cảm (JWE mới mã hoá). Thuật toán: **RS256/ES256** (bất đối xứng, resource server chỉ cần public key qua **JWKS**) tốt hơn **HS256** (chung secret) cho nhiều service.
- **Resource server phải kiểm:** chữ ký (theo `kid` trong JWKS), **`iss`**, **`aud`**, **`exp`/`nbf`**, thuật toán cho phép (chặn `alg: none` và nhầm thuật toán). Token thu hồi khó: dùng **access token ngắn hạn (5–15 phút)** + refresh token, hoặc introspection.
- Lưu token: SPA ưu tiên cookie `HttpOnly; Secure; SameSite` (tránh XSS đọc token); mobile lưu Keychain/Keystore.

### 4.2 OAuth 2.0 và OpenID Connect

- **OAuth2** = uỷ quyền (**authorization**) — access token cho phép gọi API. **OIDC** = lớp **xác thực** (authentication) trên OAuth2: thêm **ID token** (JWT nói "user này là ai"), endpoint **userinfo**, **discovery** (`/.well-known/openid-configuration`), scope `openid`.
- Flow nên dùng: **Authorization Code + PKCE** cho web/mobile/SPA; **Client Credentials** cho service-to-service (máy với máy). **Implicit** và **ROPC (password grant)** không nên dùng (OAuth 2.1 bỏ).
- Token: **access token** (gửi tới API), **ID token** (cho client, không gửi cho API), **refresh token** (đổi access token mới; nên **rotation**, bind client).

```mermaid
sequenceDiagram
  participant U as User / Browser
  participant C as Client app
  participant A as Auth server (Keycloak)
  participant R as Resource server (Quarkus API)
  C->>U: redirect tới /authorize (client_id, scope=openid, code_challenge)
  U->>A: đăng nhập + đồng ý
  A-->>C: redirect với authorization code
  C->>A: POST /token (code + code_verifier PKCE)
  A-->>C: access_token + id_token + refresh_token
  C->>R: GET /api  Authorization: Bearer access_token
  R->>A: (lần đầu) lấy JWKS, cache lại
  R-->>C: 200 sau khi kiểm chữ ký, iss, aud, exp, role
```

### 4.3 Quarkus: OIDC và SmallRye JWT

- **`quarkus-oidc`** — mode **service** (bearer token) hoặc **web-app** (Authorization Code flow, session cookie). Cấu hình tối thiểu: `quarkus.oidc.auth-server-url=https://kc/realms/app`, `quarkus.oidc.client-id=api`. Vai trò lấy từ claim (mặc định `groups` / có thể trỏ tới `realm_access/roles` của Keycloak qua `quarkus.oidc.roles.role-claim-path`). **Dev Services for Keycloak** dựng realm sẵn cho dev/test.
- **`quarkus-smallrye-jwt`** (MicroProfile JWT): xác thực JWT bằng `mp.jwt.verify.publickey.location` + `mp.jwt.verify.issuer`, không cần auth server đầy đủ; inject `JsonWebToken`.
- Phân quyền: `@RolesAllowed("doctor")`, `@Authenticated`, `@PermitAll`; truy cập danh tính qua `SecurityIdentity`; có policy theo path (`quarkus.http.auth.permission.*`) và **fine-grained** (ABAC) bằng `@PermissionsAllowed`. Phân biệt **authN** (là ai) vs **authZ** (được làm gì); luôn kiểm quyền **ở server theo từng object** (chống **BOLA/IDOR** — OWASP API Top 10 #1).

### 4.4 Mã hoá và bảo vệ dữ liệu

| Lớp | Cách làm |
| --- | --- |
| **Trong lúc truyền** | TLS 1.2+/1.3 ở edge và **giữa service**; mTLS trong mesh/zero-trust; HSTS |
| **Lưu trữ (at rest)** | mã hoá đĩa/DB (TDE, volume encryption); backup cũng mã hoá |
| **Trường nhạy cảm** | **field-level / envelope encryption**: data key mã hoá dữ liệu, data key được bọc bởi master key trong **KMS/Vault**; xoay khoá định kỳ |
| **Mật khẩu** | băm có salt bằng thuật toán chậm: **Argon2id / bcrypt / scrypt**; không MD5/SHA thường |
| **Bí mật cấu hình** | Vault/K8s Secret (lưu ý Secret mặc định chỉ base64, cần bật encryption at rest) / SealedSecrets; không commit |
| **Log** | **không log PII/token**; mask số điện thoại, CCCD, bệnh án; log truy cập có audit trail |
| **Truy cập** | RBAC + nguyên tắc **least privilege**; **audit log** mọi lần đọc hồ sơ nhạy cảm; xoá/ẩn danh (anonymize) khi hết hạn lưu trữ |

**Quyền riêng tư (Việt Nam, liên quan JD y tế):** *Luật Bảo vệ dữ liệu cá nhân (Luật 91/2025/QH15) có hiệu lực từ **1/1/2026***, xác lập quyền được biết, đồng ý, truy cập, chỉnh sửa, xoá dữ liệu ([Bộ Công an](https://mps.gov.vn/bai-viet/luat-bao-ve-du-lieu-ca-nhan-chinh-thuc-co-hieu-luc-thi-hanh-tu-ngay-01-01-2026-1767186124)); Luật có điều riêng (Điều 26) về bảo vệ dữ liệu **thông tin sức khỏe**. Hãy đọc văn bản gốc trước khi tuyên bố chi tiết nghĩa vụ — phần dưới đây là nguyên tắc kỹ thuật chung: **thu thập tối thiểu, có mục đích, có đồng ý (consent), ghi nhận ai truy cập, mã hoá, giới hạn thời gian lưu, có quy trình báo sự cố**.

**Câu hỏi:** Q110–Q115. **Tài liệu:** [RFC 7519 JWT](https://datatracker.ietf.org/doc/html/rfc7519), [OAuth 2.0 (oauth.net)](https://oauth.net/2/), [OpenID Connect Core](https://openid.net/specs/openid-connect-core-1_0.html), [Quarkus OIDC bearer](https://quarkus.io/guides/security-oidc-bearer-token-authentication), [OWASP API Security Top 10](https://owasp.org/API-Security/), [Keycloak docs](https://www.keycloak.org/documentation).

---

## 5. Messaging và cache: Kafka (sâu hơn), RabbitMQ, Redis

Bộ hiện có đã nói Kafka cơ bản (tuần 17: partition, consumer group, idempotent consumer, outbox) và Redis cache-aside. **Thiếu:** RabbitMQ, so sánh Kafka vs RabbitMQ, Redis ngoài cache, và cách dùng trong Quarkus/Vert.x. JD: *"hands-on experience with Redis and Kafka/RabbitMQ"*.

### 5.1 Kafka — bổ sung

- **Thứ tự** chỉ bảo đảm **trong một partition** ⇒ cùng key (vd. `appointmentId`) vào cùng partition. Số partition giới hạn song song của consumer group và **khó giảm** sau này.
- **Offset commit:** auto-commit có thể mất/lặp message; thường commit **sau khi xử lý xong** ⇒ at-least-once ⇒ consumer **idempotent**. Rebalance làm lặp message ⇒ càng cần idempotent.
- **Producer:** `acks=all` + `enable.idempotence=true` (chống trùng do retry trong một session producer), `retries`, `delivery.timeout.ms`. **Transactions** của Kafka cho exactly-once trong luồng Kafka→Kafka, không bao quát side-effect ngoài Kafka (DB, email).
- **Lỗi xử lý:** retry có backoff ⇒ **retry topic** ⇒ **DLQ/DLT** (poison message) kèm metadata lỗi; theo dõi **consumer lag**.
- **Schema:** Avro/Protobuf + Schema Registry; quy tắc tương thích (backward/forward) để đổi schema không phá consumer.
- **Quarkus (SmallRye Reactive Messaging):**

```java
@ApplicationScoped
public class BookingEvents {
  @Incoming("booking-requests")                       // mp.messaging.incoming.booking-requests.connector=smallrye-kafka
  @Outgoing("booking-confirmed")
  public Uni<Message<BookingConfirmed>> handle(Message<BookingRequested> in) {
    return service.confirm(in.getPayload())
        .map(c -> Message.of(c).withAck(in::ack).withNack(in::nack));   // ack thủ công sau khi xử lý xong
  }
}
```

Cấu hình: `mp.messaging.incoming.booking-requests.topic=…`, `.group.id=…`, `.failure-strategy=dead-letter-queue|fail|ignore`, `.commit-strategy=…` ([Kafka guide](https://quarkus.io/guides/kafka)). Ack/nack gắn trên `Message`.

### 5.2 RabbitMQ

- Mô hình **AMQP**: producer → **exchange** → (theo **binding** + routing key) → **queue** → consumer. Loại exchange: **direct** (khớp đúng key), **fanout** (broadcast), **topic** (khớp pattern `a.*.b`), **headers**.
- **Độ tin cậy:** queue **durable** + message **persistent**, **publisher confirms**, consumer **manual ack** (`ack/nack/requeue`), **prefetch (QoS)** để không dồn quá nhiều message vào một consumer; **DLX** (dead-letter exchange) + TTL để làm retry/DLQ; **quorum queue** (Raft, nên dùng thay classic mirrored queue).
- Message bị **xoá sau khi ack**; không replay như Kafka (trừ **Streams** của RabbitMQ). Thứ tự chỉ bảo toàn trong một queue với một consumer.

|  | Kafka | RabbitMQ |
| --- | --- | --- |
| Mô hình | **log** phân vùng, message lưu theo retention, consumer tự quản offset | **broker**  • queue, message xoá sau ack |
| Throughput / replay | rất cao, replay dễ | thấp hơn, replay không mặc định |
| Routing | chủ yếu theo topic/partition key | linh hoạt (exchange, routing key, header) |
| Hợp | event streaming, event sourcing, CDC, log pipeline | task queue, RPC kiểu request-reply, routing phức tạp, workflow công việc |

### 5.3 Redis

- **Cấu trúc dữ liệu:** String, Hash, List, Set, **Sorted Set** (leaderboard, rate-limit sliding window), Bitmap, HyperLogLog, **Stream** (log message nhẹ + consumer group), Geo.
- **Dùng cho:** cache (cache-aside, TTL + jitter), session, **rate limit** (token bucket/sliding window bằng Lua hoặc `INCR+EXPIRE`), **distributed lock** (`SET key val NX PX ttl` + token để chỉ chủ khoá mở; lock chỉ là *tối ưu hiệu năng*; chống mất an toàn khi pause/GC cần **fencing token**; Redlock còn tranh cãi), **pub/sub** (không bền: subscriber offline là mất), hàng đợi nhẹ.
- **Eviction:** `maxmemory-policy` — `allkeys-lru`, `volatile-ttl`, `noeviction`… Cache dùng `allkeys-lru/lfu`. **Persistence:** RDB (snapshot), AOF (log ghi); cache thuần có thể tắt.
- **Nhân bản/mở rộng:** replica + **Sentinel** (failover), **Cluster** (16384 hash slot chia giữa các node; multi-key cần cùng slot ⇒ dùng **hash tag** `{user42}:cart`).
- **Single-threaded** cho command execution (nhanh vì in-memory) ⇒ lệnh chậm (`KEYS *`, value khổng lồ) chặn tất cả; dùng `SCAN`, tránh big key/hot key.
- **Quarkus:** `quarkus-redis-client` (`RedisDataSource` có API typed, `ReactiveRedisDataSource` trả `Uni`), hoặc `quarkus-cache` (Caffeine, hoặc Redis cache). **Vert.x:** `vertx-redis-client` (non-blocking, pipeline).
- **Hai tầng cache:** Caffeine in-process (L1) + Redis (L2); invalidate L1 bằng pub/sub; chấp nhận stale ngắn.

**Câu hỏi:** Q116–Q121. **Tài liệu:** [Kafka docs](https://kafka.apache.org/documentation/), [RabbitMQ tutorials](https://www.rabbitmq.com/tutorials), [Redis docs](https://redis.io/docs/latest/), [Quarkus Kafka guide](https://quarkus.io/guides/kafka), [Quarkus Redis](https://quarkus.io/guides/redis).

---

## 6. Microservices và distributed systems — các pattern JD gọi tên

JD: *cross-service data consistency (Saga, Outbox, idempotency), fault tolerance (retries, timeouts, circuit breakers), distributed caching, distributed tracing, centralized logging.* Bộ hiện có đã nhắc Saga/Outbox/idempotency/circuit breaker ở mức "đáp án mẫu" và PROJECTS M2–M3. Phần này **đào sâu và gắn với Quarkus**.

### 6.1 Vì sao không dùng giao dịch phân tán

- Mỗi service sở hữu DB riêng (**database per service**) ⇒ không có một `BEGIN…COMMIT` chung. **2PC/XA** chặn tài nguyên, coordinator là điểm chết, kém chịu lỗi mạng ⇒ hiếm dùng giữa microservice.
- Thay vào đó: **nhất quán cuối cùng (eventual consistency)** bằng event/saga + idempotency. Theo **CAP**: khi network partition phải chọn C hoặc A; hệ y tế/đặt lịch thường chọn **an toàn dữ liệu** cho ghi quan trọng nhưng vẫn cho đọc bản cũ.

### 6.2 Saga

- **Saga** = chuỗi **local transaction**; mỗi bước có **compensating action** (hoàn tác nghiệp vụ, không phải rollback kỹ thuật) khi bước sau fail. Compensation phải **idempotent** và có thể **retry**.
- **Choreography:** service nghe event của nhau, không có người điều phối. Đơn giản với 2–3 bước, nhưng luồng "ẩn" trong code, khó theo dõi, dễ vòng lặp phụ thuộc.
- **Orchestration:** một **orchestrator** (state machine, vd. một service riêng, Temporal/Camunda, hay bảng `saga_state`) ra lệnh từng bước. Dễ thấy toàn cục, dễ timeout/retry, nhưng thêm một thành phần.
- **Cần có:** `sagaId`/correlation id, bảng trạng thái, **timeout** cho bước treo, **semantic lock** (đánh dấu `PENDING` để người khác không đụng), chấp nhận trạng thái trung gian nhìn thấy được (không có isolation).

```mermaid
sequenceDiagram
  participant O as Order svc
  participant P as Payment svc
  participant S as Stock svc
  O->>O: tạo order PENDING + ghi outbox
  O-->>P: OrderCreated
  P->>P: trừ tiền
  P-->>S: PaymentCompleted
  S->>S: giữ hàng (fail: hết hàng)
  S-->>P: StockFailed
  P->>P: refund (compensation)
  P-->>O: PaymentRefunded
  O->>O: order CANCELLED
```

### 6.3 Outbox, inbox và idempotency (đào sâu)

- **Dual-write problem:** ghi DB và publish event là 2 hệ ⇒ một trong hai fail ⇒ lệch. **Transactional outbox**: ghi bản ghi nghiệp vụ + dòng `outbox` **cùng một transaction**, **relay** gửi ra broker.
    - **Polling publisher:** job quét `outbox WHERE sent=false ORDER BY id`, gửi, đánh dấu. Dễ làm, thêm tải DB, thứ tự theo id; nhiều instance cần `FOR UPDATE SKIP LOCKED` hoặc lock.
    - **CDC (Debezium):** đọc transaction log (Postgres WAL, MongoDB oplog/change stream) ⇒ độ trễ thấp, không poll. Debezium có **Outbox Event Router** ([docs](https://debezium.io/documentation/reference/stable/transformations/outbox-event-router.html)). Quarkus có extension Debezium/Hibernate outbox tuỳ phiên bản; kiểm tra tài liệu hiện hành trước khi dựa vào.
    - Với **MongoDB:** outbox cần cả document nghiệp vụ và event trong **cùng transaction** (multi-doc transaction, yêu cầu replica set) hoặc nhúng event vào chính document rồi dùng change stream.
- **Inbox / processed_event:** consumer ghi `(messageId)` vào bảng có **unique** trong cùng transaction với xử lý ⇒ nhận lại cùng message thì bỏ qua (idempotent receiver).
- **Idempotency key cho API** (`POST`): xem Q76 (đã có); thêm: key phải **gắn với user/tenant**, hết hạn sau N giờ, xử lý "request đang chạy" (409/lock) và "cùng key khác body" (422).
- **Idempotent bằng thiết kế:** `PUT /resource/{id}` ghi đè; "set status = X" thay vì "increment"; dùng version/**optimistic lock** (`expectedVersion`).

### 6.4 Fault tolerance

| Cơ chế | Ý chính | MicroProfile FT (Quarkus) |
| --- | --- | --- |
| **Timeout** | mọi lời gọi ra ngoài phải có deadline; timeout < timeout của người gọi (đừng để request treo hơn caller) | `@Timeout(2000)` |
| **Retry** | chỉ retry lỗi **tạm thời** và thao tác **idempotent**; **exponential backoff + jitter**; giới hạn số lần/tổng thời gian ("retry budget") để không khuếch đại tải | `@Retry(maxRetries=3, delay=200, jitter=100, retryOn=…)`; `@ExponentialBackoff` (SmallRye) |
| **Circuit breaker** | CLOSED → (tỷ lệ lỗi vượt ngưỡng) OPEN (fail nhanh) → sau thời gian chờ HALF-OPEN (cho vài request thử) → CLOSED/OPEN | `@CircuitBreaker(requestVolumeThreshold=20, failureRatio=0.5, delay=10000, successThreshold=2)` |
| **Bulkhead** | giới hạn đồng thời để một dependency chậm không nuốt hết thread/connection | `@Bulkhead(value=10, waitingTaskQueue=20)` |
| **Fallback** | trả giá trị an toàn/cache/degraded | `@Fallback(fallbackMethod="…")` |
| **Rate limit / load shedding** | bảo vệ service khi quá tải | `@RateLimit` (SmallRye) hoặc ở gateway |
- Thứ tự áp dụng thực tế (vòng ngoài → trong): `Fallback → Retry → CircuitBreaker → Timeout → Bulkhead → method` (mặc định thứ tự MicroProfile FT). Retry **bên trong** circuit breaker sẽ đếm mỗi lần thử là một lỗi.
- Với async/non-blocking: dùng `@Asynchronous` hoặc method trả `Uni` (SmallRye FT hỗ trợ non-blocking với `@AsynchronousNonBlocking`) — nhớ không chặn event loop trong fallback.

```java
@ApplicationScoped
public class PricingClientFacade {
  @Inject @RestClient PricingClient client;

  @Timeout(800)
  @Retry(maxRetries = 2, delay = 100, jitter = 50, retryOn = IOException.class)
  @CircuitBreaker(requestVolumeThreshold = 10, failureRatio = 0.5, delay = 5000)
  @Fallback(fallbackMethod = "cached")
  public Price quote(String sku) { return client.quote(sku); }

  Price cached(String sku) { return PriceCache.lastKnown(sku); }
}
```

### 6.5 Distributed caching

- **Cache-aside** với Redis (Q78); thêm: **stampede** (single-flight/lock + TTL jitter), **penetration** (key không tồn tại ⇒ cache giá trị rỗng ngắn hạn hoặc Bloom filter), **hot key** (nhân bản key, L1 local), **invalidation** (xoá khi ghi, event-driven invalidate qua Kafka/pub-sub), chọn **TTL** theo độ tươi chấp nhận được.
- Dữ liệu y tế/cá nhân: cân nhắc **không cache** dữ liệu nhạy cảm hoặc mã hoá, TTL ngắn, tách theo tenant/user trong key.

### 6.6 Distributed tracing và centralized logging

- **Trace** = cây **span** của một request qua nhiều service; mỗi span có `traceId`, `spanId`, `parentSpanId`, thời gian, attribute. Lan truyền qua header **W3C `traceparent`** (`00-<traceId>-<spanId>-<flags>`) ⇒ mọi client/server/producer/consumer phải **propagate context**; Kafka/RabbitMQ truyền qua header message.
- **OpenTelemetry (OTel):** API/SDK + **Collector** (nhận OTLP, xử lý, xuất tới Jaeger/Tempo/…); Quarkus: `quarkus-opentelemetry` với `quarkus.otel.exporter.otlp.endpoint`, tự instrument REST, REST client, JDBC, Kafka, Redis…; log pattern thêm `traceId=%X{traceId}` ([guide](https://quarkus.io/guides/opentelemetry)). Quarkus 4: extension `quarkus-observation` (`@Observed`) cho metric + trace cùng lúc.
- **Sampling:** *head* (quyết định ở đầu, rẻ, mất trace lỗi hiếm) vs *tail* (Collector giữ trace lỗi/chậm, tốn bộ nhớ).
- **Centralized logging:** log **JSON có cấu trúc** ra stdout (12-factor) ⇒ agent (**Fluent Bit/Filebeat**) ⇒ **Elasticsearch/OpenSearch** (hoặc **Loki**) ⇒ **Kibana/Grafana**. Mỗi dòng có `traceId`, `service`, `level`, `userId` (đã ẩn nếu nhạy cảm). Quarkus: `quarkus-logging-json`. Đặt retention + index lifecycle, **không log PII**.
- **Ba trụ cột + giám sát:** metrics (RED cho service, USE cho tài nguyên) ⇒ alert theo SLO; logs ⇒ chi tiết sự kiện; traces ⇒ đường đi và độ trễ. Một sự cố điển hình: alert p95 tăng (metrics) ⇒ mở trace chậm (traces) ⇒ xem log cùng `traceId`.

**Câu hỏi:** Q122–Q129. **Tài liệu:** [microservices.io patterns (Saga, Outbox, …)](https://microservices.io/patterns/), [Debezium Outbox](https://debezium.io/documentation/reference/stable/transformations/outbox-event-router.html), [Quarkus SmallRye FT guide](https://quarkus.io/guides/smallrye-fault-tolerance), [OpenTelemetry docs](https://opentelemetry.io/docs/), [W3C Trace Context](https://www.w3.org/TR/trace-context/).

---

## 7. Mindset & quy trình: OOP, Design Pattern, Clean Architecture, Git, Agile/Scrum

JD: *OOP, Design Patterns, Clean Architecture; Git; Agile/Scrum; viết unit/integration test, code review, đề xuất coding convention; tài liệu kỹ thuật và API spec.* Bộ hiện có: SOLID (Q79), review code (Q81), phần testing. **Thiếu:** Clean Architecture cụ thể, design pattern có hệ thống, Git workflow, Scrum.

### 7.1 Clean Architecture / Hexagonal áp vào Quarkus

```mermaid
flowchart LR
  subgraph Outer["Framework & Drivers"]
    REST["REST resource (Quarkus REST)"]
    REPO["Panache / Mongo repository"]
    MSG["Kafka adapter"]
  end
  subgraph Inner["Application + Domain"]
    UC["Use cases (service)"]
    ENT["Entities / value objects"]
    PORT["Ports: interface Repository, EventPublisher"]
  end
  REST --> UC
  UC --> ENT
  UC --> PORT
  REPO -. implements .-> PORT
  MSG -. implements .-> PORT
```

- **Dependency rule:** phụ thuộc chỉ hướng **vào trong**; domain **không import** `jakarta.ws.rs`, Panache, Kafka. Adapter bên ngoài implement **port** (interface) do tầng trong định nghĩa.
- Cấu trúc package gợi ý: `domain` (entity, value object, domain service), `application` (use case, port), `adapter.in.rest`, `adapter.out.persistence`, `adapter.out.messaging`. Test domain bằng JUnit thuần (không `@QuarkusTest`), test adapter bằng `@QuarkusTest` + Dev Services; **ArchUnit** chặn domain phụ thuộc framework (Project 2 M6).
- **Đánh đổi:** nhiều lớp/mapping DTO ⇄ entity; với CRUD đơn giản là thừa — nói được *khi nào không áp dụng* khi phỏng vấn. Clean ≈ Hexagonal ≈ Onion (cùng ý: domain ở giữa).

### 7.2 Design pattern hay hỏi (nhớ ví dụ có trong framework)

| Pattern | Ý | Gặp ở đâu |
| --- | --- | --- |
| **Strategy** | đổi thuật toán lúc chạy qua interface | nhiều `PaymentProvider` bean + chọn theo qualifier |
| **Factory / Abstract Factory** | tạo object ẩn lớp cụ thể | CDI `@Produces` |
| **Builder** | dựng object phức tạp từng bước | `HttpRequest.newBuilder()`, Vert.x `WebClient` |
| **Singleton** | một instance | `@ApplicationScoped`/`@Singleton` (thread-safety!) thay Singleton tĩnh |
| **Observer** | publish/subscribe | CDI events, event bus |
| **Decorator / Proxy** | bọc để thêm hành vi | CDI interceptor/decorator, client proxy, `@Transactional` |
| **Adapter** | đổi interface | adapter ra DB/Kafka trong hexagonal |
| **Template Method** | khung thuật toán, bước con override | `AbstractVerticle` `start/stop` |
| **Chain of Responsibility** | chuỗi handler | JAX-RS filter, Vert.x `Router` handler |
| **Repository, Unit of Work** | (pattern kiến trúc) | Panache repository, persistence context |

### 7.3 Git và làm việc nhóm

- **Branching:** *trunk-based* (nhánh ngắn, merge hằng ngày, feature flag) vs *GitFlow* (develop/release/hotfix, nặng). **Merge** giữ lịch sử, **rebase** làm lịch sử thẳng (không rebase nhánh dùng chung); **squash** gom commit.
- **Merge Request (GitLab):** mô tả vì sao/thay đổi gì/cách test, pipeline xanh, ≥ 1 approver, nhỏ (< ~400 dòng), review theo Q81. **Conventional Commits** (`feat:`, `fix:`) hỗ trợ changelog tự động.
- Lệnh nên thạo: `git rebase -i`, `cherry-pick`, `bisect`, `reflog`, `stash`, `reset --soft/--hard` vs `revert` (an toàn trên nhánh chung).

### 7.4 Agile / Scrum

- **Vai trò:** Product Owner (backlog, ưu tiên), Scrum Master (quy trình), Developers. **Sự kiện:** Sprint (1–4 tuần), Sprint Planning, Daily, Review, Retrospective. **Artifact:** Product Backlog, Sprint Backlog, Increment + **Definition of Done**.
- **Ước lượng:** story point (độ phức tạp tương đối, không phải giờ), planning poker; chia story theo lát dọc (vertical slice) thay vì theo lớp; velocity chỉ để dự báo, không để so sánh team.
- Phần của backend dev: làm rõ **acceptance criteria** và **API contract** (OpenAPI) với Frontend/Mobile/QA *trước* khi code; ước lượng kèm rủi ro; báo sớm khi trượt; viết **tài liệu kỹ thuật**: README, ADR (quyết định kiến trúc), runbook (cách xử lý sự cố), OpenAPI.
- **API-first:** viết/duyệt spec OpenAPI trước ⇒ Frontend/Mobile dùng mock server song song; contract test (Pact/Schemathesis) tránh lệch. Quarkus sinh spec từ code qua SmallRye OpenAPI hoặc ngược lại sinh code từ spec.

**Câu hỏi:** Q130–Q134. **Tài liệu:** [The Clean Architecture (Uncle Bob)](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html), [Hexagonal architecture (Cockburn)](https://alistair.cockburn.us/hexagonal-architecture/), [Scrum Guide](https://scrumguides.org/), [Refactoring Guru — patterns](https://refactoring.guru/design-patterns), [Pro Git (free)](https://git-scm.com/book/en/v2).

---

## 8. DevOps và vận hành (nice-to-have trong JD): GraalVM native, Docker, K8s, GitLab CI, ArgoCD, giám sát

JD nice-to-have: *native image bằng GraalVM, Docker, Kubernetes, CI/CD với **GitLab CI và ArgoCD**, vận hành microservice với **Grafana, Prometheus, ELK, OpenTelemetry**.* ROADMAP tuần 16–18 đã có Docker/K8s/Actuator/OTel/Prometheus ở mức Spring + GitHub Actions; **thiếu** GraalVM native, GitLab CI, ArgoCD, ELK.

### 8.1 GraalVM native image

- **AOT:** biên dịch trước ra executable theo **closed-world assumption** (chỉ code truy cập được lúc build mới vào binary) ⇒ **khởi động ms, RSS thấp**, không cần JVM lúc chạy. Quarkus dùng **Mandrel** (bản GraalVM tập trung native-image) hoặc GraalVM.
- **Đánh đổi:** build chậm (phút) và tốn RAM; **không có JIT** ⇒ throughput đỉnh thường thấp hơn JVM warm (PGO giúp); reflection/dynamic proxy/resource/JNI phải **khai báo** (Quarkus extension lo phần lớn; còn lại `@RegisterForReflection`, `reflect-config.json`); không có dynamic class loading/agent; debug/profile khác.
- **Build với Quarkus:** `./mvnw package -Dnative` (cần GraalVM/Mandrel cài sẵn) hoặc `-Dquarkus.native.container-build=true` (build trong container); Gradle: `-Dquarkus.native.enabled=true`. Test native: `@QuarkusIntegrationTest`. Dockerfile `Dockerfile.native-micro` cho image rất nhỏ. Hợp: serverless, scale-to-zero, nhiều instance nhỏ; không bắt buộc cho service chạy lâu, tải đều. ([Building a native executable](https://quarkus.io/guides/building-native-image))

### 8.2 Docker và Kubernetes cho Quarkus

- Quarkus sinh sẵn `src/main/docker/Dockerfile.jvm|legacy-jar|native|native-micro`; hoặc extension `quarkus-container-image-jib/docker` build image không cần Dockerfile. Chạy **non-root**, image nhỏ, **không** nhét secret vào image.
- `quarkus-kubernetes` sinh manifest (`kubernetes.yml`) từ `application.properties`; probe trỏ `/q/health/live`, `/q/health/ready`, `/q/health/started`; đặt **requests/limits**; với JVM đặt `-XX:MaxRAMPercentage`; HPA theo CPU/custom metric.

### 8.3 GitLab CI/CD

- Pipeline khai báo trong `.gitlab-ci.yml`: **stages** (`build → test → package → deploy`), **job**, **rules** (chạy khi nào), **cache** (`.m2`), **artifacts**, **variables** (secret để ở *masked/protected* CI variables), **environments**, **runners** (shared/self-hosted; Docker executor).
- Test dùng Testcontainers/Dev Services trong CI cần Docker: dùng **docker-in-docker (`services: docker:dind`)** hoặc runner có socket; bật `TESTCONTAINERS_*` phù hợp.

```yaml
stages: [build, test, package, release]
variables:
  MAVEN_OPTS: "-Dmaven.repo.local=$CI_PROJECT_DIR/.m2"
cache: { key: "$CI_COMMIT_REF_SLUG", paths: [.m2/] }

test:
  stage: test
  image: maven:3.9-eclipse-temurin-21
  services: [docker:dind]
  script: [./mvnw -B verify]
  artifacts: { when: always, reports: { junit: target/surefire-reports/TEST-*.xml } }

package:
  stage: package
  image: docker:27
  services: [docker:dind]
  rules: [{ if: '$CI_COMMIT_BRANCH == $CI_DEFAULT_BRANCH' }]
  script:
    - docker build -f src/main/docker/Dockerfile.jvm -t $CI_REGISTRY_IMAGE:$CI_COMMIT_SHORT_SHA .
    - docker push $CI_REGISTRY_IMAGE:$CI_COMMIT_SHORT_SHA
```

### 8.4 ArgoCD và GitOps

- **GitOps:** trạng thái mong muốn của cluster nằm trong **Git**; một controller trong cluster (**Argo CD**) so sánh Git với live state và **sync**. CI (GitLab) chỉ build/test/push image và **sửa tag trong repo manifest**; **CD do Argo CD kéo (pull)** — cluster không cần mở credential cho CI.
- Khái niệm: **Application** (CRD: repo, path, destination cluster/namespace), **sync policy** (manual/automated, `prune` xoá resource thừa, `selfHeal` tự sửa drift), **Health/Sync status**, **rollback** = revert commit hoặc sync revision cũ, **App of Apps/ApplicationSet** cho nhiều service/môi trường, **Kustomize/Helm** để khác biệt theo môi trường. Tách **repo code** và **repo config/manifest**.

```mermaid
flowchart LR
  D[Dev push code] --> G1[GitLab repo code]
  G1 --> CI[GitLab CI: test, build image, push registry]
  CI -->|MR/commit đổi image tag| G2[GitLab repo manifests]
  G2 <-->|pull + so sánh| ARGO[Argo CD trong cluster]
  ARGO -->|sync| K8S[Kubernetes: Deployment, Service...]
```

### 8.5 Giám sát: Prometheus, Grafana, ELK, OpenTelemetry

- **Prometheus** *kéo* (scrape) metric từ `/q/metrics` (Micrometer registry) theo ServiceMonitor/annotation; **PromQL** (`rate(http_server_requests_seconds_count[5m])`, `histogram_quantile(0.95, …)`); **Alertmanager**. **Grafana** vẽ dashboard (RED, JVM, Kafka lag) và alert.
- **ELK/EFK:** Elasticsearch (lưu + tìm), Logstash/Fluent Bit/Filebeat (thu + biến đổi), Kibana (xem). Chú ý chi phí lưu, **index lifecycle**, mapping explosion, che PII.
- **OpenTelemetry:** một chuẩn cho **trace + metric + log**; Collector làm trung tâm (nhận OTLP ⇒ Tempo/Jaeger/Prometheus/Loki). Quarkus 4: OTel metric/log **stable và bật mặc định**; dùng song song Micrometer-Prometheus sẽ cho **hai bộ metric độc lập** (xem migration guide).
- **Kỹ năng xử lý sự cố** (JD: "collaborate with DevOps to troubleshoot production incidents"): bắt đầu từ **tác động và thời gian bắt đầu** ⇒ thay đổi gần nhất (deploy, config) ⇒ metrics (RED) ⇒ trace chậm ⇒ log theo traceId ⇒ thread dump/heap/JFR ⇒ giảm thiểu trước (rollback, scale, tắt feature flag) rồi mới tìm nguyên nhân gốc ⇒ postmortem không đổ lỗi.

**Câu hỏi:** Q135–Q139. **Tài liệu:** [Quarkus native image](https://quarkus.io/guides/building-native-image), [GraalVM Native Image](https://www.graalvm.org/latest/reference-manual/native-image/), [GitLab CI/CD docs](https://docs.gitlab.com/ci/), [Argo CD docs](https://argo-cd.readthedocs.io/), [Prometheus docs](https://prometheus.io/docs/), [Grafana docs](https://grafana.com/docs/), [Elastic docs](https://www.elastic.co/docs).

---

## 9. Domain y tế (nice-to-have): HIS/CIS, chuẩn dữ liệu, bảo mật

JD công ty (META MED, mô tả trong tin: hệ sinh thái giải pháp y tế số — You Med đặt lịch, Doctor Workspace cho bác sĩ, Y360 cho dược sĩ, HEDIMA marketing y tế). Domain là **nice-to-have**, nên học ở mức "đủ để nói chuyện và hỏi đúng câu", không cần chuyên gia.

### 9.1 Từ vựng và hệ thống

| Thuật ngữ | Nghĩa |
| --- | --- |
| **HIS** (Hospital Information System) | hệ thống quản lý bệnh viện: tiếp đón, thu phí, kho dược, giường bệnh, báo cáo |
| **CIS** (Clinical Information System) | phần lâm sàng: hồ sơ, y lệnh, kết quả, ghi chú bác sĩ/điều dưỡng |
| **EMR/EHR** | hồ sơ bệnh án điện tử (EMR trong 1 cơ sở; EHR chia sẻ liên cơ sở) |
| **LIS / RIS / PACS** | xét nghiệm / chẩn đoán hình ảnh / lưu và xem ảnh (chuẩn **DICOM**) |
| **Mã hoá chuẩn** | **ICD-10** (bệnh), **LOINC** (xét nghiệm), **SNOMED CT** (thuật ngữ lâm sàng) |

### 9.2 Chuẩn trao đổi dữ liệu

- **HL7 v2:** tin nhắn dạng text phân cách bằng `|` (vd. ADT nhập/xuất viện, ORM y lệnh, ORU kết quả); rất phổ biến ở HIS/LIS cũ. **HL7 FHIR (R4):** API kiểu REST + JSON với các **resource** (`Patient`, `Encounter`, `Observation`, `Appointment`, `Practitioner`), `Bundle`, search param (`GET /Patient?name=…`). Biết đọc một resource FHIR và map với REST/JSON bình thường là đủ ở mức entry.
- Việt Nam: có **VN Core FHIR Implementation Guide** (bản nháp cộng đồng v0.10.0, *chưa* phải tiêu chuẩn nhà nước theo chính trang đó) — [fhir.hl7.org.vn](https://fhir.hl7.org.vn/). Văn bản pháp lý liên quan: **Thông tư 13/2025/TT-BYT** (6/6/2025) hướng dẫn thực hiện **bệnh án điện tử** ([bản dịch](https://english.luatvietnam.vn/y-te/circular-13-2025-tt-byt-electronic-medical-records-402396-d1.html)); **Luật Bảo vệ dữ liệu cá nhân 91/2025/QH15** (hiệu lực 1/1/2026). Đọc nguyên văn khi cần kết luận; tài liệu này không phải tư vấn pháp lý. HIPAA/GDPR là luật Mỹ/EU — chỉ dùng làm tham chiếu thực hành tốt, đừng nói là bắt buộc ở VN.

### 9.3 Yêu cầu kỹ thuật điển hình cho dữ liệu y tế

- **Consent** rõ ràng theo mục đích; **RBAC/ABAC** theo vai trò (bác sĩ chỉ xem bệnh nhân của mình), cơ chế *break-glass* (cấp cứu xem vượt quyền, **ghi audit đặc biệt**).
- **Audit trail bất biến** (ai xem/sửa hồ sơ nào, lúc nào, từ đâu); không sửa/xoá cứng bản ghi y tế, dùng **versioning/soft delete**.
- **Mã hoá** in transit/at rest + field-level cho định danh; **de-identification/pseudonymization** khi dùng dữ liệu cho phân tích/marketing (HEDIMA-kiểu use-case cần đặc biệt cẩn thận: tách dữ liệu định danh khỏi phân tích, cần đồng ý).
- **Tính sẵn sàng và toàn vẹn** quan trọng hơn tốc độ: idempotency cho đặt lịch/đơn thuốc, không mất thao tác khi lỗi, backup + kiểm thử khôi phục.
- **Đặt lịch khám — bài toán mẫu:** slot theo bác sĩ/phòng khám; chống đặt trùng bằng **unique index** (`doctorId+slotStart`) hoặc cập nhật có điều kiện (`findOneAndUpdate({slotId, status:"FREE"}, {$set:{status:"HELD"}})`), giữ chỗ có hạn (TTL), múi giờ lưu UTC + hiển thị local, nhắc lịch (notification qua queue, idempotent), huỷ/đổi lịch + chính sách, race giữa 2 người đặt cùng slot.

**Câu hỏi:** Q140–Q142 (+ câu hỏi nên hỏi lại công ty ở mục 12). **Tài liệu:** [HL7 FHIR R4](https://hl7.org/fhir/R4/), [FHIR resource Patient](https://hl7.org/fhir/R4/patient.html), [VN Core FHIR IG](https://fhir.hl7.org.vn/).

---

## 10. Đặt vào lộ trình 20 tuần ở đâu

Giả định: giữ nguyên Phase 1–5 trong [ROADMAP.md](https://app.notion.com/p/Java-Backend-l-tr-nh-l-n-m-c-3-n-m-kinh-nghi-m-431e7ad287f181f48ad5eca2089775be?pvs=21) và cộng thêm **~3–4 giờ/tuần** ở tuần 5–20, cộng **Track Q** (capstone Quarkus/Vert.x) ở tuần 19–22. Mock phỏng vấn dời sang tuần 23–24. Tổng thêm **~55–65 giờ** (ước lượng). Nếu Dat chỉ nhắm riêng JD này, có thể làm **lộ trình nhanh 4 tuần** (cuối mục).

| Tuần ROADMAP | Chủ đề gốc | **Thêm theo JD** (bổ sung theo JD JobsGo) | Giờ thêm | Lab |
| --- | --- | --- | --- | --- |
| 5–6 | Spring core, MVC | §1.1–1.4 đọc song song: bảng quy đổi Spring ⇄ Quarkus, CDI | 3 | L1 |
| 7–8 | SQL, JPA | §3 **MongoDB**: schema, index, `explain`, aggregation | 5 | L6 |
| 9 | Security | §4 JWT/OIDC/PKCE, Keycloak; Quarkus OIDC | 4 | L7 |
| 10 | Cache, resilience | §5.3 Redis sâu; §6.4 MicroProfile FT | 3 | L12 |
| 13–14 | Concurrency, virtual threads | §2 **Vert.x**: event loop, verticle, event bus, Future; Mutiny; reactive vs virtual threads | 8 | L3, L4, L5 |
| 15 | JVM, profiling | §2.5 tìm code block event loop (thread dump, BlockHound) | 1 | L3 |
| 16 | Observability | §6.6 trace/log tập trung; ELK/Loki, OTel Collector | 3 | L11 |
| 17 | Kafka | §5.1–5.2 Kafka (Reactive Messaging), RabbitMQ; §6.2–6.3 Saga, outbox, inbox | 5 | L8 |
| 18 | Docker, K8s | §8.1 GraalVM native; §8.3–8.4 GitLab CI, ArgoCD | 5 | L9, L10 |
| 19–22 | Capstone polish | **Track Q** §12 (M7–M12) | 20–24 | — |
| 19–22 (song song) | Behavioral | §7 (Clean Architecture, patterns, Scrum), §9 y tế | 4 | — |
| 23–24 | Mock | mock bám JD: 1 mock Quarkus/Vert.x, 1 mock distributed patterns, 1 mock behavioral song ngữ | 6 | — |

**Lộ trình nhanh 4 tuần cho JD này** (đã qua Phase 2 Spring + JPA): tuần A: §1 + L1–L2 + §3/L6; tuần B: §2 + L3–L5 (nặng nhất); tuần C: §4–§6 + L7, L8, L12; tuần D: §8, §9, Track Q rút gọn (M7 + M9 + M11) và mock.

## 11. Bài thực hành nhỏ (labs)

Mỗi lab ≤ 4 giờ, có **kết quả kiểm được**. Dùng Docker; Quarkus Dev Services dựng DB/Kafka/Keycloak tự động.

| Lab | Việc làm | Tiêu chí xong |
| --- | --- | --- |
| **L1** Quarkus 101 (3h) | `quarkus create app` với `rest-jackson, hibernate-orm-panache, jdbc-postgresql, smallrye-health`; CRUD `Patient` bằng Panache; test `@QuarkusTest`  • RestAssured | `./mvnw verify` xanh, không cấu hình DB tay (Dev Services); `/q/health/ready` trả UP |
| **L2** Port một endpoint Spring sang Quarkus (3h) | lấy một controller trong `bookstore-api`, viết lại bằng Quarkus REST + Panache | bảng quy đổi tự viết lại bằng lời của mình; so sánh thời gian start và RSS JVM mode |
| **L3** Làm block event loop và sửa (2h) | endpoint trả `Uni` nhưng gọi `Thread.sleep(3000)`; gọi 50 request song song; đọc cảnh báo "blocked thread" (ngưỡng 2s); sửa bằng `@Blocking`, rồi bằng `runSubscriptionOn`, rồi `@RunOnVirtualThread` | dán 3 kết quả đo p95 (trước/sau) và đoạn log cảnh báo vào README |
| **L4** Vert.x thuần (3h) | 2 verticle (HTTP + processor) nói chuyện qua event bus `request/reply`; deploy 4 instance; thêm một worker verticle cho việc blocking | giải thích bằng sơ đồ event loop nào xử lý gì; test bằng `vertx-junit5` |
| **L5** Mutiny pipeline (2h) | gọi 3 API giả song song (`Uni.combine`), timeout 1s, retry backoff, fallback; unit test bằng `UniAssertSubscriber` | test phủ nhánh timeout, retry, fallback |
| **L6** MongoDB appointment (4h) | schema `appointments` embed/reference có lý do; unique index chống trùng slot; compound index theo ESR; `explain` trước/sau; 1 aggregation top-doctor; Panache Mongo | ghi `totalDocsExamined/nReturned` trước và sau index; test concurrency 50 request cùng một slot ⇒ đúng 1 thành công |
| **L7** OIDC với Keycloak (3h) | Dev Services for Keycloak; API `@RolesAllowed`; lấy token bằng Auth Code + PKCE (Postman/curl); thử token hết hạn, sai `aud`, sai chữ ký | bảng 5 trường hợp ⇒ HTTP code mong đợi và thực tế |
| **L8** Outbox + consumer idempotent (4h) | Quarkus + Postgres: ghi order + bảng outbox cùng transaction, relay poller gửi Kafka; consumer Reactive Messaging, bảng `processed_event` (unique), DLQ | tắt consumer, gửi 100 event, bật lại ⇒ không mất, không xử lý trùng (đếm bằng SQL) |
| **L9** Native image (2h) | build native cho L1 bằng container build; so JVM vs native: thời gian start, RSS, p95 dưới tải k6 ngắn | bảng 3 số đo thật + 1 đoạn nêu khi nào không nên dùng native |
| **L10** GitLab CI + Argo CD (4h) | GitLab (self-host Docker hoặc [gitlab.com](http://gitlab.com) free) pipeline test → build image → đổi tag trong repo manifest; Argo CD trên kind sync ⇒ rollback bằng revert | thay đổi code ⇒ tự lên cluster; chứng minh rollback; ghi lại `selfHeal` hoạt động khi sửa tay Deployment |
| **L11** Trace + log tập trung (2–3h) | OTel Collector + Jaeger/Tempo; log JSON ⇒ Loki hoặc ELK; tra một request xuyên 3 service bằng `traceId` | ảnh chụp một trace 3 span + log cùng traceId |
| **L12** Chaos cho fault tolerance (2h) | toxiproxy làm chậm/ngắt dependency; `@Timeout/@Retry/@CircuitBreaker/@Fallback`; quan sát trạng thái breaker qua metric | chart: breaker CLOSED→OPEN→HALF_OPEN; số request fail nhanh |

## 12. Mở rộng capstone order-platform — **Track Q** (Quarkus + Vert.x + MongoDB)

Bổ sung vào Project 3 trong [PROJECTS.md](https://app.notion.com/p/Java-3-project-th-c-h-nh-junior-3-n-m-431e7ad287f18180bfeecf0e6f183757?pvs=21) (đánh dấu **bổ sung theo JD JobsGo**). Mục tiêu: có **một repo public chứng minh đúng stack của JD** với số đo thật.

```mermaid
flowchart LR
  U[Client] -->|JWT từ Keycloak| O[order-service Spring Boot - đã có]
  O -->|outbox → Kafka| K[(Kafka)]
  K --> P["payment-service (viết lại bằng Quarkus + Mutiny) M7"]
  K --> A["audit-service (Vert.x 5 + Mongo) M8"]
  P --> PG[(Postgres)]
  A --> M[(MongoDB)]
  O & P & A --> R[(Redis)]
  KC[Keycloak M9] -.-> O & P & A
  subgraph Ops
    GL[GitLab CI M11] --> AR[Argo CD → kind]
    OT[OTel Collector + Grafana + Loki M12]
  end
```

| Milestone | Nội dung | Phần JD chứng minh |
| --- | --- | --- |
| **M7** | Viết lại `payment-service` bằng **Quarkus** (Quarkus REST + Panache + Reactive Messaging Kafka), giữ nguyên contract event; `@QuarkusTest`  • Dev Services; fault tolerance cho gọi cổng thanh toán giả (`@Timeout/@Retry/@CircuitBreaker`) | Quarkus, CDI, MicroProfile, FT |
| **M8** | **audit-service** viết bằng **Vert.x 5** (verticle nhận event Kafka bằng `vertx-kafka-client`  • ghi **MongoDB**; HTTP API tra cứu audit; **event bus** giữa verticle HTTP và verticle ghi; không block event loop — chứng minh bằng test) | Vert.x, Kafka client, Mongo |
| **M9** | **Keycloak** (OIDC): các service là resource server (`quarkus-oidc` / Spring resource server), service-to-service dùng Client Credentials; role `customer/admin/auditor`; log **không** chứa PII/token; mã hoá một trường nhạy cảm bằng envelope encryption | JWT/OIDC, mã hoá, privacy |
| **M10** | Redis: cache + rate limit + khoá phân tán có fencing cho thao tác "đóng đơn"; **native image** cho payment-service, bảng JVM vs native | Redis, GraalVM |
| **M11** | **GitLab CI** pipeline (test + image) và repo manifest + **Argo CD** (automated sync, selfHeal) trên kind; rollback bằng revert | GitLab CI, ArgoCD, Docker/K8s |
| **M12** | OTel Collector ⇒ Tempo/Jaeger; metrics ⇒ Prometheus/Grafana; log ⇒ Loki hoặc ELK; saga timeout + compensation có test; kịch bản chaos (toxiproxy) | tracing, logging, saga, observability |

**Acceptance criteria**

- Tắt `payment-service` 1 phút: không mất order, không trừ tiền hai lần (như Project 3) **và** audit vẫn đủ event (đếm trong Mongo).
- Một request xuyên 3 service tra được trong một trace; log cùng `traceId`.
- Test chứng minh **không có lời gọi blocking** trên event loop của `audit-service` (BlockHound hoặc cảnh báo blocked-thread bằng 0 dưới tải).
- Bảng đo JVM vs native (start, RSS, p95) và bảng trước/sau khi thêm index Mongo (`docsExamined/nReturned`).
- `git push` ⇒ pipeline GitLab xanh ⇒ Argo CD tự sync; rollback ≤ 5 phút theo README.

**Ghi CV (chỉ ghi số đã đo):** "Rebuilt payment service on Quarkus (Mutiny, Kafka via Reactive Messaging) and added a Vert.x 5 audit service backed by MongoDB; secured with Keycloak OIDC; deployed via GitLab CI + Argo CD; reduced audit query time from X ms to Y ms with ESR-ordered compound indexes."

**Câu hỏi nên hỏi lại công ty (để hiểu vị trí; không phải suy đoán về công ty):**

- Hệ thống hiện chạy Quarkus 3.x hay đã lên 4.x? Đã dùng Vert.x trực tiếp ở đâu (gateway, service nào)?
- Backend giao tiếp với HIS/CIS bên ngoài bằng chuẩn gì (HL7 v2, FHIR, API riêng)?
- Dữ liệu nào ở MongoDB, dữ liệu nào ở PostgreSQL? Chính sách mã hoá và lưu trữ dữ liệu bệnh nhân?
- Quy trình on-call/incident, và mức độ sở hữu module end-to-end thực tế?
- Về bằng cấp: tin ghi "Cao đẳng trở lên" — hồ sơ không bằng có được xét theo kinh nghiệm/portfolio không?

---

## 13. Câu hỏi phỏng vấn bổ sung (bổ sung theo JD JobsGo) — Q82–Q142

61 câu, đánh số tiếp từ Q81 của [INTERVIEW.md](https://app.notion.com/p/Java-c-u-h-i-ph-ng-v-n-m-c-3-n-m-431e7ad287f181059a42d90e5cf82d29?pvs=21) (cùng nội dung được thêm vào file đó). Tự trả lời trước khi mở đáp án; nói thêm **một ví dụ từ lab/capstone của bạn**. Câu nào dựa vào số liệu hoặc quy định (phiên bản Quarkus, luật) thì kiểm lại nguồn trước ngày phỏng vấn.

Mục lục: Quarkus Q82–91 · Vert.x/Mutiny Q92–101 · MongoDB Q102–109 · Bảo mật Q110–115 · Messaging/Redis Q116–121 · Distributed Q122–129 · Kiến trúc/pattern/Agile Q130–134 · DevOps Q135–139 · Y tế Q140–142

### Quarkus (bổ sung theo JD JobsGo)

**Q82. Quarkus khác Spring Boot ở điểm cốt lõi nào? Vì sao khởi động nhanh?**

- Đáp án mẫu
    
    Quarkus làm phần lớn việc **lúc build** (build-time augmentation): phân tích annotation, dựng DI graph (ArC), resolve config, sinh proxy ⇒ lúc chạy gần như không còn reflection/classpath scanning ⇒ start nhanh, RSS thấp, hợp GraalVM native. Spring Boot làm nhiều việc lúc **startup** (scan, reflection, tạo proxy). Đánh đổi của Quarkus: CDI Lite (không phải CDI đầy đủ), bean không dùng bị loại lúc build, thư viện dùng reflection nặng cần extension hoặc khai báo thêm khi build native. Quarkus 4 (25/11/2026) yêu cầu Java 21+, dùng Vert.x 5.
    

**Q83. Các scope CDI chính? Khác gì giữ `@ApplicationScoped` và `@Singleton`? Scope mặc định?**

- Đáp án mẫu
    
    `@ApplicationScoped`: 1 instance/app, được bọc **client proxy** (khởi tạo lazy, hỗ trợ interceptor/decorator, class không được final). `@Singleton`: 1 instance, **không proxy**, tạo khi inject lần đầu. `@RequestScoped`: 1 instance/request. `@Dependent` (**mặc định**): vòng đời theo bean nhận inject. Bean `@ApplicationScoped` dùng chung cho mọi request nên không được giữ state mutable thiếu đồng bộ. Inject `@RequestScoped` ngoài request ⇒ `ContextNotActiveException`.
    

**Q84. Quarkus REST quyết định chạy method trên I/O thread hay worker thread như thế nào?**

- Đáp án mẫu
    
    Request luôn đến trên I/O (event-loop) thread. Mặc định: method trả `Uni`/`Multi`/`CompletionStage` ⇒ chạy tiếp **trên I/O thread** (non-blocking, không được block); trả giá trị thường ⇒ chuyển sang **worker thread** (được block). Ghi đè bằng `@Blocking` / `@NonBlocking` ở cấp method, class hoặc `Application`. `@RunOnVirtualThread` chạy trên virtual thread (Java 21+). Sai lầm kinh điển: method trả `Uni` nhưng gọi JDBC bên trong ⇒ block event loop.
    

**Q85. Panache: active record và repository khác nhau thế nào? Panache có thay thế Hibernate không?**

- Đáp án mẫu
    
    Panache là lớp tiện ích **trên** Hibernate ORM, không thay thế. **Active record**: entity `extends PanacheEntity` có sẵn `persist()`, `find()`, `list()` (static method), field public. **Repository**: class `implements PanacheRepository<T>`, tách persistence khỏi entity, dễ mock/test, hợp Clean Architecture hơn. Mọi hành vi JPA (lazy, N+1, dirty checking, `@Version`) vẫn áp dụng. Bản reactive (`hibernate-reactive-panache`) trả `Uni`. Quarkus 4 thêm Quarkus Data (experimental) kết hợp Panache với Jakarta Data repositories.
    

**Q86. MicroProfile là gì? Kể các spec bạn dùng với Quarkus.**

- Đáp án mẫu
    
    MicroProfile là tập spec Jakarta EE gọn cho microservice. Trong Quarkus: **Config** (nhiều nguồn cấu hình, `@ConfigProperty`), **Health** (liveness/readiness/startup ở `/q/health/*`), **Fault Tolerance** (`@Retry/@Timeout/@CircuitBreaker/@Fallback/@Bulkhead` qua SmallRye), **JWT RBAC**, **OpenAPI**, **REST Client**, **Reactive Messaging**. Metrics: Quarkus dùng Micrometer thay MicroProfile Metrics. Điểm mạnh: API chuẩn, nhẹ; điểm cần biết: đa số là implementation của SmallRye.
    

**Q87. Chuyển một dịch vụ Spring Boot sang Quarkus — bạn đổi những gì và coi chừng gì?**

- Đáp án mẫu
    
    Đổi: controller `@RestController` → JAX-RS `@Path/@GET`; `@Service/@Component` → `@ApplicationScoped`; `@Autowired` → `@Inject`; `@Value/@ConfigurationProperties` → `@ConfigProperty/@ConfigMapping`; Spring Data JPA → Panache; Actuator → SmallRye Health + Micrometer; Resilience4j → MicroProfile FT; `@SpringBootTest` → `@QuarkusTest`. Coi chừng: CDI không có proxy giống Spring (nhưng có self-interception), bean bị loại lúc build, property fixed-at-build-time, thư viện cần reflection khi build native, và thread model (event loop). Làm dần, giữ test hành vi để chứng minh tương đương.
    

**Q88. Dev Services và `@QuarkusTest` hoạt động ra sao? Khác Testcontainers thế nào?**

- Đáp án mẫu
    
    Dev Services tự khởi chạy container (Postgres, Mongo, Kafka, Keycloak, Redis…) khi dev/test nếu bạn chưa cấu hình kết nối, và tự nối config — chính nó dùng Testcontainers bên dưới nhưng không cần code. `@QuarkusTest` khởi động app thật **một lần** cho cả bộ test (nhanh), `@InjectMock` thay bean bằng mock, `@QuarkusIntegrationTest` test artifact đã đóng gói (kể cả native, chạy như black-box). Testcontainers thuần dùng khi cần điều khiển container chi tiết.
    

**Q89. Khi nào ArC loại bỏ một bean? Bạn xử lý lỗi `Unsatisfied dependency` / bean bị xoá thế nào?**

- Đáp án mẫu
    
    Container loại bean **không được inject/lookup tĩnh** lúc build để tiết kiệm. Bean chỉ dùng qua `CDI.current().select(...)`, `Instance<T>` động hoặc reflection sẽ bị loại nhầm ⇒ đánh dấu `@Unremovable` (hoặc cấu hình `quarkus.arc.unremovable-types`). `Unsatisfied/Ambiguous dependency` xảy ra lúc **build** (fail-fast), xử lý bằng qualifier, `@DefaultBean`, hoặc thêm dependency/extension còn thiếu.
    

**Q90. Quarkus 3 → 4: những thay đổi lớn nào bạn cần biết?**

- Đáp án mẫu
    
    Quarkus 4.0 (25/11/2026): Java 21 tối thiểu (Java 17 bỏ; khuyến nghị 25); **Vert.x 5 + Netty 4.2** (Vert.x API bỏ callback, chỉ còn `Future`); **CDI 5.0** (`@Eager`, `@Reserve`, `@AutoClose`); Jakarta REST 4; **Hibernate ORM 8**; **Jackson 3** (package `tools.jackson` cho core/databind) — dễ gây lỗi nhất; **Quarkus Data** (experimental); HTTP/3 opt-in; Observation API (`@Observed`); OTel metrics/logs stable và bật mặc định. Phải đọc migration guide trước khi nâng; code dùng Vert.x client trực tiếp có thể hỏng.
    

**Q91. Làm sao giữ config theo môi trường và bí mật trong Quarkus?**

- Đáp án mẫu
    
    MicroProfile/SmallRye Config: `application.properties` với profile `%dev. %test. %prod.`; ghi đè bằng biến môi trường (`QUARKUS_DATASOURCE_JDBC_URL` ↔ `quarkus.datasource.jdbc.url`) và system property (ưu tiên cao hơn file). Một số property **fixed at build time** (đổi lúc chạy không có tác dụng). Bí mật không commit: dùng K8s Secret / Vault (`quarkus-vault`, config source), `@ConfigMapping` với kiểu an toàn và validation; không log giá trị nhạy cảm.
    

### Vert.x và Mutiny (reactive) (bổ sung theo JD JobsGo)

**Q92. Giải thích event loop của Vert.x. Vì sao “không được block event loop”?**

- Đáp án mẫu
    
    Vert.x dùng ít **event loop thread**; mỗi connection/verticle gắn với một event loop, thread này lặp lấy event và chạy handler tuần tự. Nhờ vậy xử lý hàng nghìn connection với ít thread, và state của một verticle không cần lock. Nếu một handler **block** (JDBC, `sleep`, CPU nặng), event loop đó đứng ⇒ mọi connection/handler gắn với nó bị trễ. Vert.x có blocked thread checker cảnh báo khi handler chạy quá 2 giây (Quarkus: `quarkus.vertx.max-event-loop-execute-time=2S`). Số event loop: Vert.x thuần mặc định 2×core, Quarkus mặc định = số CPU.
    

**Q93. Verticle là gì? Standard khác worker verticle ra sao? Deploy nhiều instance để làm gì?**

- Đáp án mẫu
    
    Verticle là đơn vị triển khai/đóng gói code của Vert.x (có `start/stop`, ở Vert.x 5 `VerticleBase` trả `Future<?>`). **Standard verticle** chạy trên event loop (phải non-blocking). **Worker verticle** chạy trên worker pool, được block nhưng mỗi instance vẫn xử lý tuần tự. Deploy N instance (`DeploymentOptions.setInstances(n)`) để rải ra nhiều event loop, tận dụng nhiều core mà mỗi instance vẫn đơn luồng ⇒ không cần synchronized cho state nội bộ.
    

**Q94. Event bus: `send`, `publish`, `request` khác nhau thế nào? Nó có bảo đảm giao message không?**

- Đáp án mẫu
    
    `send`: point-to-point (một consumer nhận, round-robin). `publish`: broadcast cho mọi consumer đăng ký địa chỉ. `request`: send + chờ reply, trả `Future<Message<T>>` (có timeout). Mặc định **best-effort, không persist**: process chết là mất message in-flight, không có ack bền ⇒ không thay Kafka/RabbitMQ; dùng cho giao tiếp nội bộ giữa verticle (hoặc cluster). Object tuỳ chỉnh cần **codec**; JSON (`JsonObject`) là lựa chọn đơn giản.
    

**Q95. Future và Promise trong Vert.x: vai trò, và `map`/`compose`/`recover`/`Future.all` khác nhau?**

- Đáp án mẫu
    
    `Promise<T>` là phía **ghi** (complete/fail), `Future<T>` là phía **đọc**. `map(f)` biến đổi kết quả đồng bộ; `compose(f)` nối bước async tiếp theo (f trả Future — như flatMap); `recover(f)` biến lỗi thành giá trị/Future khác; `Future.all(a,b)` chờ tất cả, **fail ngay khi một cái fail**; `Future.any` lấy cái thành công đầu; `Future.join` chờ tất cả hoàn thành kể cả lỗi. Vert.x 5 bỏ callback, `Future` là abstraction duy nhất. Handler chạy trên context của Future.
    

**Q96. Uni và Multi của Mutiny khác Future/CompletableFuture/Reactor thế nào? Vì sao nói Mutiny “lazy”?**

- Đáp án mẫu
    
    `Uni<T>` = 0..1 item hoặc lỗi; `Multi<T>` = stream 0..N có **backpressure** (Reactive Streams). **Lazy:** không ai subscribe thì không có gì chạy (khác `CompletableFuture` đã chạy ngay khi tạo). API theo event (`onItem()`, `onFailure()`, `onCompletion()`) dễ đọc hơn Reactor/RxJava; không có `null` item trong Multi, và `Uni` cho phép item null (`ifNull()`). Trả `Uni` từ REST method = framework subscribe giúp bạn; tạo `Uni` rồi không trả/không subscribe thì không chạy.
    

**Q97. `emitOn` và `runSubscriptionOn` trong Mutiny khác nhau thế nào? Khi nào dùng?**

- Đáp án mẫu
    
    `runSubscriptionOn(executor)` chuyển **nơi subscribe** (nơi nguồn bắt đầu phát) — dùng để đẩy một nguồn blocking (`Uni.createFrom().item(() -> jdbcCall())`) sang worker pool (`Infrastructure.getDefaultWorkerPool()`). `emitOn(executor)` chuyển **thread phát item/completion xuống phía downstream** — dùng khi bước xử lý sau đó nặng hoặc blocking. Quên chuyển thread khi gọi blocking ⇒ block event loop. Và không dùng `await().indefinitely()` trên I/O thread (Mutiny ném `IllegalStateException: The current thread cannot be blocked`).
    

**Q98. Bạn phát hiện và sửa code block event loop trong production như thế nào?**

- Đáp án mẫu
    
    Triệu chứng: latency tăng cho mọi endpoint, CPU thấp, log `Thread vertx-eventloop-thread-N has been blocked for … ms` kèm stack. Tìm: đọc stack của cảnh báo, thread dump (`jcmd <pid> Thread.print`) xem event-loop thread đứng ở đâu, JFR/async-profiler lọc thread `vert.x-eventloop*`, BlockHound trong test. Sửa theo thứ tự: dùng client non-blocking thật; chuyển việc blocking ra worker (`@Blocking`, `executeBlocking`, worker verticle, `runSubscriptionOn`); hoặc `@RunOnVirtualThread` nếu là code blocking/JDBC; việc CPU nặng ⇒ pool riêng. Phòng ngừa: review ‘method này chạy trên thread nào’, hạ ngưỡng cảnh báo trong test.
    

**Q99. So sánh reactive (Vert.x/Mutiny) với virtual threads. Bạn chọn gì cho service của JD này?**

- Đáp án mẫu
    
    Reactive: ít thread, backpressure end-to-end, hợp streaming/gateway/nhiều I/O song song; cái giá là code async khó đọc/debug và phải dùng client non-blocking. Virtual threads: code imperative bình thường, dùng được JDBC/thư viện blocking, nhưng không có backpressure sẵn và tài nguyên hạ nguồn (pool DB) vẫn là giới hạn. Với JD ghi ‘non-blocking, reactive’ và có Vert.x: dùng reactive cho đường nóng, nhiều I/O (gateway, event consumer), và virtual threads (hoặc worker) cho phần CRUD blocking. Quarkus cho trộn cả hai trong một app. Câu trả lời tốt nêu tiêu chí quyết định thay vì chọn phe.
    

**Q100. Dùng Vert.x SQL client (hoặc Hibernate Reactive) so với JDBC + Hibernate ORM: khác gì? Có trộn được không?**

- Đáp án mẫu
    
    Reactive SQL client chạy trên event loop, **không block**, hỗ trợ pipelining, ít connection hơn; mô hình transaction khác (`pool.withTransaction`, `@WithTransaction` trong Hibernate Reactive). JDBC + ORM là blocking: dùng trên worker/virtual thread. Hạn chế reactive: hệ sinh thái nhỏ hơn, ORM reactive ít tính năng hơn, debug khó. Không nên trộn blocking ORM và reactive trong **cùng persistence unit/cùng luồng xử lý**; có thể tách theo service/endpoint. Chọn theo tải thực tế đo được, không theo xu hướng.
    

**Q101. Backpressure là gì? Vert.x/Mutiny xử lý thế nào khi consumer chậm hơn producer?**

- Đáp án mẫu
    
    Backpressure là cơ chế để consumer báo producer ‘chậm lại’, tránh tràn bộ nhớ/queue vô hạn. Mutiny `Multi` tuân Reactive Streams: subscriber `request(n)`; nếu producer vượt, dùng chiến lược `onOverflow().buffer(n)|drop()|fail()`, hoặc `.capDemandsTo(n)`. Vert.x: `ReadStream.pause()/resume()` và `WriteStream.writeQueueFull()`/`drainHandler` (đừng ghi liên tục khi queue đầy). Kafka consumer: `pause()/resume()` partition, hoặc giới hạn `max.poll.records` và xử lý song song có giới hạn. Không có backpressure ⇒ OOM hoặc latency tăng dần.
    

### MongoDB (bổ sung theo JD JobsGo)

**Q102. Embed hay reference trong MongoDB? Cho ví dụ quyết định.**

- Đáp án mẫu
    
    Embed khi dữ liệu được đọc cùng nhau, quan hệ 1–ít, con không sống độc lập, và muốn cập nhật nguyên tử trong một document (thao tác trên 1 document luôn atomic). Reference khi quan hệ 1–rất nhiều hoặc nhiều–nhiều, con truy cập độc lập, mảng sẽ tăng vô hạn (document tối đa 16 MB; unbounded array là anti-pattern), hoặc dữ liệu con đổi thường. Ví dụ: lịch hẹn nhúng bản sao nhỏ `patient{id,name}` và `doctor{id,name}` (denormalize để hiển thị danh sách nhanh) nhưng hồ sơ bệnh án dài tham chiếu bằng `patientId`. Denormalize thì phải tự cập nhật khi nguồn đổi hoặc chấp nhận stale.
    

**Q103. Quy tắc ESR cho compound index là gì? Cho ví dụ.**

- Đáp án mẫu
    
    **E**quality, **S**ort, **R**ange: đặt field lọc bằng (equality) trước, rồi field sắp xếp, rồi field lọc theo khoảng. Ví dụ query `{doctorId: X, slotStart: {$gte:a,$lt:b}}` sort `slotStart` ⇒ index `{doctorId:1, slotStart:1}` (field sort cũng là range, gộp được). Nếu thêm `status` equality: `{doctorId:1, status:1, slotStart:1}`. Index đúng thứ tự tránh stage SORT in-memory. Kiểm bằng `explain('executionStats')`: IXSCAN, không có SORT, `totalDocsExamined ≈ nReturned`.
    

**Q104. Bạn đọc `explain()` của MongoDB để tìm query chậm như thế nào?**

- Đáp án mẫu
    
    Chạy `explain('executionStats')`. Xem **winningPlan**: `COLLSCAN` (quét toàn collection) thường là vấn đề; `IXSCAN` là dùng index; stage `SORT` trong bộ nhớ nghĩa là index chưa phục vụ sort. So `nReturned` với `totalKeysExamined` và `totalDocsExamined`: docsExamined ≫ nReturned ⇒ index kém chọn lọc hoặc sai thứ tự. `executionTimeMillis` cho thời gian. Trên production dùng profiler/slow query log và Performance Advisor để tìm query đáng tối ưu trước; sau khi thêm index đo lại, và kiểm tra chi phí ghi/RAM.
    

**Q105. Viết aggregation pipeline: số lịch hẹn theo bác sĩ trong tuần, top 10. Tối ưu thế nào?**

- Đáp án mẫu
    
    `[{$match:{status:'BOOKED', slotStart:{$gte:s,$lt:e}}}, {$group:{_id:'$doctorId', total:{$sum:1}}}, {$sort:{total:-1}}, {$limit:10}, {$lookup:{from:'doctors', localField:'_id', foreignField:'_id', as:'doctor'}}, {$unwind:'$doctor'}]`. Tối ưu: `$match` đầu pipeline để dùng index (`{status:1, slotStart:1}`); `$project` bỏ field thừa trước `$group`; `$sort+$limit` kề nhau tối ưu thành top-k; đặt `$lookup` **sau** khi đã giảm còn 10 bản ghi và có index ở `foreignField`; stage giới hạn 100 MB RAM ⇒ `allowDiskUse` nếu cần.
    

**Q106. MongoDB có giao dịch (transaction) không? Khi nào dùng, khi nào tránh?**

- Đáp án mẫu
    
    Có: thao tác trên **một document luôn atomic**; **multi-document ACID transaction** hỗ trợ trên replica set và sharded cluster (cần session, `withTransaction` + retry khi `TransientTransactionError`). Dùng khi thật sự cần nhất quán nhiều document (vd. outbox: ghi nghiệp vụ + event). Tránh lạm dụng: tốn hơn, giữ lock, có giới hạn thời gian (mặc định 60s), và thường thiết kế embed để chỉ cần atomic 1 document. Kết hợp **write concern `majority`** và **read concern** phù hợp để tránh đọc/ghi mất khi failover.
    

**Q107. Chọn MongoDB hay PostgreSQL cho một tính năng? Nêu tiêu chí.**

- Đáp án mẫu
    
    MongoDB hợp: dữ liệu dạng document lồng nhau đọc nguyên khối, schema thay đổi nhanh, truy vấn theo khoá/khoảng đơn giản, log/event, mở rộng ngang bằng sharding. PostgreSQL hợp: quan hệ phức tạp, join nhiều bảng, ràng buộc toàn vẹn (FK, unique phức tạp), giao dịch đa bảng, báo cáo SQL, JSONB cho phần linh hoạt. Không có đáp án tuyệt đối: Postgres JSONB làm được nhiều thứ ‘document’; Mongo có transaction. Quyết định theo access pattern, nhu cầu nhất quán, kỹ năng đội, vận hành. Hệ thống dùng cả hai ở service khác nhau là bình thường (đúng như JD).
    

**Q108. Sharding: shard key chọn thế nào? Điều gì xảy ra nếu chọn sai?**

- Đáp án mẫu
    
    Chọn key có **cardinality cao**, **phân phối đều** theo cả ghi lẫn đọc, và phù hợp query phổ biến (để query nhắm 1 shard thay vì scatter-gather). Tránh key **đơn điệu tăng** (`_id` ObjectId, timestamp) ⇒ mọi ghi dồn vào một shard (**hot shard**); có thể dùng **hashed shard key** hoặc compound. Chọn sai gây hot shard, jumbo chunk, query scatter-gather chậm. Có thể đổi key (resharding) ở bản mới nhưng tốn kém ⇒ thiết kế kỹ trước; chỉ shard khi một replica set không còn đáp ứng.
    

**Q109. Phân trang lớn trong MongoDB: `skip/limit` có vấn đề gì? Thay bằng gì?**

- Đáp án mẫu
    
    `skip(n)` phải **duyệt qua n document** rồi bỏ ⇒ chậm tuyến tính khi n lớn. Thay bằng **range-based/keyset pagination**: sắp xếp theo field có index duy nhất (hoặc cặp `(createdAt,_id)`), trang sau là `find({_id:{$gt:lastId}}).sort({_id:1}).limit(20)`. Ưu: hiệu năng ổn định, không lệch khi dữ liệu thêm/xoá giữa các trang. Nhược: không nhảy tới trang bất kỳ. Với tổng số trang chính xác dùng `countDocuments` có điều kiện (đắt) hoặc ước lượng.
    

### Bảo mật: JWT, OAuth2/OIDC, mã hoá, quyền riêng tư (bổ sung theo JD JobsGo)

**Q110. Giải thích cấu trúc JWT và những gì resource server phải kiểm tra. JWT có mã hoá không?**

- Đáp án mẫu
    
    JWT = `header.payload.signature` (base64url). **Ký chứ không mã hoá**: payload ai cũng đọc được ⇒ không đặt dữ liệu nhạy cảm (muốn mã hoá dùng JWE). Resource server kiểm: **chữ ký** (khoá công khai lấy qua JWKS theo `kid`; chỉ chấp nhận thuật toán mong đợi, chặn `alg:none`), **`iss`**, **`aud`**, **`exp`/`nbf`**, và quyền (`scope`/roles). Thu hồi token khó ⇒ access token ngắn hạn + refresh token (rotation), hoặc token introspection. Ưu tiên RS256/ES256 cho nhiều service (không chia sẻ secret).
    

**Q111. OAuth2 và OIDC khác nhau thế nào? Flow nào cho web/mobile, flow nào cho service-to-service?**

- Đáp án mẫu
    
    OAuth2 là giao thức **uỷ quyền** (access token để gọi API). OIDC là lớp **xác thực** trên OAuth2: thêm **ID token** (JWT mô tả user), endpoint userinfo, discovery, scope `openid`. Web/mobile/SPA: **Authorization Code + PKCE** (kể cả public client). Service-to-service: **Client Credentials**. Không nên dùng Implicit và ROPC (password grant). ID token dành cho client; **không** gửi ID token cho API. Refresh token để lấy access token mới, nên rotation và bind client.
    

**Q112. Cấu hình một service Quarkus làm resource server với Keycloak, và phân quyền theo role.**

- Đáp án mẫu
    
    Thêm `quarkus-oidc`; `quarkus.oidc.auth-server-url=https://kc/realms/app`, `quarkus.oidc.client-id=api` (mode service/bearer mặc định). Role của Keycloak nằm trong claim `realm_access.roles` ⇒ cấu hình `quarkus.oidc.roles.role-claim-path`. Controller: `@RolesAllowed('doctor')`, `@Authenticated`; lấy danh tính qua `SecurityIdentity`. Dev/test: Dev Services for Keycloak dựng realm sẵn. Luôn kiểm quyền theo **object** (chỉ bác sĩ của bệnh nhân đó) chứ không chỉ theo role — chống BOLA/IDOR. Thay thế nhẹ khi không cần auth server: `quarkus-smallrye-jwt` với `mp.jwt.verify.publickey.location`.
    

**Q113. Lưu mật khẩu và dữ liệu nhạy cảm thế nào? Hash vs encrypt vs sign?**

- Đáp án mẫu
    
    Mật khẩu: **băm có salt bằng thuật toán chậm** (Argon2id, bcrypt, scrypt), không MD5/SHA thường, không mã hoá hai chiều. Hash: một chiều, kiểm toàn vẹn. Encrypt: hai chiều, giữ bí mật (AES-GCM; **envelope encryption**: data key mã hoá dữ liệu, master key trong KMS/Vault bọc data key, xoay khoá được). Sign: chứng minh nguồn gốc/toàn vẹn (RSA/ECDSA, HMAC). Dữ liệu nhạy cảm: mã hoá at rest + in transit (TLS), field-level cho định danh, không log PII, hạn chế quyền, audit truy cập.
    

**Q114. Bạn đảm bảo quyền riêng tư dữ liệu bệnh nhân trong thiết kế backend như thế nào?**

- Đáp án mẫu
    
    Nguyên tắc: thu thập tối thiểu, có mục đích và **consent**; **RBAC/ABAC** + kiểm quyền theo bản ghi; **audit trail** bất biến (ai xem gì, khi nào), cơ chế ‘break-glass’ cho cấp cứu có audit riêng; mã hoá in transit/at rest + field-level; **không log PII/token**; tách định danh khỏi dữ liệu phân tích (pseudonymization/de-identification); retention + xoá/ẩn danh khi hết hạn; backup mã hoá; quy trình báo sự cố. Bối cảnh VN: Luật Bảo vệ dữ liệu cá nhân 91/2025/QH15 có hiệu lực 1/1/2026 (có điều riêng về dữ liệu sức khỏe); phải đọc văn bản gốc trước khi cam kết nghĩa vụ cụ thể.
    

**Q115. OWASP API Security Top 10: ba rủi ro bạn quan tâm nhất cho API backend y tế và cách chặn?**

- Đáp án mẫu
    
    (1) **BOLA/IDOR** — truy cập object của người khác bằng cách đổi id: kiểm quyền theo object ở service layer, id không đoán được (UUID) chỉ là phụ. (2) **Broken authentication** — token yếu/không kiểm `aud/iss/exp`, brute force: OIDC chuẩn, rate limit, MFA ở IdP. (3) **Excessive data exposure / mass assignment** — trả/nhận nhiều field hơn cần: DTO tường minh, không trả entity, whitelist field. Thêm: rate limiting, validate input, SSRF, cấu hình sai (CORS rộng), thiếu logging/giám sát. Test bằng ZAP/Schemathesis và code review checklist.
    

### Messaging và Redis: Kafka, RabbitMQ, Redis (bổ sung theo JD JobsGo)

**Q116. Kafka đảm bảo thứ tự và giao message như thế nào? Làm sao đạt ‘effectively once’?**

- Đáp án mẫu
    
    Thứ tự chỉ trong **một partition** ⇒ dùng cùng key (vd. `appointmentId`) cho message cần thứ tự. Producer `acks=all` + `enable.idempotence=true` chống trùng do retry; consumer commit offset **sau khi xử lý** ⇒ at-least-once ⇒ có thể xử lý lặp (retry, rebalance). Đạt ‘effectively once’ bằng **consumer idempotent**: bảng `processed_event` với unique trên messageId trong cùng transaction xử lý, hoặc thao tác tự nhiên idempotent. Kafka transactions cho exactly-once trong luồng Kafka→Kafka, không bao phủ side-effect ngoài Kafka.
    

**Q117. Xử lý message lỗi trong Kafka: retry, DLQ, poison message thế nào? Quarkus cấu hình ra sao?**

- Đáp án mẫu
    
    Phân loại lỗi: tạm thời (mạng, DB tạm) ⇒ retry có backoff; vĩnh viễn (dữ liệu sai, poison) ⇒ đưa **DLQ/DLT** kèm lý do để điều tra, không chặn partition. Mẫu: retry tại chỗ vài lần ⇒ retry topic với delay ⇒ DLT. Theo dõi **consumer lag**, alert khi DLQ tăng. Quarkus (SmallRye Reactive Messaging): `mp.messaging.incoming.<ch>.failure-strategy=dead-letter-queue|fail|ignore` và `dead-letter-queue.topic=…`; ack/nack trả qua `Message`. Nếu `fail` mà không xử lý, consumer dừng — chọn có chủ đích.
    

**Q118. RabbitMQ: exchange, binding, queue hoạt động thế nào? Khác Kafka ở đâu? Khi nào chọn RabbitMQ?**

- Đáp án mẫu
    
    Producer gửi vào **exchange**; exchange định tuyến theo **binding + routing key** vào **queue**; consumer đọc queue. Loại: direct (khớp đúng key), fanout (broadcast), topic (pattern `a.*.b`), headers. Độ tin cậy: queue durable + message persistent, publisher confirms, **manual ack** + prefetch (QoS), DLX + TTL cho retry/DLQ, quorum queue. Khác Kafka: broker + queue, message **xoá sau ack**, routing linh hoạt, không replay mặc định, throughput thấp hơn; Kafka là log phân vùng lưu lâu, replay dễ, throughput rất cao. Chọn RabbitMQ cho task queue, workflow công việc, routing phức tạp; Kafka cho event streaming/CDC/replay.
    

**Q119. Dùng Redis ngoài cache: distributed lock, rate limit, pub/sub — cần cẩn thận điểm nào?**

- Đáp án mẫu
    
    **Lock:** `SET key token NX PX ttl`, giải phóng bằng Lua kiểm token (chỉ chủ khoá mở); TTL có thể hết khi process bị pause/GC ⇒ hai bên cùng giữ khoá ⇒ nếu cần đúng đắn tuyệt đối dùng **fencing token** ở tài nguyên đích; Redlock còn tranh cãi. **Rate limit:** token bucket/sliding window bằng Lua hoặc sorted set (thao tác nguyên tử). **Pub/Sub:** không bền (subscriber offline là mất) ⇒ cần bền thì dùng Redis Streams/Kafka. Chú ý: single-thread ⇒ tránh `KEYS *` và big key (dùng `SCAN`); chọn eviction policy; Cluster: multi-key cần cùng hash slot (hash tag).
    

**Q120. Redis Cluster/Sentinel/replica khác nhau thế nào? Mất dữ liệu khi failover không?**

- Đáp án mẫu
    
    **Replica** nhân bản bất đồng bộ để đọc/chịu lỗi; **Sentinel** giám sát và tự failover cho cấu hình 1 master + replicas (không chia dữ liệu); **Cluster** chia dữ liệu thành 16384 hash slot trên nhiều master, mỗi master có replica ⇒ mở rộng dung lượng/ghi. Nhân bản bất đồng bộ ⇒ failover có thể **mất những ghi chưa kịp sang replica** (`WAIT` giảm nhưng không loại bỏ). Vì vậy Redis dùng làm cache/ session/ rate limit; dữ liệu nghiệp vụ gốc phải ở DB bền. Persistence: RDB (snapshot) / AOF (log ghi) cân bằng độ bền và hiệu năng.
    

**Q121. Reactive Messaging trong Quarkus: `@Incoming/@Outgoing`, ack, và nên chọn `Message<T>` hay payload thuần?**

- Đáp án mẫu
    
    Method `@Incoming('ch')` nhận message từ channel; `@Outgoing('out')` phát đi; kết nối ra Kafka/AMQP qua cấu hình `mp.messaging.incoming|outgoing.<ch>.connector=smallrye-kafka|smallrye-amqp`. Payload thuần: framework tự ack khi method hoàn thành (thành công) và nack khi ném exception — đơn giản. `Message<T>`: bạn kiểm soát **ack/nack thủ công** và metadata (offset, key, header) — dùng khi cần ack sau khi ghi DB xong hoặc theo batch. Method blocking cần `@Blocking` để chạy trên worker, nếu không sẽ chạy trên event loop. `Emitter<T>` để gửi từ code imperative.
    

### Microservices và distributed systems (bổ sung theo JD JobsGo)

**Q122. Saga là gì? Choreography vs orchestration — chọn khi nào? Compensation cần tính chất gì?**

- Đáp án mẫu
    
    Saga là chuỗi local transaction; bước fail thì chạy **compensating action** cho các bước đã xong (hoàn tác nghiệp vụ, vd. refund), thay cho giao dịch phân tán. **Choreography**: service phản ứng event của nhau — đơn giản, ít thành phần, hợp 2–3 bước, nhưng luồng khó thấy và dễ vòng lặp. **Orchestration**: orchestrator/state machine điều khiển — rõ ràng, dễ timeout/retry/giám sát, hợp luồng dài/nhiều nhánh, đổi lại thêm thành phần. Compensation phải **idempotent**, **retry được**, chấp nhận trạng thái trung gian (không có isolation) ⇒ dùng semantic lock (`PENDING`), timeout cho bước treo, và sagaId để truy vết.
    

**Q123. Transactional outbox: polling vs CDC? Thứ tự, trùng lặp, và outbox với MongoDB?**

- Đáp án mẫu
    
    Outbox: ghi bản ghi nghiệp vụ + dòng outbox trong **cùng transaction**, relay gửi ra broker ⇒ at-least-once ⇒ consumer idempotent. **Polling**: dễ làm, thêm tải DB, độ trễ theo chu kỳ, nhiều instance cần `SKIP LOCKED`/lock; **CDC (Debezium)** đọc log giao dịch (WAL/change stream) ⇒ độ trễ thấp, không poll, thêm hạ tầng. Thứ tự giữ nếu gửi theo id và key partition = aggregateId. Với MongoDB: cần multi-document transaction (replica set) để ghi document + event cùng lúc, hoặc nhúng event trong document rồi relay qua change stream. Dọn bảng outbox định kỳ.
    

**Q124. Thiết kế retry đúng cách: những cạm bẫy nào? Retry + circuit breaker + timeout xếp thứ tự ra sao?**

- Đáp án mẫu
    
    Chỉ retry lỗi **tạm thời** và thao tác **idempotent**; dùng **exponential backoff + jitter** (tránh retry đồng loạt), giới hạn số lần và tổng thời gian (retry budget) để không khuếch đại tải khi dependency sập (retry storm). Mỗi lời gọi có **timeout**, và timeout trong < timeout của caller. Thứ tự MicroProfile FT (ngoài → trong): Fallback → Retry → CircuitBreaker → Timeout → Bulkhead → method; retry nằm ngoài breaker nên mỗi lần thử được breaker đếm. Breaker mở ⇒ fail nhanh, không retry vô ích (cấu hình `abortOn/skipOn`).
    

**Q125. Circuit breaker hoạt động thế nào? Các tham số của MicroProfile FT và cách chọn?**

- Đáp án mẫu
    
    Ba trạng thái: **CLOSED** (cho qua, đếm lỗi trong cửa sổ trượt) → khi tỷ lệ lỗi vượt ngưỡng thì **OPEN** (từ chối ngay, ném `CircuitBreakerOpenException`) → sau thời gian chờ thì **HALF-OPEN** (cho vài request thử) → đủ thành công thì CLOSED, ngược lại OPEN lại. Tham số: `requestVolumeThreshold` (cỡ cửa sổ), `failureRatio`, `delay` (thời gian OPEN), `successThreshold`. Chọn theo lưu lượng thật: cửa sổ quá nhỏ ⇒ nhảy loạn, quá lớn ⇒ phản ứng chậm. Kết hợp `@Fallback` để trả giá trị degrade và theo dõi trạng thái breaker qua metric.
    

**Q126. Idempotency: thiết kế consumer và API idempotent như thế nào? Khác gì ‘exactly-once’?**

- Đáp án mẫu
    
    Idempotent: thực hiện N lần có cùng kết quả như 1 lần. **API:** `Idempotency-Key` + bảng lưu (key, hash request, response) với unique; cùng key khác body ⇒ 422; đang xử lý ⇒ 409/chờ; key gắn với user và có TTL. **Consumer:** bảng `processed_event(messageId)` unique cùng transaction với xử lý; hoặc thao tác tự nhiên idempotent (`PUT`, ‘set status = X’, upsert, **optimistic lock** kèm version). ‘Exactly-once’ end-to-end qua mạng không miễn phí: thực tế là **at-least-once + idempotent** = effectively once.
    

**Q127. Distributed tracing hoạt động thế nào? `traceparent`, sampling, và vì sao qua Kafka lại hay mất trace?**

- Đáp án mẫu
    
    Mỗi request có `traceId`; mỗi thao tác là một **span** (spanId, parentSpanId, thời gian, attribute). Context được **propagate** qua header W3C `traceparent` (`00-<traceId>-<spanId>-<flags>`) ở HTTP và qua **header của message** ở Kafka/RabbitMQ; mọi client/server phải được instrument (Quarkus + OpenTelemetry tự làm cho REST, REST client, JDBC, Kafka, Redis…). Trace đứt khi một đoạn không propagate (thread pool tự tạo mất context, producer/consumer không đặt header, async xử lý ngoài context). **Sampling:** head (quyết định đầu, rẻ, có thể bỏ lỡ lỗi hiếm) vs tail (Collector giữ trace lỗi/chậm, tốn bộ nhớ). Log gắn `traceId` để nối với trace.
    

**Q128. Centralized logging cho microservice: thiết kế pipeline và lưu ý gì?**

- Đáp án mẫu
    
    Mỗi service ghi log **JSON có cấu trúc** ra stdout (12-factor), mỗi dòng có `timestamp, level, service, traceId, spanId`, tên sự kiện, không PII. Agent (**Fluent Bit/Filebeat**) thu từ node/pod ⇒ (Logstash tuỳ chọn) ⇒ **Elasticsearch/OpenSearch** hoặc **Loki** ⇒ **Kibana/Grafana**. Lưu ý: retention + index lifecycle (chi phí), tránh mapping explosion (field động), mask dữ liệu nhạy cảm **trước** khi rời service, sampling cho log debug, correlation giữa log–trace–metric bằng traceId, và alert từ log chỉ cho điều không đo được bằng metric. Loki rẻ hơn (chỉ index label) nhưng tìm toàn văn kém hơn ELK.
    

**Q129. Hai service cùng cần dữ liệu của nhau: bạn xử lý nhất quán và hiệu năng thế nào (database per service)?**

- Đáp án mẫu
    
    Không join giữa DB service. Lựa chọn: (1) **gọi API** khi cần dữ liệu mới nhất (thêm timeout/breaker/cache); (2) **bản sao đọc (replicated read model)** cập nhật bằng event (CQRS nhẹ) ⇒ đọc nhanh, chấp nhận trễ (eventual consistency); (3) **API composition/BFF** ghép ở gateway cho màn hình. Ghi xuyên service ⇒ saga. Nêu rõ ràng buộc: version của event/schema (tương thích ngược), ownership dữ liệu (mỗi dữ liệu có đúng một service là nguồn sự thật), và xử lý event đến trễ/trùng/lệch thứ tự (version hoặc timestamp trên bản sao).
    

### Clean Architecture, design pattern, Git, Agile/Scrum (bổ sung theo JD JobsGo)

**Q130. Clean Architecture (Hexagonal) là gì? Áp vào service Quarkus ra sao? Khi nào không nên?**

- Đáp án mẫu
    
    Domain ở giữa; **dependency rule**: phụ thuộc chỉ hướng vào trong. Domain/use case không import framework (JAX-RS, Panache, Kafka); chúng định nghĩa **port** (interface), adapter bên ngoài (REST, Panache repository, Kafka) implement. Cấu trúc: `domain`, `application` (use case + port), `adapter.in.rest`, `adapter.out.persistence/messaging`. Test domain bằng JUnit thuần, adapter bằng `@QuarkusTest`; ArchUnit chặn vi phạm hướng phụ thuộc. Không nên (hoặc nên giảm) với CRUD đơn giản/prototype: thêm lớp và mapping, lợi ích không đủ bù. Nêu được trade-off là điểm cộng.
    

**Q131. Chọn 3 design pattern bạn dùng thường xuyên, cho ví dụ trong code backend thật.**

- Đáp án mẫu
    
    **Strategy**: nhiều `PaymentProvider` (VNPay, Momo) bean cùng interface, chọn theo qualifier/enum thay vì `switch` — thêm provider mới không sửa code cũ (OCP). **Builder**: dựng request/DTO phức tạp bất biến (`HttpRequest.newBuilder()`, record + builder). **Observer/Event**: CDI `Event<T>` hoặc domain event ⇒ gửi email/ghi audit tách khỏi use case chính. Ngoài ra: **Decorator/Interceptor** cho cross-cutting (`@Transactional`, logging), **Adapter** cho tích hợp hệ ngoài, **Template Method** (`AbstractVerticle`). Nói rõ vấn đề pattern giải quyết, và lúc áp dụng thừa.
    

**Q132. Git workflow trong nhóm: trunk-based vs GitFlow; merge vs rebase; một MR tốt gồm gì?**

- Đáp án mẫu
    
    Trunk-based: nhánh ngắn, merge vào main mỗi ngày, feature flag, CI mạnh ⇒ ít xung đột, phát hành nhanh. GitFlow: develop/release/hotfix, hợp phát hành theo phiên bản nhưng nặng. **Merge** giữ lịch sử thật, **rebase** làm lịch sử thẳng (không rebase nhánh chia sẻ), **squash** gom commit thành một. MR tốt: nhỏ (< ~400 dòng), mô tả vì sao/gì/cách test, pipeline xanh, test đi kèm, ≥ 1 reviewer, liên kết ticket; commit theo Conventional Commits. Sửa nhầm trên nhánh chung dùng `git revert` thay vì `reset --hard` rồi force push.
    

**Q133. Trong Scrum bạn làm gì trong một sprint với vai trò backend dev? Ước lượng thế nào?**

- Đáp án mẫu
    
    Planning: làm rõ acceptance criteria và API contract (OpenAPI) với PO/Frontend/Mobile/QA, chia story theo **lát dọc** (vertical slice), ước lượng story point (độ phức tạp + rủi ro, planning poker), nêu phụ thuộc và rủi ro. Trong sprint: code + unit/integration test + code review, cập nhật tài liệu/OpenAPI, báo sớm khi trượt ở Daily. Review: demo increment. Retro: cải tiến cụ thể. **Definition of Done**: test xanh, review xong, tài liệu, deploy được. Velocity dùng để dự báo nội bộ, không so sánh giữa team. Với ‘sở hữu module end-to-end’ cần thêm: thiết kế DB, migration, monitoring, runbook.
    

**Q134. Bạn viết tài liệu kỹ thuật và API spec thế nào để Frontend/Mobile/QA dùng được?**

- Đáp án mẫu
    
    **API-first**: viết OpenAPI trước (hoặc sinh từ code bằng SmallRye OpenAPI ⇒ `/q/openapi`, Swagger UI), có ví dụ request/response, mã lỗi chuẩn (RFC 9457 problem+json), quy ước phân trang/lọc/idempotency, xác thực, versioning, changelog breaking change. Mock server từ spec để Frontend làm song song; **contract test** (Pact/Schemathesis) để spec không lệch code. Ngoài API: README chạy local (Dev Services), **ADR** cho quyết định kiến trúc, sơ đồ Mermaid, **runbook** xử lý sự cố. Tài liệu nằm cùng repo, review như code.
    

### DevOps: GraalVM, GitLab CI, ArgoCD, giám sát (bổ sung theo JD JobsGo)

**Q135. GraalVM native image: ưu/nhược? Khi nào dùng và khi nào không? Khai báo reflection ra sao?**

- Đáp án mẫu
    
    Ưu: start vài chục ms, RSS thấp, image nhỏ, hợp serverless/scale-to-zero/nhiều instance nhỏ. Nhược: **build chậm và tốn RAM**, **không có JIT** nên throughput đỉnh thường thấp hơn JVM đã warm (PGO giúp), **closed-world** (không dynamic class loading), reflection/proxy/resource phải khai báo (Quarkus extension lo phần lớn; còn lại `@RegisterForReflection` hoặc `reflect-config.json`), debug/profile khác. Dùng khi startup/bộ nhớ là ràng buộc chính; không bắt buộc cho service chạy lâu, tải đều trên JVM đủ tốt. Build: `./mvnw package -Dnative` (+ `-Dquarkus.native.container-build=true`); test bằng `@QuarkusIntegrationTest`.
    

**Q136. Mô tả pipeline GitLab CI cho một service Quarkus: stage, cache, secret, test cần Docker.**

- Đáp án mẫu
    
    Stages: `build/test → package → release/deploy`. Job test chạy `./mvnw verify` trong image Maven+JDK 21, **cache** thư mục `.m2` theo nhánh, **artifacts** (JUnit report). Testcontainers/Dev Services cần Docker ⇒ dùng runner có socket hoặc `services: docker:dind`. Job package build image (Dockerfile.jvm hoặc native) và push lên GitLab Container Registry với tag `$CI_COMMIT_SHORT_SHA`; **rules** chỉ chạy release trên nhánh mặc định/tag. Secret để ở **masked + protected CI variables** (không commit). Bước deploy theo GitOps: CI sửa image tag trong repo manifest rồi Argo CD kéo.
    

**Q137. GitOps và Argo CD: nguyên tắc, sync policy (prune, selfHeal), rollback?**

- Đáp án mẫu
    
    **GitOps**: Git là nguồn sự thật của trạng thái mong muốn; controller trong cluster (Argo CD) liên tục so Git với live state và **sync** (kiểu *pull*, cluster không phải mở credential cho CI). **Application** CRD chỉ repo/path/cluster/namespace; Kustomize/Helm cho khác biệt theo môi trường. **Automated sync** tự áp thay đổi; **prune** xoá resource không còn trong Git; **selfHeal** ép về trạng thái trong Git khi ai đó sửa tay (drift). **Rollback** = revert commit trong repo manifest (lịch sử + review đầy đủ) hoặc sync về revision cũ. Tách repo code và repo config; App-of-Apps/ApplicationSet cho nhiều service.
    

**Q138. Bạn giám sát một cụm microservice: Prometheus, Grafana, ELK, OpenTelemetry phân vai thế nào?**

- Đáp án mẫu
    
    **Prometheus** kéo (scrape) **metrics** (Micrometer `/q/metrics`), PromQL, Alertmanager; **Grafana** dashboard và alert (RED cho service, USE cho tài nguyên, JVM, Kafka lag); **ELK/Loki** lưu và tìm **log** tập trung; **OpenTelemetry** là chuẩn/SDK/Collector cho **trace** (và metric, log), xuất tới Tempo/Jaeger. Nối ba tín hiệu bằng `traceId`: alert p95 ⇒ mở trace chậm ⇒ đọc log cùng traceId. Alert theo SLO/burn rate, không theo CPU đơn thuần. Chú ý chi phí cardinality của label metric, retention log, và che PII.
    

**Q139. Production incident: API p95 tăng gấp 10 lúc 14:00. Bạn xử lý thế nào từng bước?**

- Đáp án mẫu
    
    (1) Xác nhận tác động và thời điểm bắt đầu (dashboard RED, error rate, bao nhiêu user/endpoint). (2) Hỏi ‘gì thay đổi lúc 14:00?’ — deploy, config, traffic, dependency (ArgoCD history, release note). (3) Thu hẹp: metric từng endpoint/instance, saturation (CPU, GC, pool DB, thread, Kafka lag); trace chậm để thấy span nào lâu; log cùng traceId. (4) **Giảm thiểu trước**: rollback/revert, scale out, tắt feature flag, mở circuit breaker, rate limit — rồi mới tìm gốc. (5) Với Vert.x: kiểm cảnh báo blocked-thread; với Mongo/Postgres: slow query/explain. (6) Giao tiếp trạng thái cho team/PO, postmortem không đổ lỗi, thêm alert/test ngăn tái diễn. Nêu rõ phần *bạn* làm khi kể STAR.
    

### Domain y tế (bổ sung theo JD JobsGo)

**Q140. HIS, CIS, EMR/EHR là gì? FHIR khác HL7 v2 thế nào?**

- Đáp án mẫu
    
    **HIS**: hệ thống quản lý bệnh viện (tiếp đón, viện phí, dược, giường). **CIS**: phần lâm sàng (hồ sơ, y lệnh, kết quả). **EMR** là bệnh án điện tử trong một cơ sở; **EHR** chia sẻ liên cơ sở. **HL7 v2** là message dạng text phân cách bằng `|` (ADT, ORM, ORU) rất phổ biến ở HIS/LIS cũ, trao đổi qua MLLP/TCP; **HL7 FHIR** (R4) là API REST + JSON/XML với resource (`Patient`, `Encounter`, `Observation`, `Appointment`), search param và `Bundle` — dễ cho dev web/mobile. Ở VN có VN Core FHIR IG (bản nháp cộng đồng v0.10.0, chưa phải tiêu chuẩn nhà nước theo chính trang) và Thông tư 13/2025/TT-BYT về bệnh án điện tử.
    

**Q141. Thiết kế API đặt lịch khám cho phòng khám: chống đặt trùng, giữ chỗ, huỷ/đổi, nhắc lịch.**

- Đáp án mẫu
    
    Mô hình `slot(doctorId, start, end, status)`. Chống trùng: **unique index** `(doctorId,start)` hoặc cập nhật có điều kiện nguyên tử (`UPDATE … WHERE status='FREE'` / `findOneAndUpdate({_id, status:'FREE'},{$set:{status:'HELD', holdUntil}})`) — chỉ một request thắng. **Giữ chỗ có hạn** (hold 10 phút, TTL/job nhả slot), confirm sau thanh toán/xác nhận; **Idempotency-Key** cho POST. Huỷ/đổi theo chính sách thời gian, lưu lịch sử trạng thái (audit). Thời gian lưu UTC + múi giờ phòng khám. Nhắc lịch: event qua queue, consumer idempotent, tránh gửi trùng. Dữ liệu bệnh nhân: kiểm quyền theo object, mã hoá, không log PII. Test concurrency: N request cùng một slot ⇒ đúng 1 thành công.
    

**Q142. Bạn sẽ chuẩn bị và hỏi gì khi chưa có kinh nghiệm domain y tế?**

- Đáp án mẫu
    
    Thừa nhận khoảng trống nhưng cho thấy đã tìm hiểu: HIS/CIS, HL7 v2/FHIR ở mức đọc được resource, luật bảo vệ dữ liệu cá nhân (91/2025/QH15, hiệu lực 1/1/2026) và quy định bệnh án điện tử (Thông tư 13/2025/TT-BYT). Nhấn mạnh năng lực chuyển giao: bảo mật dữ liệu, audit trail, idempotency, độ tin cậy — đều hợp domain này. Câu hỏi nên hỏi: hệ thống nối HIS/CIS bằng chuẩn nào, dữ liệu nào ở Mongo/Postgres, chính sách mã hoá và lưu trữ, quy trình incident, cách đội làm việc với bác sĩ/PO để hiểu nghiệp vụ. Không tuyên bố đã làm điều chưa làm.
    

---

## 14. Checklist "đủ cho JD này" (bổ sung theo JD JobsGo)

- [ ]  Giải thích bằng lời, không nhìn: build-time augmentation, scope CDI, quy tắc I/O thread vs worker của Quarkus REST
- [ ]  Vẽ được event loop + verticle + event bus; nêu 5 nguyên nhân block event loop và 3 cách sửa
- [ ]  Viết được pipeline Mutiny có timeout, retry backoff, fallback; phân biệt `emitOn`/`runSubscriptionOn`
- [ ]  Thiết kế schema Mongo cho một use case, đặt index theo ESR, đọc `explain`, viết aggregation 4–5 stage
- [ ]  Vẽ flow Authorization Code + PKCE; liệt kê những gì resource server phải kiểm trên JWT
- [ ]  Giải thích Saga (2 kiểu), Outbox (2 cách relay), idempotency (API + consumer), circuit breaker 3 trạng thái
- [ ]  Kể được một sự cố production theo STAR có dùng metrics → trace → log
- [ ]  Build native image + so sánh số đo; chạy GitLab CI + Argo CD trên kind
- [ ]  Nói được HIS/CIS/FHIR ở mức nhập môn và nguyên tắc bảo vệ dữ liệu y tế
- [ ]  Capstone Track Q có repo public với README + số đo

## 15. Nguồn chính

Tất cả đã mở và đọc ngày 13/12/2026 (HTTP kiểm tra ghi ở cuối quy trình build).

- JD: [JobsGo — Back-End Developer](https://jobsgo.vn/viec-lam/back-end-developer-30021919732.html)
- Quarkus: [Quarkus 4.0 release blog (25/11/2026)](https://quarkus.io/blog/quarkus-4-0-released/), [InfoQ 11/12/2026](https://www.infoq.com/news/2026/12/quarkus-4-0/), [Migration Guide 4.0](https://github.com/quarkusio/quarkus/wiki/Migration-Guide-4.0), [Quarkus REST](https://quarkus.io/guides/rest), [CDI reference](https://quarkus.io/guides/cdi-reference), [Vert.x reference](https://quarkus.io/guides/vertx-reference), [Quarkus reactive architecture](https://quarkus.io/guides/quarkus-reactive-architecture), [Virtual threads in REST](https://quarkus.io/guides/rest-virtual-threads/), [MongoDB with Panache](https://quarkus.io/guides/mongodb-panache), [Kafka](https://quarkus.io/guides/kafka), [Fault Tolerance](https://quarkus.io/guides/smallrye-fault-tolerance), [OIDC bearer](https://quarkus.io/guides/security-oidc-bearer-token-authentication), [OpenTelemetry](https://quarkus.io/guides/opentelemetry), [Native executable](https://quarkus.io/guides/building-native-image)
- Vert.x: [Vert.x Core manual](https://vertx.io/docs/vertx-core/java/)
- Pháp lý/y tế VN: [Luật BVDLCN có hiệu lực 1/1/2026 (Bộ Công an)](https://mps.gov.vn/bai-viet/luat-bao-ve-du-lieu-ca-nhan-chinh-thuc-co-hieu-luc-thi-hanh-tu-ngay-01-01-2026-1767186124), [Thông tư 13/2025/TT-BYT (bản dịch)](https://english.luatvietnam.vn/y-te/circular-13-2025-tt-byt-electronic-medical-records-402396-d1.html), [VN Core FHIR IG (bản nháp cộng đồng)](https://fhir.hl7.org.vn/)
- Kiến thức chung (MongoDB, Redis, RabbitMQ, Kafka, OAuth2/OIDC, GitLab, Argo CD…): link ở cuối từng mục; phần mô tả cơ chế dựa trên tài liệu chính thức tương ứng và kiến thức kỹ thuật chuẩn, **không** phải số liệu thị trường.

Không đụng bất kỳ thứ gì tên `fgss` / `fgss-strategies`.