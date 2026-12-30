# Day 36 - Backend Checkpoint

## Objective
Build a Spring Boot REST API with JWT authentication,
request validation and JPA persistence.

## Technologies
- Java 21
- Spring Boot 3.4.5
- Spring Security
- JWT / JJWT
- Spring Data JPA
- H2 Database
- Jakarta Validation
- Maven

## Run
mvn clean spring-boot:run

Application: http://localhost:8086

## API endpoints

### Register
POST /api/auth/register

{
  "username": "hussain",
  "password": "secret123"
}

### Login
POST /api/auth/login

{
  "username": "hussain",
  "password": "secret123"
}

### Create employee
POST /api/employees

Authorization: Bearer YOUR_TOKEN

{
  "name": "Arun Kumar",
  "email": "arun@example.com",
  "department": "IT"
}

### Get employees
GET /api/employees

Authorization: Bearer YOUR_TOKEN

### Get employee by ID
GET /api/employees/1

Authorization: Bearer YOUR_TOKEN

## H2 database
URL: http://localhost:8086/h2-console
JDBC URL: jdbc:h2:mem:day36db
Username: sa
Password: blank

## Security note
The JWT secret is for local practice only.
Use a securely managed secret in production.