# Day 33 — Integration Testing and Best Coding Practices

## Objective

Practice Spring Boot integration testing, MockMvc API testing, Testcontainers basics, and clean coding principles.

## Project

Student Management REST API.

## Technologies

- Java 21
- Spring Boot 3.4.5
- Spring Web
- Spring Data JPA
- Bean Validation
- H2
- MySQL
- JUnit 5
- MockMvc
- Testcontainers
- Maven

## API endpoints

| Method | Endpoint | Expected result |
|---|---|---|
| POST | /api/v1/students | 201 Created |
| GET | /api/v1/students | 200 OK |
| GET | /api/v1/students/{id} | 200 OK |
| GET | /api/v1/students/99999 | 404 Not Found |

## Run the application

```powershell
mvn spring-boot:run
```

Application URL: http://localhost:8085

## Run integration tests

```powershell
mvn test
```

The MockMvc tests use H2. The Testcontainers test uses MySQL in Docker and is automatically skipped when Docker is unavailable.

## Run only MockMvc integration tests

```powershell
mvn -Dtest=StudentIntegrationTest test
```

## Run only Testcontainers test

Make sure Docker Desktop is running, then execute:

```powershell
mvn -Dtest=StudentMySqlContainerTest test
```

## API examples

### Create student

POST http://localhost:8085/api/v1/students

```json
{
  "name": "Mohammed",
  "email": "mohammed@example.com"
}
```

Expected response: HTTP 201.

```json
{
  "id": 1,
  "name": "Mohammed",
  "email": "mohammed@example.com"
}
```

### Get all students

GET http://localhost:8085/api/v1/students

### Get student by ID

GET http://localhost:8085/api/v1/students/1

## Architecture

Controller → Service → Repository → Database

- Controller handles HTTP requests and responses.
- Service contains business rules.
- Repository handles persistence.
- Entity represents the database table.
- DTO separates API input/output from persistence entities.
- GlobalExceptionHandler centralizes API error handling.

## Best practices demonstrated

1. Constructor injection.
2. Single responsibility and separation of concerns.
3. Meaningful class and method names.
4. DTOs instead of exposing entities directly.
5. Validation at the API boundary.
6. Centralized exception handling.
7. Read-only transactions for query methods.
8. No hardcoded database credentials in production code.
9. Automated integration tests.
10. Test isolation through database cleanup.

## Important note

The MySQL Testcontainers test requires Docker. If Docker is unavailable, it is skipped by the Testcontainers configuration. H2-based MockMvc tests can still run.