# SonarQube Guide

## 1. What is SonarQube?

SonarQube is a static code analysis platform. It analyses source code to identify potential bugs, security vulnerabilities, code smells, duplication and other maintainability issues.

Static analysis examines code without requiring the application to execute normally.

## 2. Important terms

### Bug

A coding issue that can cause incorrect or unexpected behaviour.

Example:

Using an unsafe condition that allows an invalid value to pass validation.

### Vulnerability

A security weakness that could expose the application or its data.

Example:

Hardcoding credentials or using unsafe cryptographic practices.

### Code smell

A maintainability problem that may not immediately break the application.

Examples:

- Duplicated code.
- Overly complex methods.
- Unused variables.
- Poor naming.
- Unnecessary complexity.

### Security hotspot

A piece of code requiring security review. A hotspot is not automatically a confirmed vulnerability.

## 3. Quality Profile

A quality profile defines the rules used to analyse a programming language.

It determines which rules are active and how code is evaluated.

## 4. Quality Gate

A quality gate evaluates whether a project meets configured quality conditions.

Typical conditions may involve:

- New code coverage.
- New code duplication.
- New bugs.
- New vulnerabilities.
- New code smells.

The exact conditions depend on the server configuration and edition.

## 5. How to scan a Maven project

1. Start SonarQube.
2. Open the local dashboard.
3. Generate a project token.
4. Store the token in a PowerShell environment variable.
5. Execute the Maven scanner command.
6. Open the project dashboard.
7. Inspect issues and quality gate results.

## 6. Important issue categories

### Bugs

Review the affected line and understand the possible runtime impact.

### Vulnerabilities

Review the security rule, data flow and suggested remediation.

### Code smells

Review maintainability recommendations and simplify code where appropriate.

### Security hotspots

Review the security-sensitive code and decide whether it is safe.

## 7. Recommended fixing process

1. Identify the issue.
2. Read its rule description.
3. Inspect the surrounding code.
4. Understand the actual cause.
5. Fix the underlying problem.
6. Run automated tests.
7. Rescan the project.
8. Compare results.

Do not blindly change code to remove warnings.

## 8. SonarQube versus JaCoCo

JaCoCo measures test coverage.

SonarQube analyses code quality and can display imported coverage information.

Coverage and code quality are different measurements.