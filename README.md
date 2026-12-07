# ACME Learning Center Platform

[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE.md)

## Overview

A Spring Boot REST API, built with Domain-Driven Design and CQRS, for a learning center's courses, students, and enrollments. The project is organized into four bounded contexts — `shared` (the kernel), `profiles`, `iam`, and `learning` — using application-layer command/query contracts, a `Result` type for command outcomes, and a hexagonal persistence layer that keeps every aggregate free of JPA annotations.

## Features
- **`/api/v1/users`, `/api/v1/tokens`**: sign up, sign in, get back a JWT (`iam`).
- **`/api/v1/users`, `/api/v1/roles`**: user and role management (`iam`).
- **`/api/v1/profiles`**: create and look up a person's profile (`profiles`).
- **`/api/v1/courses`**: create, update, delete, and look up courses, including their learning path of tutorials (`learning`).
- **`/api/v1/students`**: create and look up students, auto-provisioned when a profile is created (`learning`).
- **`/api/v1/enrollments`, `/api/v1/students/{studentRecordId}/enrollments`**: request, confirm, reject, and cancel enrollments (`learning`).
- **Interactive API docs**: Swagger UI at `/swagger-ui/index.html`, generated from the controllers.

## Technologies
- Java 27 and Spring Boot 4
- Apache Maven (or the bundled `./mvnw` wrapper)
- Spring Web (REST controllers)
- Spring Data JPA (Hibernate) with MySQL
- Spring Security with JWT (`io.jsonwebtoken`)
- Spring Validation (Jakarta Bean Validation)
- SpringDoc OpenAPI 3 / Swagger UI
- Lombok (compile-time helpers)
- PlantUML and Structurizr DSL (architecture diagrams in `docs/`)

## Prerequisites
- Java 27 or higher
- Maven (or the bundled `./mvnw` wrapper)
- MySQL 8+ running locally
- Docker (optional, for the containerized build)

## Environment variables
The application resolves the active profile, database credentials, and JWT secret from the environment. Set the following before running locally:

| Variable | Description | Default (dev) |
|---|---|---|
| `SPRING_PROFILES_ACTIVE` | Active Spring profile | `dev` |
| `DATABASE_USER` | MySQL username | `root` |
| `DATABASE_PASSWORD` | MySQL password | `password` |
| `DATABASE_URL` | MySQL host | `localhost` |
| `DATABASE_PORT` | MySQL port | `3306` |
| `DATABASE_NAME` | Database name | `learning-center-os` |
| `PORT` | Application port | `8080` |
| `JWT_SECRET` | Secret key for JWT signing | required in `prod` only |

## Spring profiles

| Profile | Usage |
|---|---|
| `dev` | Local defaults for every variable above; `ddl-auto=update`; SQL logging on |
| `prod` | Every variable required from the environment; `ddl-auto=validate`; SQL logging off |

## User Stories
See [`docs/user-stories.md`](docs/user-stories.md).

## Architecture Decisions
See [`docs/adrs.md`](docs/adrs.md).

## Class Diagram
See [`docs/class-diagram.puml`](docs/class-diagram.puml). Open it with a PlantUML plugin or viewer to render it.

## Software Architecture (C4 Model)
See [`docs/software-architecture.dsl`](docs/software-architecture.dsl). Open it with the Structurizr CLI or [structurizr.com/dsl](https://structurizr.com/dsl) to render it.

## Architecture notes
- `shared.application.result.Result` and `shared.application.result.ApplicationError` model every command outcome without introducing HTTP or domain concepts.
- Every bounded context splits its application layer into a `*CommandService` and a `*QueryService` (CQRS) — see [ADR-0007](docs/adrs.md#adr-0007-cqrs-command-and-query-services-are-separate-contracts).
- No aggregate carries a JPA annotation; persistence lives in a parallel `*PersistenceEntity`/`*PersistenceAssembler`/`*RepositoryImpl` per aggregate — see [ADR-0002](docs/adrs.md#adr-0002-hexagonal-persistence-the-domain-model-never-carries-a-jpa-annotation).
- `learning` reaches `profiles` only through `ProfilesContextFacade` and `ProfileCreatedIntegrationEvent`, never `profiles.domain` — see [ADR-0004](docs/adrs.md#adr-0004-cross-context-integration-through-an-acl-facade-and-a-published-domain-event-never-a-direct-domain-dependency).

## Error responses
- Validation and domain input errors return `400 Bad Request`.
- A conflicting or duplicate resource returns `409 Conflict`.
- A business rule violation (an invalid state transition, for example) returns `422 Unprocessable Entity`.
- Not-found lookups return `404 Not Found`.
- Every error response follows the schema in [TS-ARCH002](docs/user-stories.md).

## Getting Started
1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd learning-center-platform
   ```
2. Set the environment variables listed above (see Project Setup step 6).
3. Build the project:
   ```bash
   ./mvnw clean install
   ```
4. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
5. Access the API:
   - Swagger UI: `http://localhost:8080/swagger-ui/index.html`
   - Or sign up and sign in first, for example:
     ```bash
     curl -X POST http://localhost:8080/api/v1/users \
          -H "Content-Type: application/json" \
          -d '{"username": "jane.doe", "password": "a-strong-password", "roles": ["ROLE_USER"]}'
     ```

## Deployment
See the [Dockerfile](Dockerfile) for the containerized build. The runtime stage expects every environment variable above (except the `dev` defaults) to be set, and `SPRING_PROFILES_ACTIVE=prod`.

## Contributing
See [`CONTRIBUTING.md`](CONTRIBUTING.md).

## License
MIT, see [`LICENSE.md`](LICENSE.md).


## Diferente

# APU Winery Terroir Shield Platform (`eb7753u202116018`)

## Overview

RESTful API for APU Winery's Terroir Shield platform. It monitors Andean wine micro-lots (`WineBatch`) and allocates exclusive bottles to high-end restaurants (`WineOrder`) using Domain-Driven Design, CQRS, ACL integration between `sales` and `winery`, and hexagonal persistence.

## Author

- Student code: **u202116018**
- Course: 1ASI0729 - Desarrollo de Aplicaciones Open Source
- Section / NRC: 7753

## Bounded Contexts

| Context | Responsibility |
|---------|----------------|
| `shared` | Shared kernel: `Result`, `Metrics`, auditing base entity, naming strategy, i18n, OpenAPI, domain event publisher |
| `winery` | `WineBatch` aggregate, ripening status calculation, seeding, order-placed event handling |
| `sales` | `WineOrder` aggregate, ACL validation against winery, `OrderPlacedEvent` publication |

## Initial Data Seeding

Upon startup (`ApplicationReadyEvent`), the application automatically populates the `wine_batches` table with the following initial records:

| ID | Batch Code | Bottle Estimate | pH Level | Sugar Density | Initial Ripening Status |
|----|------------|-----------------|----------|---------------|-------------------------|
| `1` | `APU-BATCH-00011` | `350` | `3.50` | `4.25` | `READY` |
| `2` | `APU-BATCH-00032` | `120` | `3.60` | `4.80` | `READY` |
| `3` | `APU-BATCH-00064` | `800` | `3.82` | `5.10` | `FERMENTING` (pH > 3.65) |
| `4` | `APU-BATCH-00128` | `450` | `3.45` | `3.15` | `READY` |

## Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/api/v1/wine-batches` | List all wine batches (includes calculated `ripeningStatus`, excludes audit fields) |
| `POST` | `/api/v1/wine-orders` | Create a wine order (`201 Created`) |

git config --global user.name “Mel Andree Orellana Rodriguez”
git config --gobal user.email “mel.andres097@gmail.com”

git init 
git branch -M main 
git remote add origin <enlace>
git add .
git  commit -m “feat: initial commit”
git push -u origin main 

git checkout -b develop 
git push -u origin develop

//si esque llegaran a ponerse varios commit 
git reset --soft HEAD~1
git reset 
de nuevo el commit 


git config --global user name “”
git config --global user.email “”

git auth login 
git auth logout 

git init 
git branch -M main 
git remote add origin <enlace>
git add .
git commit -m “feat: initial commit”
git push -u origin main 

git checkout -b develop
git push -u origin develop

git checkout main 

git pull 

git clone <enlace>

git reset --soft HEAD~1
git reset 


spring Boot DevTool
spring web
spring Data JPA
MysqlDriver
Validation
Lombok
