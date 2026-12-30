# Assignment 10 - Design and Refactoring Report

## 1. Single Responsibility Violation

### Before Refactoring

A hypothetical StudentManager class performed:
1. Student field validation.
2. Student database insertion.
3. Welcome email sending.

This violates the Single Responsibility Principle because validation rules, persistence logic, and email delivery can change independently.

### After Refactoring

- StudentValidator handles validation.
- StudentRepository handles persistence.
- EmailSender handles notification.
- StudentRegistrationService coordinates registration.

The service uses constructor injection and abstractions.

## 2. Strategy Pattern

The DiscountStrategy interface defines a common discount algorithm.

Two implementations:
- RegularDiscountStrategy: 5%.
- PremiumDiscountStrategy: 15%.

DiscountService uses constructor injection and depends on the interface rather than a concrete implementation.

## 3. Constructor Injection

Constructor injection makes dependencies explicit and supports loose coupling and easier testing.

## 4. Pattern Use Cases

| Pattern | Appropriate use case |
|---|---|
| Factory | Create notification implementations based on type |
| Adapter | Connect a legacy SMS provider to a standard interface |
| Repository | Separate persistence operations from business logic |
| Builder | Construct a report with required and optional properties |

## 5. Why Not Introduce Patterns Everywhere?

Design patterns solve particular design problems. Introducing a pattern without a real need can:

- Add unnecessary interfaces and classes.
- Increase the number of files developers must understand.
- Make simple logic harder to follow.
- Add unnecessary indirection.
- Increase maintenance and testing effort.
- Make the design more complicated than the original requirement.

A pattern should be introduced when it solves a real problem, such as changing algorithms, isolating integrations, or separating responsibilities.

## Conclusion

The refactoring improves separation of concerns and makes implementations easier to replace and test. Patterns should be selected based on actual design requirements rather than used only to increase the number of patterns in a project.
