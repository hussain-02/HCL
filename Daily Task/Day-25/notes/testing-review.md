\# Day 25 — Testing Review



\## Objective

Review integration testing concepts and improve the reliability of existing Spring Boot tests.



\## 1. Unit testing

Unit testing verifies a small unit of code independently, usually by isolating its dependencies.



Example:

\- Testing a service method.

\- Mocking its repository dependency.

\- Asserting the returned result or exception.



\## 2. Integration testing

Integration testing verifies that multiple application components work together.



Example:

\- Spring application context.

\- Controller and service integration.

\- Repository and database integration.



\## 3. Spring testing tools



\### @SpringBootTest

Loads the Spring application context for integration testing.



\### MockMvc

Performs simulated HTTP requests against Spring MVC without requiring a real HTTP server.



\### Testcontainers

Runs disposable containerized dependencies, such as databases, for tests.



\## 4. Test review checklist

\- Verify application context loading.

\- Verify successful API responses.

\- Verify error responses.

\- Verify response body fields.

\- Verify persistence when applicable.

\- Verify invalid input handling.

\- Verify missing-record behavior.

\- Ensure tests do not depend on execution order.



\## 5. Test quality principles

\- Use meaningful test names.

\- Arrange, Act, Assert.

\- Test behavior rather than implementation details.

\- Include normal, boundary, and failure scenarios.

\- Avoid unnecessary mocking.

\- Keep tests independent.



\## 6. Practical work

Select one service and review its existing tests. Add meaningful tests for uncovered business scenarios.



\## 7. Learning outcome

Testing is not only about executing code. It is about verifying that the application behaves correctly under expected and unexpected conditions.

