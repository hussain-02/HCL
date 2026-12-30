# Day 37 - Structured Logging and Monitoring

## Objective
Understand SLF4J, Logback, logging levels, appenders,
safe logging practices and Spring Boot Actuator.

## Technologies
- Java 21
- Spring Boot 3.4.5
- SLF4J
- Logback
- Spring Boot Actuator
- Micrometer
- Maven

## Run

mvn clean spring-boot:run

Application URL:
http://localhost:8087

## API endpoints

GET /api/monitoring/status
GET /api/monitoring/warning
GET /api/monitoring/error

## Actuator endpoints

GET /actuator/health
GET /actuator/info
GET /actuator/metrics
GET /actuator/metrics/hcl.day37.requests

## Log files

logs/day37-application.log

Archived files:
logs/archive/

## Safe logging rules

Never log passwords, JWT tokens, authorization headers,
bank details, personal contact details or other PII.

Log operation names, event types, outcomes and safe
technical identifiers where appropriate.