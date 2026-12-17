\# Integration Testing



\## Definition

Integration testing verifies that multiple application

components work together correctly.



\## Unit Testing vs Integration Testing



Unit testing:

\- Tests an individual component.

\- Usually uses mocks.

\- Executes quickly.



Integration testing:

\- Tests multiple connected components.

\- Can use actual Spring beans and databases.

\- Verifies component interaction.



\## Spring Boot Testing



\### @SpringBootTest

Loads the Spring application context.



\### MockMvc

Simulates HTTP requests and verifies responses

without starting an external web server.



\### Testcontainers

Runs temporary services such as databases in Docker

containers for integration testing.



\## Important Annotations



\- @SpringBootTest

\- @AutoConfigureMockMvc

\- @Testcontainers

\- @Container

\- @Test



\## Important Assertions



\- status().isOk()

\- status().isCreated()

\- status().isBadRequest()

\- status().isNotFound()



\## Practical Learning



1\. Test application context startup.

2\. Test successful API responses.

3\. Test invalid requests.

4\. Test missing resources.

5\. Understand database integration testing.



\## Interview Questions



1\. What is integration testing?

2\. What is @SpringBootTest?

3\. What is MockMvc?

4\. What is Testcontainers?

5\. How is integration testing different from unit testing?

