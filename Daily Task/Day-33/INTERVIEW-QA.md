# Day 33 — Interview Questions and Answers

## 1. What is integration testing?

Integration testing verifies whether multiple components work correctly together. In Spring Boot, it can verify the interaction between controllers, services, repositories, and databases.

## 2. What is @SpringBootTest?

@SpringBootTest loads the Spring application context for testing. It allows tests to use real Spring-managed beans and verify application-level integration.

## 3. What is MockMvc?

MockMvc tests Spring MVC controllers without starting a real HTTP server. It can perform simulated HTTP requests and verify status codes, headers, and response bodies.

## 4. Difference between @WebMvcTest and @SpringBootTest?

@WebMvcTest focuses on the MVC layer and usually requires dependencies such as services to be mocked. @SpringBootTest loads the broader application context and can test multiple layers together.

## 5. What is Testcontainers?

Testcontainers is a Java library that runs disposable services such as MySQL, PostgreSQL, and other dependencies inside containers for automated tests.

## 6. Why use Testcontainers instead of only H2?

H2 is fast and convenient, but it may behave differently from MySQL. Testcontainers can test against the actual database engine and expose database-specific issues.

## 7. What does @DynamicPropertySource do?

It registers dynamic Spring properties. In this project, it supplies the connection URL, username, and password created by the MySQL container.

## 8. What is separation of concerns?

It means each layer or class should have a clearly defined responsibility. The controller handles HTTP, the service handles business logic, and the repository handles data access.

## 9. What is a magic value?

A magic value is a literal value used without a clear explanation. Named constants or configuration properties make important values easier to understand and maintain.

## 10. What is defensive coding?

Defensive coding anticipates invalid or unexpected input and handles it safely through validation, appropriate exceptions, and clear error responses.

## 11. Why use DTOs?

DTOs control what data enters and leaves an API. They reduce coupling between the API and database model and help avoid exposing internal entity fields.

## 12. Why use constructor injection?

Constructor injection makes required dependencies explicit, supports immutable fields, and makes classes easier to test.