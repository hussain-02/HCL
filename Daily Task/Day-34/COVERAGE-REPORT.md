# Day 34 — JaCoCo Coverage Report

## Execution command

```powershell
mvn clean verify
```

## Report location

HTML:

target/site/jacoco/index.html

XML:

target/site/jacoco/jacoco.xml

## Metrics

| Metric | Meaning | Actual result |
|---|---|---|
| Instructions | Executed bytecode instructions | Pending |
| Branches | Executed conditional branches | Pending |
| Lines | Executed executable source lines | Pending |
| Methods | Executed methods | Pending |
| Classes | Executed classes | Pending |

## Interpretation

- Missed: Code that was not executed by tests.
- Covered: Code that was executed by tests.
- Coverage percentage: Covered code divided by total measurable code.

## Test results

- Tests run: Pending
- Failures: Pending
- Errors: Pending
- Skipped: Pending
- Build status: Pending

## Coverage versus quality

High coverage does not guarantee that assertions are correct or that every business requirement has been tested.

## Improvement plan

1. Identify uncovered lines.
2. Identify uncovered branches.
3. Add meaningful test cases.
4. Verify expected results using assertions.
5. Run the report again.
6. Compare actual results.

Update this document with real values from the generated report. Do not invent percentages.