# MedBook

A healthcare appointment platform built to learn and demonstrate Quarkus, Vert.x 5, Mutiny and MongoDB,
plus distributed patterns (saga, outbox, idempotency, fault tolerance).

Status: in progress. See [TODO.md](TODO.md) and [ROADMAP.md](ROADMAP.md).

## Services

| Service | Stack | Status |
| --- | --- | --- |
| patient-service | Quarkus, Panache, PostgreSQL | not started |
| appointment-service | Quarkus REST, Mutiny, MongoDB | not started |
| payment-service | Quarkus, Reactive Messaging (Kafka) | not started |
| audit-service | Vert.x 5, Kafka client, MongoDB | not started |

## Run

```bash
docker compose up -d
```

## Measured results

Only numbers measured in this repo go here.

| Experiment | Before | After |
| --- | --- | --- |
| Spring vs Quarkus start / RSS (M1) | | |
| Mongo ESR index docsExamined/nReturned (M2) | | |
| Blocking lab p95 (M3) | | |
| JVM vs native start / RSS / p95 (M8) | | |

## Decisions

See [docs/adr](docs/adr).
