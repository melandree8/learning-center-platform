# Contributing to ACME Learning Center Platform

Thank you for your interest in contributing. This document lists the conventions this codebase follows.

## Domain-Driven Design (DDD) Principles

- **Bounded Contexts**: keep domain logic within its own context. `iam` handles authentication and authorization; `profiles` handles a person's identity data; `learning` handles courses, students, and enrollments; `shared` is the cross-cutting kernel.
- **Aggregate Roots**: `Course`, `Student`, `Enrollment`, `Profile`, and `User` each enforce their own invariants and extend `AbstractDomainAggregateRoot`.
- **Value Objects**: use an immutable, self-validating type for any domain primitive with a validation rule — `PersonName`, `EmailAddress`, `StreetAddress`, `AcmeStudentRecordId`, `ProfileId`, `TutorialId`.
- **Hexagonal persistence**: the domain model never imports `jakarta.persistence`. Each aggregate has a parallel `*PersistenceEntity`, `*PersistenceAssembler`, and `*RepositoryImpl` adapter.
- **CQRS**: commands (`application.commandservices`) and queries (`application.queryservices`) are separate contracts; one feature branch is one Command or one Query.
- **Railway-Oriented error handling**: a command handler returns `Result<T, ApplicationError>` for an expected failure, never an exception.
- **Cross-context integration**: only through an ACL facade (`ProfilesContextFacade`) and published integration events (`ProfileCreatedIntegrationEvent`), never a direct dependency on another context's `domain` package.
- **Architecture Decision Records**: architectural changes are documented in `docs/adrs.md`.

## Technical Stack

- **Java 27**: records, sealed interfaces, pattern matching in `switch`.
- **Spring Boot 4.x**: constructor injection, RESTful controllers, Spring Data JPA, Spring Security.
- **MySQL**: the real datastore behind every environment profile.
- **springdoc-openapi**: Swagger UI, generated from the controllers.
- **Maven**: use the bundled wrapper, `./mvnw`.

## Commit Message Guidelines

Conventional Commits, format `<type>(<scope>): <description>.` (lowercase, period at the end).

- **feat**: a new feature
- **fix**: a bug fix
- **docs**: documentation changes
- **refactor**: a code change that neither fixes a bug nor adds a feature
- **test**: adding or correcting tests
- **build**: changes to the build system or dependencies
- **chore**: anything that doesn't touch `src` or `test`

Example: `feat(courses): add course repository.`

## Versioning Policy

Semantic Versioning (SemVer).

## Git Flow Workflow

- **main**: production-ready; only stable releases merge here.
- **develop**: the integration branch; all work starts here.
- **feature/**: new features, branched off `develop`.
- **release/**: release preparation, branched off `develop`.

## Pull Request Process

1. Branch from `develop` with the `feature/` prefix.
2. Run the test suite and confirm it's green.
3. Follow the existing code style and naming.
4. Update `CHANGELOG.md`.
5. Describe the change clearly in the PR.
6. Once approved, it merges into `develop`.
