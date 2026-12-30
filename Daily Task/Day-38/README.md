# Day 38 - SOLID Principles and Design Patterns

## Objective
Demonstrate SOLID principles and six design patterns
using a Spring Boot order management API.

## Technologies
- Java 21
- Spring Boot 3.4.5
- Spring Data JPA
- H2
- Maven

## Run
mvn clean compile
mvn spring-boot:run

Application: http://localhost:8089

## Create order
POST /api/orders

{
  "customerName": "Hussain",
  "amount": 1000,
  "discountType": "PREMIUM"
}

## Get orders
GET /api/orders

## Demonstrated patterns
- Repository: OrderRepository
- Factory: DiscountFactory
- Singleton: Spring-managed component beans
- Adapter: LegacyPaymentAdapter
- Strategy: DiscountStrategy implementations
- Builder: OrderResponse.Builder

## SOLID
- SRP: controller, service and repository have separate responsibilities.
- OCP: discount strategies can be extended.
- LSP: each discount implementation follows DiscountStrategy.
- ISP: PaymentPort exposes only the payment operation required here.
- DIP: OrderServiceImpl uses repository and payment abstractions.

## Scope
This is a learning demonstration, not a production payment system.
The legacy payment provider is simulated.