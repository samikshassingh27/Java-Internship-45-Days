# Day 4 — Task 2: Spring Security Auth JWT

**Level:** 4  
**Domain:** Security  
**Focus:** Secure API endpoints with JSON Web Tokens and role-based authorization

## Overview
Implements stateless Spring Security, a JWT authentication filter, token issuing endpoint, and role-protected routes.

## Requirements
- JDK 21
- Maven 3.9+
- IntelliJ IDEA


## Run
From this task folder (the folder containing `pom.xml`):

```powershell
mvn clean test
mvn spring-boot:run
```

For a plain Java task, use:

```powershell
mvn clean test
mvn package
java -jar target/day04-task2-1.0.0.jar
```

## Configuration

Set a strong JWT signing secret before running:

```powershell
$env:JWT_SECRET="replace-with-a-random-secret-at-least-32-characters"
```

The sample credentials and role mapping are for local learning only. Replace them with a
persistent user store, password hashing, key rotation, token expiry policy, refresh-token
revocation, HTTPS, and audit logging before any real deployment.

## Design decisions
- Java 21 is used for a consistent LTS development environment.
- Maven keeps dependencies and build steps reproducible.
- Domain logic is separated from the application entry point.
- Inputs are checked at boundaries rather than relying on callers to behave correctly.
- Errors are logged with useful context; internal details should not be returned to API clients.

## Tests and verification
Run `mvn clean test`. Add screenshots of your actual test output and API requests after
running locally. Do not report a test as passing until you have run it.

## Limitations and next improvements
- Add pagination and database indexes for larger datasets.
- Add integration tests against a disposable database.
- Add API documentation (OpenAPI) and structured observability.
- Add authorization tests for every role and endpoint.
