# Day 36 Assessment Report

## Assessment requirements

- [ ] Spring Boot REST API created
- [ ] User registration implemented
- [ ] BCrypt password hashing implemented
- [ ] Login generates JWT
- [ ] JWT authentication filter implemented
- [ ] Stateless security configured
- [ ] Request validation implemented
- [ ] JPA entities created
- [ ] Spring Data repositories created
- [ ] Employee data persisted in H2
- [ ] Protected API tested

## Test results

| Test | Expected | Actual |
|---|---|---|
| Register valid user | 201 Created | Pending |
| Register duplicate user | 409 Conflict | Pending |
| Valid login | 200 + JWT | Pending |
| Invalid login | 401 Unauthorized | Pending |
| Employee API without JWT | 401 Unauthorized | Pending |
| Employee API with JWT | 201 Created | Pending |
| Invalid email | 400 Bad Request | Pending |
| Retrieve employees | 200 OK | Pending |

Update actual results after testing.

## Scope
This is a compact assessment project.
Refresh tokens, role administration, automated tests,
and centralized exception handling are not included.