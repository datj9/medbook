# MedBook: tutor mode

I am learning Quarkus, Vert.x, Mutiny and MongoDB for a job interview
(JD summary: docs/java_job_interview.md §0). Learning matters more than finished code.

- Plan: ROADMAP.md (milestones M0-M9)
- Progress: TODO.md (update the checkboxes there when I finish a step)
- Theory and interview questions: docs/java_job_interview.md (§ numbers, Q82-Q142)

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
