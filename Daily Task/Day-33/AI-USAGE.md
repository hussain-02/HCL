# AI Usage — Day 33

## Purpose

AI assistance was used to understand the structure of Spring Boot integration tests, MockMvc, Testcontainers, and clean coding practices.

## Topics reviewed

- @SpringBootTest
- @AutoConfigureMockMvc
- MockMvc request and response assertions
- Testcontainers MySQL
- @DynamicPropertySource
- Separation of concerns
- DTOs and validation
- Centralized exception handling

## Student responsibility

I must be able to explain the purpose and flow of every class, execute the tests, understand failures, and modify the code independently.

## Review questions

1. Why does the integration test use a real Spring context?
2. Why is H2 used for the MockMvc tests?
3. Why is MySQL used in the Testcontainers test?
4. What happens when Docker is unavailable?
5. Which class owns the duplicate-email business rule?
6. Why does the controller not directly access the repository?