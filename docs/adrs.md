# Architecture Decision Records

This document records significant architecture decisions for the Learning Center Platform.
Each record captures the context, decision, and consequences so that future
changes can revisit decisions with their original trade-offs in view.

## Process

- Records are numbered sequentially and use the `ADR-NNNN` identifier.
- New records are appended; accepted records are not silently rewritten.
- When a decision changes, add a new ADR that supersedes the old one and update
  its status to `Superseded` with a link to the replacement.
- Use `Proposed`, `Accepted`, `Rejected`, `Deprecated`, or `Superseded` as status.
- Keep records focused on durable decisions, not implementation notes or
  temporary tasks.

## Index

| ADR | Title | Status |
|---|---|---|
| [ADR-0001](#adr-0001-resultt-e-for-railway-oriented-outcomes-instead-of-exceptions) | Result<T, E> for Railway-Oriented Outcomes Instead of Exceptions | Accepted |
| [ADR-0002](#adr-0002-hexagonal-persistence-the-domain-model-never-carries-a-jpa-annotation) | Hexagonal Persistence: the Domain Model Never Carries a JPA Annotation | Accepted |
| [ADR-0003](#adr-0003-value-objects-for-every-domain-primitive-with-a-validation-rule) | Value Objects for Every Domain Primitive With a Validation Rule | Accepted |
| [ADR-0004](#adr-0004-cross-context-integration-through-an-acl-facade-and-a-published-domain-event-never-a-direct-domain-dependency) | Cross-Context Integration Through an ACL Facade and a Published Domain Event, Never a Direct Domain Dependency | Accepted |
| [ADR-0005](#adr-0005-a-repository-adapters-save-republishes-domain-events-by-hand) | A Repository Adapter's `save()` Republishes Domain Events by Hand | Accepted |
| [ADR-0006](#adr-0006-stateless-jwt-authentication-instead-of-server-side-sessions) | Stateless JWT Authentication Instead of Server-Side Sessions | Accepted |
| [ADR-0007](#adr-0007-cqrs-command-and-query-services-are-separate-contracts) | CQRS: Command and Query Services Are Separate Contracts | Accepted |
| [ADR-0008](#adr-0008-enrollment-references-a-course-by-identity-courseid-not-the-whole-aggregate) | `Enrollment` References a Course by Identity (`CourseId`), Not the Whole Aggregate | Accepted |
| [ADR-0009](#adr-0009-rfc-9457-problemdetail-instead-of-a-custom-error-resource) | RFC 9457 `ProblemDetail` Instead of a Custom Error Resource | Accepted |
| [ADR-0010](#adr-0010-localize-the-problemdetail-details-field-not-just-its-title) | Localize the `ProblemDetail` `details` Field, Not Just Its Title | Accepted |

## ADR-0001: Result<T, E> for Railway-Oriented Outcomes Instead of Exceptions

- **Status:** Accepted
- **Date:** 2026-10-25

### Context

Command and query handlers across all four bounded contexts need to report an expected failure — a duplicate title, a missing course, a business rule violation — distinctly from an unexpected one (a database outage, a programming error). Expected failures aren't exceptional: an exception should signal a programming error or an infrastructure failure, not a routine business outcome a caller must plan for.

### Decision

Every command handler returns a sealed `Result<T, E>` (`Success<T, E>`, `Failure<T, E>`) with static factories `success`/`failure`, and composition helpers (`map`, `flatMap`, `mapError`, `recover`). `ApplicationError` is the shared error shape (`code`, `message`, `details`), with static factories per error family — `validationError`, `notFound`, `conflict`, `businessRuleViolation`, `unexpected` — whose `code` suffix drives the HTTP status at the REST boundary (`ResponseEntityAssembler`).

### Consequences

- A `handle()` signature states every possible outcome in its return type; a caller can't accidentally ignore a failure path.
- One shared error shape across `iam`, `profiles`, and `learning` means one shared `ResponseEntityAssembler`/`ProblemDetailFromApplicationErrorAssembler` pair, instead of each context inventing its own.
- More ceremony than a thrown exception for a single call site; `fold`-style handling is slightly less familiar than `try`/`catch` to a reader new to the pattern.

## ADR-0002: Hexagonal Persistence: the Domain Model Never Carries a JPA Annotation

- **Status:** Accepted
- **Date:** 2026-10-25

### Context

`Course`, `Student`, `Enrollment`, `Profile`, and `User` are the domain concepts this platform is actually about. Annotating them directly with `@Entity`/`@Column`/`@ManyToOne` would couple every aggregate's shape to Hibernate's mapping rules, and would make it impossible to evolve the domain model's shape independently of the table schema (for example, splitting one table across two aggregates later).

### Decision

Each aggregate has a parallel `*PersistenceEntity` (the actual `@Entity`), a `*PersistenceAssembler` (static `toEntityFromDomain`/`toDomainFromEntity`), and a `*RepositoryImpl` adapter implementing the domain's own `*Repository` port by delegating to a Spring Data `*PersistenceRepository`. The domain model imports nothing from `jakarta.persistence`.

### Consequences

- The domain model stays readable as domain concepts only; a reviewer never has to mentally filter out ORM concerns to see the business rule.
- Every aggregate needs four classes instead of one `@Entity`; accepted, since it's boilerplate proportional to the number of aggregates, not to the number of features.
- A domain-model change (new field) always touches its assembler too — a compile error, not a runtime surprise, if forgotten in one direction.

## ADR-0003: Value Objects for Every Domain Primitive With a Validation Rule

- **Status:** Accepted
- **Date:** 2026-10-25

### Context

A person's name, email address, and street address (`profiles`), a student's record id and a tutorial's id (`learning`) are all just strings or numbers at the database level, each needing validation wherever they're constructed. A bare `String`/`Long` field lets any code construct an invalid aggregate.

### Decision

`PersonName`, `EmailAddress`, `StreetAddress`, `AcmeStudentRecordId`, `ProfileId`, and `TutorialId` are immutable value objects that validate on construction, persisted through a `*PersistenceConverter` (`EmailAddressPersistenceConverter`, `AcmeStudentRecordIdPersistenceConverter`, `ProfileIdPersistenceConverter`) or a `*PersistenceEmbeddable` (`PersonNamePersistenceEmbeddable`, `StreetAddressPersistenceEmbeddable`) when a value object maps to more than one column.

### Consequences

- An aggregate cannot exist with an invalid value in any of these fields, regardless of which code path constructed it.
- A converter or embeddable per value object is boilerplate proportional to the number of persisted value objects.

## ADR-0004: Cross-Context Integration Through an ACL Facade and a Published Domain Event, Never a Direct Domain Dependency

- **Status:** Accepted
- **Date:** 2026-10-25

### Context

`learning` needs to read and create `profiles` data (`ExternalProfileService` needs to find a profile by email, or create one), and `learning` needs to react when a `Profile` is created, by auto-provisioning a matching `Student`. A direct dependency from `learning` onto `profiles.domain.model.aggregates.Profile` would let a change to `Profile`'s internals silently break `learning`, and would make the bounded contexts impossible to deploy or evolve independently.

### Decision

`profiles` exposes exactly two integration surfaces to the rest of the system: `ProfilesContextFacade` (an ACL interface in `profiles.interfaces.acl`, implemented by `ProfilesContextFacadeImpl`, taking and returning primitives, never a `Profile`), and `ProfileCreatedIntegrationEvent` (in `profiles.interfaces.events`, republished by `ProfileCreatedEventHandler` from the internal `ProfileCreatedEvent`). `learning.application.internal.outboundservices.acl.ExternalProfileService` wraps the facade; `learning.application.internal.eventhandlers.LearningProfileCreatedEventHandler` subscribes to the integration event and dispatches `CreateStudentByProfileIdCommand` — idempotent by construction (`findByProfileId(...).orElseGet(() -> save a new Student(...))`), so a replayed event is safe.

### Consequences

- `learning` never imports anything from `profiles.domain`; the two contexts can change their internal aggregate shape independently.
- A profile-creation failure in the event handler logs a warning and never throws — a failed reactive provisioning shouldn't roll back the profile creation that triggered it — which means a `Student` can, in principle, fail silently to provision; acceptable here because `StudentCommandService.handle(CreateStudentCommand)` already covers the case where no `Student` exists yet when one is first needed directly.

## ADR-0005: A Repository Adapter's `save()` Republishes Domain Events by Hand

- **Status:** Accepted
- **Date:** 2026-10-25

### Context

Spring Data's automatic `@DomainEvents`/`@AfterDomainEventPublication` publication only fires for the exact object type passed to `.save()`. `ProfileRepositoryImpl.save(Profile)` and `EnrollmentRepositoryImpl.save(Enrollment)` both call `profilePersistenceRepository.save(entity)`/`enrollmentPersistenceRepository.save(entity)` internally — passing the `*PersistenceEntity`, not the domain aggregate — so the framework's automatic mechanism never sees the aggregate that actually registered the event.

### Decision

Rather than repeat this manual publish-then-clear pair by hand in every adapter, it's centralized in one reusable `DomainEventPublisher` (`shared.infrastructure.events`): every `*RepositoryImpl.save()` injects it and calls `domainEventPublisher.publishAndClearEvents(saved)` once, right after the JPA save completes (and after the generated id is assigned, for a newly created aggregate).

### Consequences

- `ProfileCreatedEvent` and `TutorialCompletedEvent` reliably fire exactly once per save, with the real persisted id available to listeners.
- Every repository adapter follows the exact same one-line call, even one whose aggregate doesn't register any event yet (`RoleRepositoryImpl`, `UserRepositoryImpl`) — `publishAndClearEvents` is a harmless no-op on an empty event list, so there's one pattern to learn instead of two.
- There is still no compiler check forcing a new aggregate's repository adapter to call it — forgetting the call still compiles, has no failing test, and silently does nothing.

## ADR-0006: Stateless JWT Authentication Instead of Server-Side Sessions

- **Status:** Accepted
- **Date:** 2026-10-25

### Context

The REST API has no server-side session state to scale, and its clients (a SPA, iOS, and Android apps, per `docs/software-architecture.dsl`) are not browsers relying on cookies by default.

### Decision

`POST /api/v1/tokens` issues a JWT (`TokenService`/`BearerTokenService`, HMAC-signed with `authorization.jwt.secret`, expiring after `authorization.jwt.expiration.days`). Every other endpoint requires `Authorization: Bearer <token>`, validated by `BearerAuthorizationRequestFilter` before Spring Security's own authorization rules run. `WebSecurityConfiguration` permits only `POST /api/v1/users`, `POST /api/v1/tokens`, and the Swagger paths without a token — sign-up and sign-in are themselves pure REST resources, `/users` and `/tokens`, never an `/authentication/**` namespace.

### Consequences

- No server-side session store to scale or invalidate; any instance can validate any token independently.
- Revoking a single issued token before its expiration isn't possible without adding a server-side denylist — not needed yet, acceptable for this platform's current scope.

## ADR-0007: CQRS: Command and Query Services Are Separate Contracts

- **Status:** Accepted
- **Date:** 2026-10-25

### Context

A single `CourseService` handling both "create a course" and "get a course by id" mixes a write concern (validation, invariants, side effects) with a read concern (shape the response needs) behind one interface, growing without a clear seam as more operations are added.

### Decision

Every bounded context splits its application layer into a `*CommandService` (one `handle(SomeCommand)` method per write operation, returning `Result<T, ApplicationError>`) and a `*QueryService` (one `handle(SomeQuery)` method per read operation, returning the value directly or an `Optional`/`List`). One feature is one Command or one Query, never bundled.

### Consequences

- A command's `handle` method is always about validating and mutating; a query's is always about retrieving — no method on either interface needs a comment explaining which kind it is.
- Two services per bounded context capability instead of one; acceptable, since the split tracks a real difference in what each side needs to do.

## ADR-0008: `Enrollment` References a Course by Identity (`CourseId`), Not the Whole Aggregate

- **Status:** Accepted
- **Date:** 2026-11-12

### Context

`Enrollment` originally held a direct reference to the whole `Course` aggregate. Loading or saving an `Enrollment` always dragged the entire `Course` graph with it, and nothing stopped code reached through the enrollment from mutating `Course` state it had no business touching. Deleting a course with active enrollments had no explicit guard either — the relationship existed as an object reference, not as a checked business rule.

### Decision

`Enrollment` references a course only by its identity, through a `CourseId` value object, persisted via a `CourseIdPersistenceConverter`. Any code that needs the course's own fields goes through `CourseRepository`/`CourseQueryService` explicitly, never through `Enrollment`. `CourseCommandServiceImpl.handle(DeleteCourseCommand)` now checks `enrollmentRepository.existsByCourseId(...)` first and returns `ApplicationError.conflict(...)` if active enrollments exist.

### Consequences

- `Enrollment` and `Course` are loaded, saved, and evolved independently; an enrollment query never implicitly loads a course.
- Deleting a course with active enrollments fails explicitly with a 409 instead of silently orphaning the reference.
- A feature that needs both the enrollment and the course's own fields (a combined view) makes two explicit calls instead of following one reference.

## ADR-0009: RFC 9457 `ProblemDetail` Instead of a Custom Error Resource

- **Status:** Accepted
- **Date:** 2026-11-12

### Context

Error responses used to be shaped by a hand-rolled `ErrorResource`/`ErrorResponseAssembler` pair — a bespoke envelope only this API understood, duplicating what Spring already provides as a standard.

### Decision

`ProblemDetailFromApplicationErrorAssembler` converts every `ApplicationError` into a Spring `ProblemDetail` (`type`, `title`, `status`, `detail`, plus `code`/`details` extension properties), replacing `ErrorResource`/`ErrorResponseAssembler` everywhere. `GlobalExceptionHandler` builds the same shape for exceptions that never went through an `ApplicationError`. The error type URI (`/api/v1/errors/...`) and title are derived mechanically from the error code's `_NOT_FOUND`/`_CONFLICT` suffix, so a new error code gets both for free.

### Consequences

- Clients get a standard, self-describing error envelope (RFC 9457) instead of one only this API understands.
- One assembler handles every error family instead of a parallel resource class per error type.
- A new error code needs a distinct HTTP status or title only when the generic suffix-based rule doesn't already fit it.

## ADR-0010: Localize the `ProblemDetail` `details` Field, Not Just Its Title

- **Status:** Accepted
- **Date:** 2026-11-12

### Context

Locale-aware messages already covered the generic `detail` field (`Validation failed`/`Validación fallida`, resolved from `messages.properties`) and Bean Validation's own `@NotBlank(message = "{key}")` substitution. But `details` — the specific explanation a thrown `IllegalArgumentException` carries (for example `"validation.student-record-id.invalid-uuid"`) — was passed straight through from the exception's message, so an English and a Spanish client saw the exact same raw validation key or hardcoded string.

### Decision

`GlobalExceptionHandler.resolveLocalizedDetailOrRaw(String)` treats the exception's message as a `messages.properties` key: if the bundle has that key in the request's own locale (resolved by `AcceptHeaderLocaleResolver`), it resolves and returns the localized text; if the key isn't found, it falls back to the raw message unchanged, so a message that was never meant to be a lookup key still reaches the client exactly as thrown. `ProblemDetailFromApplicationErrorAssembler` applies the same two-step lookup (a per-error-code specific key, then a per-family fallback key) to the top-level `detail` field for `ApplicationError`s.

### Consequences

- A Spanish client reads `"El id de registro del estudiante debe ser un UUID válido"` for the same condition an English client reads as `"Student record id must be a valid UUID"`, from the one thrown exception.
- Every `IllegalArgumentException` message doubles as a `messages.properties` key by convention; a message that doesn't follow the convention still degrades safely to raw text instead of breaking.
- A typo in a message key falls back silently to the raw key string rather than failing loudly — acceptable, since the fallback is still a readable message, not a crash.
