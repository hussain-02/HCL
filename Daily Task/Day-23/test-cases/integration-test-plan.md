\# Day 23 – Integration Test Plan



| Test ID | Scenario | Expected Result |

|---|---|---|

| IT01 | Application context loads | Success |

| IT02 | Valid GET request | 200 |

| IT03 | Missing resource | 404 |

| IT04 | Valid POST request | 201 |

| IT05 | Invalid request | 400 |

| IT06 | Database persistence | Record saved |



\## Execution



mvn clean test



\## Verification

\- Inspect test results.

\- Inspect failure stack traces.

\- Verify response status codes.

\- Verify persisted database data.



\## Completion

All applicable integration tests should pass.

