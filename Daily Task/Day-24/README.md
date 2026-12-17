\# HCL Java Full Stack Training — Day 24



\## Backend Testing \& Code Quality



\*\*Date:\*\* 24 December 2026



\## Topics

1\. Coding Standards

2\. Code Coverage using JaCoCo



\## Learning objectives

\- Apply Java coding conventions.

\- Follow standard naming practices.

\- Organize Spring Boot packages and layers.

\- Apply consistent exception-handling patterns.

\- Understand logging practices.

\- Configure JaCoCo with Maven.

\- Generate and interpret code coverage reports.

\- Understand coverage versus test quality.



\## Practical tasks

1\. Review coding standards in the Bus Reservation project.

2\. Identify and improve naming and structure issues.

3\. Add JaCoCo to the relevant Maven module.

4\. Execute automated tests.

5\. Generate the JaCoCo HTML report.

6\. Identify uncovered methods and branches.

7\. Add meaningful tests for uncovered behavior.

8\. Record actual coverage results.



\## Project structure



```text

Day-24/

├── README.md

├── AI-USAGE.md

├── notes/

│   ├── coding-standards.md

│   └── jacoco-coverage.md

├── reports/

│   └── coverage-results.md

└── examples/

```



\## Verification



```powershell

mvn clean verify

```



Expected report location:



```text

target/site/jacoco/index.html

```



\## Submission checklist

\- \[ ] Coding standards notes

\- \[ ] JaCoCo configuration

\- \[ ] Successful test execution

\- \[ ] Coverage report generated

\- \[ ] Coverage results documented

\- \[ ] Meaningful additional tests

\- \[ ] AI usage documented



\## Key learning

Code coverage tells us how much code tests execute. Good test quality depends on whether those tests verify the expected behavior.

