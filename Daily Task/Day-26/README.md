# HCL Day 26 — RESTful API Development

Date: 15 December 2026

## Topics
1. REST controllers
2. Request mapping
3. Request and response DTOs
4. Path variables
5. Query parameters
6. Content negotiation
7. ResponseEntity and HTTP status codes

## Project
Bus Booking REST API using Spring Boot.

## Technology
- Java 21
- Spring Boot 3.4.0
- Spring Web
- Maven
- Postman

## Implemented Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/bookings | Get all bookings |
| GET | /api/bookings/{id} | Get booking by ID |
| GET | /api/bookings/search?source=Coimbatore | Search by source |
| POST | /api/bookings | Create booking |
| PUT | /api/bookings/{id} | Update booking |
| DELETE | /api/bookings/{id} | Delete booking |

## Architecture

Controller -> Service -> In-memory collection

Request DTO receives client data.
Response DTO sends selected data to the client.
GlobalExceptionHandler handles missing booking errors.

## Learning Outcomes

- Created REST endpoints using Spring MVC.
- Used @RestController and request mapping annotations.
- Used @RequestBody, @PathVariable and @RequestParam.
- Separated request and response DTOs.
- Used ResponseEntity for HTTP responses.
- Configured JSON content negotiation.

## Important Note

This is a learning implementation using an in-memory ConcurrentHashMap.
Data is not persistent and is lost when the application restarts.