# Employee Management System

Spring Boot 3 / Java 17 REST API for managing employees and departments, with
[Flyway](https://flywaydb.org/) driving all schema changes (Hibernate `ddl-auto` is set to
`validate` — it never generates DDL).

## Stack

- Spring Boot 3.3 (Web, Data JPA, Validation)
- PostgreSQL
- Flyway (schema migrations)
- Lombok
- Testcontainers (integration tests spin up a real Postgres and apply migrations)

## Project layout

```
src/main/java/com/techverito/ems/
  entity/       JPA entities (Employee, Department)
  repository/   Spring Data repositories
  service/      Service interfaces + impl
  controller/   REST controllers
  dto/          Request/response records
  mapper/       Entity <-> DTO mapping
  exception/    Custom exceptions + @RestControllerAdvice
src/main/resources/
  application.yml
  db/migration/       Flyway SQL migrations (V1__..., V2__..., ...)
```

## Running locally

1. Start Postgres:
   ```bash
   docker compose up -d
   ```
2. Run the app (Flyway migrates the schema automatically on startup):
   ```bash
   ./mvnw spring-boot:run
   ```
   Override connection details with env vars: `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`.

## Flyway migrations

Migration scripts live in `src/main/resources/db/migration` and follow the
`V<version>__<description>.sql` naming convention.

Useful commands (via the `flyway-maven-plugin`, reads the same `DB_URL`/`DB_USERNAME`/`DB_PASSWORD` env vars):

```bash
./mvnw flyway:info      # show applied/pending migrations
./mvnw flyway:migrate   # apply pending migrations
./mvnw flyway:validate  # verify applied migrations match local scripts
```

To add a new migration, create a new `V<N>__description.sql` file with the next version
number — never edit a migration that has already been applied to a shared environment.

## API

| Method | Path                     | Description          |
|--------|--------------------------|-----------------------|
| GET    | `/api/v1/departments`    | List departments     |
| POST   | `/api/v1/departments`    | Create department    |
| GET    | `/api/v1/departments/{id}` | Get department     |
| DELETE | `/api/v1/departments/{id}` | Delete department  |
| GET    | `/api/v1/employees`      | List employees       |
| POST   | `/api/v1/employees`      | Create employee      |
| GET    | `/api/v1/employees/{id}` | Get employee         |
| PUT    | `/api/v1/employees/{id}` | Update employee      |
| DELETE | `/api/v1/employees/{id}` | Delete employee      |

## Tests

```bash
./mvnw test
```

The context test uses Testcontainers to boot a throwaway Postgres container and confirms
the Flyway migrations apply cleanly and the Spring context starts.
