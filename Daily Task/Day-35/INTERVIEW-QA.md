# Day 35 — Interview Questions and Answers

## 1. What is SonarQube?

SonarQube is a static code analysis platform used to identify bugs, vulnerabilities, code smells and maintainability issues.

## 2. What is static code analysis?

It examines source code without executing the application in its normal runtime environment.

## 3. What is a code smell?

A code smell is a maintainability problem that may indicate poor design or unnecessary complexity.

## 4. What is the difference between a bug and a vulnerability?

A bug can cause incorrect behaviour. A vulnerability is a security weakness that may be exploited.

## 5. What is a security hotspot?

A security-sensitive code location that requires manual review. It is not automatically a confirmed vulnerability.

## 6. What is a quality profile?

A collection of analysis rules applied to a programming language.

## 7. What is a quality gate?

A set of conditions used to decide whether a project meets configured quality requirements.

## 8. What is the difference between JaCoCo and SonarQube?

JaCoCo measures Java test coverage. SonarQube analyses code quality and can import coverage reports.

## 9. Can SonarQube replace JUnit?

No. SonarQube analyses code, while JUnit executes automated tests to verify behaviour.

## 10. Can AI generate JUnit tests?

Yes. AI coding assistants can suggest test cases, assertions and test structures. Developers must review and execute them.

## 11. Why can AI-generated mocks be incorrect?

AI may assume dependencies or method behaviour that do not exist in the actual application.

## 12. Why are weak assertions dangerous?

They allow incorrect application behaviour to pass a test.

## 13. Should you mock the class being tested?

Generally no. The class under test should execute its real implementation. Mock its external dependencies when appropriate.

## 14. What is the difference between unit and integration testing?

Unit testing verifies a small component in isolation. Integration testing verifies interactions between multiple components.