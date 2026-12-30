# Java Coding Standards

## 1. Class naming

Use PascalCase.

Correct:
- EmployeeService
- InvalidEmployeeException
- EmployeeServiceTest

Incorrect:
- employeeService
- employee_service
- EMPLOYEESERVICE

## 2. Method and variable naming

Use camelCase.

Correct:
- registerEmployee()
- validateEmployee()
- employeeName

Incorrect:
- RegisterEmployee()
- validate_employee()
- EmployeeName

## 3. Constants

Use UPPER_SNAKE_CASE.

Example:

private static final int MINIMUM_EMPLOYEE_AGE = 18;

Avoid unexplained values repeated throughout business logic.

## 4. Package conventions

Use lowercase package names.

Example:

com.hcl.day34.service

## 5. Separation of concerns

- Model represents data.
- Service contains business logic.
- Exception represents application errors.
- Test verifies behavior.

Avoid putting all logic inside one class.

## 6. Exception handling

- Use meaningful exception names.
- Include useful error messages.
- Do not silently ignore exceptions.
- Avoid catching Exception without a clear reason.
- Do not use exceptions for ordinary control flow.

## 7. Logging

Use SLF4J instead of System.out.println in application code.

- ERROR: operation failed and needs attention.
- WARN: unexpected or invalid situation.
- INFO: important application events.
- DEBUG: detailed diagnostic information.
- TRACE: very detailed execution information.

Do not log passwords, access tokens, or confidential information.

## 8. Readability

- Use meaningful method names.
- Keep methods focused.
- Avoid unnecessary nesting.
- Remove duplicated logic.
- Keep formatting consistent.
- Avoid comments that merely repeat the code.

## 9. Defensive coding

Validate inputs before processing them.

Check null values, blank strings, and invalid ranges where relevant.

## 10. Review checklist

Before submitting code, ask:

- Is the name meaningful?
- Does the class have one clear responsibility?
- Are constants named?
- Are errors handled consistently?
- Are logs useful?
- Can the method be tested independently?