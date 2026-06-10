# Textile Management System

Production-oriented modernization of the original Java textile billing application. The system now uses a JavaFX desktop client, Spring Boot REST backend, MySQL, Flyway, JPA, JWT security, scheduling algorithms, reports, Docker, and CI.

## Structure

```text
.
|-- backend/        Spring Boot API, domain services, tests, migrations
|-- frontend/       JavaFX FXML desktop client
|-- database/       Schema entry point
|-- docker/         Backend and frontend images
|-- docs/           Architecture review and migration guide
|-- legacy/         Preserved NetBeans/Swing source
|-- .github/        CI workflow
`-- docker-compose.yml
```

## Architecture

```mermaid
flowchart LR
  Desktop["JavaFX"] --> API["Spring Boot /api"]
  API --> Services["Services + Scheduling"]
  Services --> Repositories["JPA Repositories"]
  Repositories --> MySQL[("MySQL 8.4")]
```

## Local setup

Prerequisites: JDK 21, Maven 3.9+, and MySQL 8.

```bash
cp .env.example .env
docker compose up --build mysql backend
mvn -pl frontend javafx:run
```

Swagger UI: `http://localhost:8080/swagger-ui.html`  
Health: `http://localhost:8080/actuator/health`

The bootstrap login is controlled by `ADMIN_EMAIL` and `ADMIN_PASSWORD`. Change both and `JWT_SECRET` before deployment.

## API

| Module | Endpoints |
|---|---|
| Auth | `POST /api/auth/login` |
| Orders | `GET/POST /api/orders`, `PUT/DELETE /api/orders/{id}` |
| Inventory | `GET/POST /api/inventory`, `GET /api/inventory/low-stock`, `PUT/DELETE /api/inventory/{id}` |
| Workers | `GET/POST /api/workers`, `PUT/DELETE /api/workers/{id}` |
| Production | `GET/POST /api/production`, `PATCH /api/production/{id}/status`, `POST /schedule/spt`, `POST /schedule/edd` |
| Cut plans | `POST /api/cut-plans/optimize` |
| Reports | `GET /api/reports/inventory?format=csv|xlsx|pdf` |

## Tests

```bash
mvn clean verify
```

JaCoCo enforces 80% line coverage during `verify`. CI also builds both container images and uploads application artifacts.

## Deployment

```bash
docker compose up --build -d
```

The desktop container is optional because GUI forwarding is platform-specific:

```bash
docker compose --profile desktop up --build
```

For production, run the backend behind TLS, inject secrets through the platform secret store, use a managed MySQL service, and pin/scanning container digests.

## Documentation

- [Architecture review](docs/ARCHITECTURE.md)
- [Oracle-to-MySQL migration](docs/MIGRATION.md)
- OpenAPI is generated at runtime from the controllers.

## Screenshots

Place approved screenshots in `docs/screenshots/` after launching the desktop client against populated data.
