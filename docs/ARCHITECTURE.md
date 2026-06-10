# Architecture Review

## Legacy baseline

The original repository was a NetBeans/Ant Swing application with seven Java classes, generated `.form` files, and direct Oracle JDBC access. UI event handlers owned validation, SQL construction, persistence, reporting, and navigation. Three selectable companies mapped directly to dynamic table names.

## Findings

| Priority | Area | Finding | Resolution |
|---|---|---|---|
| Critical | Security | Oracle `system/oracle` credentials committed to source | Environment-based MySQL configuration; JWT and BCrypt |
| Critical | Security | SQL concatenation allowed injection through values and table names | JPA repositories and typed queries |
| High | Reliability | A single static JDBC connection was opened at class load | HikariCP-managed datasource |
| High | Architecture | Swing controllers contained all business and persistence logic | REST controller, service, repository layers |
| High | Data | Dates and financial values were represented as strings/integers | `LocalDate` and fixed-precision `DECIMAL` |
| High | Testing | No automated tests or dependency-managed build | Maven, JUnit 5, Mockito, JaCoCo |
| Medium | Scale | Full-table reads and fixed-size arrays | Indexed relational schema and collection responses |
| Medium | Operations | No migrations, health endpoint, containers, or pipeline | Flyway, Actuator, Docker Compose, GitHub Actions |
| Medium | UX | Fixed-size Swing forms and synchronous database calls | JavaFX FXML, responsive layouts, async API calls |

## Target architecture

```mermaid
flowchart LR
    FX["JavaFX Desktop"] -->|HTTPS + JWT| API["Spring Boot REST API"]
    API --> SEC["Spring Security"]
    API --> SVC["Domain Services"]
    SVC --> ALG["SPT / EDD / FFD"]
    SVC --> JPA["Spring Data JPA"]
    JPA --> DB[("MySQL")]
    FLY["Flyway"] --> DB
```

The backend is stateless and horizontally scalable. Database constraints are the final integrity boundary. The JavaFX application is an API consumer and has no database credentials.

## Roadmap

1. Completed: build migration, domain model, CRUD APIs, JWT, algorithms, exports, Flyway, containers, and CI.
2. Next: add Testcontainers integration tests, refresh tokens, audit AOP, pagination, and tenant/company modeling.
3. Next: finish modal editors and Kanban drag persistence in the JavaFX client.
4. Before production: use managed secrets, TLS ingress, database backups, centralized logs, metrics alerts, and image vulnerability scanning.
