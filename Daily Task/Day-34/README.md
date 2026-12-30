# Day 34 — Coding Standards and Code Coverage

## Objective

Learn professional Java coding conventions and measure automated test coverage using JaCoCo.

## Technologies

- Java 21
- Spring Boot 3.4.5
- Maven
- JUnit 5
- JaCoCo
- SLF4J

## Project scenario

Employee registration validation service.

## Package structure

- model: Employee data model.
- service: Employee registration and validation rules.
- exception: Custom exception classes.
- test: Automated service tests.

## Coding standards applied

1. PascalCase for class names.
2. camelCase for methods and variables.
3. UPPER_SNAKE_CASE for constants.
4. Meaningful names.
5. Constructor-free stateless service dependency design.
6. Private validation method.
7. Custom exception for invalid employee data.
8. SLF4J logging.
9. Consistent indentation and formatting.
10. Tests for valid and invalid inputs.

## Run tests and generate coverage

```powershell
mvn clean verify
```

## JaCoCo HTML report

Open:

target/site/jacoco/index.html

## JaCoCo XML report

target/site/jacoco/jacoco.xml

## Important

Coverage measures which code was executed during tests. It does not prove that the code is correct or that all possible defects have been found.