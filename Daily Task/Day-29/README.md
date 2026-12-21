
# Day 29 - Spring Security

## Objective

Implement authentication and authorization using Spring Security.

## Technologies

- Java 21
- Spring Boot 3.4.0
- Spring Security
- Maven
- REST API
- BCrypt
- JUnit 5
- MockMvc

## Features

1. HTTP Basic authentication
2. In-memory user management
3. BCrypt password encoding
4. Role-based access control
5. SecurityFilterChain configuration
6. Method-level authorization
7. Stateless session configuration
8. Automated security testing

## Demo Users

| Username | Role |
|---|---|
| admin | ADMIN |
| operator | OPERATOR |
| passenger | PASSENGER |

Local demo passwords are documented in the training notes.
Do not reuse them in production.

## Run

```powershell
mvn clean test
mvn spring-boot:run
```

## Base URL

http://localhost:8080

## Important Concepts

- Authentication
- Authorization
- SecurityFilterChain
- UserDetailsService
- UserDetails
- PasswordEncoder
- BCryptPasswordEncoder
- AuthenticationManager
- SecurityContextHolder
- Role-based access control
- HTTP Basic Authentication
- HTTP 401 and 403
