# AI Integration — Test Case Generation and Review

## Objective

Learn to generate test cases using an AI coding assistant and critically review their correctness.

## Reference class

EmployeeService from Day 34.

## Prompt to use with GitHub Copilot

Review EmployeeService.java and generate JUnit 5 test cases using Mockito where dependencies exist.

Requirements:

1. Test successful employee registration.
2. Test null employee.
3. Test null employee name.
4. Test blank employee name.
5. Test minimum valid age.
6. Test maximum valid age.
7. Test age below the allowed range.
8. Test age above the allowed range.
9. Test whitespace trimming.
10. Use meaningful test names.
11. Use correct assertions.
12. Avoid unnecessary mocks.
13. Do not invent dependencies that do not exist in the source code.
14. Explain why each test is necessary.

## Critical review checklist

### Test correctness

- Does the test reflect actual business requirements?
- Does it verify the expected result?
- Does it test both success and failure paths?
- Does it cover boundary conditions?
- Does it test meaningful behaviour instead of implementation details?

### Mockito review

- Is the dependency actually required?
- Is the mocked class the correct dependency?
- Is the stubbing consistent with the actual method signature?
- Does the test verify the intended interaction?
- Is verify() used only when interaction verification is meaningful?
- Is the mock hiding a defect that an integration test would expose?

## Example of a bad AI-generated test

```java
@Test
void shouldRegisterEmployee() {

    EmployeeService service = new EmployeeService();

    Employee employee = new Employee("Hussain", 25);

    service.registerEmployee(employee);

    assertTrue(true);
}
```

Problem:

The assertion always passes. It does not verify the actual result.

## Improved test

```java
@Test
void shouldRegisterValidEmployee() {

    EmployeeService service = new EmployeeService();

    Employee employee = new Employee("Hussain", 25);

    String result = service.registerEmployee(employee);

    assertEquals(
        "Employee registered successfully: Hussain",
        result
    );
}
```

## Incorrect Mockito example

```java
when(employeeService.registerEmployee(employee))
        .thenReturn("Success");
```

Problem:

This stubs the method being tested rather than testing its real behaviour. It can produce a misleading test.

## Correct Mockito principle

Mock external dependencies such as repositories or external clients when appropriate. Do not mock the class whose real business logic you intend to test.

Example:

```java
@Mock
EmployeeRepository employeeRepository;

@InjectMocks
EmployeeService employeeService;
```

This pattern is appropriate only when EmployeeService actually has an EmployeeRepository dependency.

## Review conclusion

AI-generated tests are suggestions, not proof of correctness.

The developer must verify the test logic, expected values, boundary conditions, mock behaviour and assertions.