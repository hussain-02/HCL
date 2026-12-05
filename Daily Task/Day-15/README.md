# Day 15 — Optional & Date/Time API

## Objective
Learn Java Optional and the modern Date/Time API to handle missing values and date/time calculations safely.

## Topics Covered
- Optional: `of()`, `ofNullable()`, `empty()`
- Optional transformations: `map()` and `flatMap()`
- Fallback handling: `orElse()`, `orElseGet()`, `orElseThrow()`
- `LocalDate`, `LocalDateTime`, `ZonedDateTime`, `Instant`
- `Period` and `Duration`
- `DateTimeFormatter`
- IST and UTC conversion
- Avoiding null return values

## Practical Implementation
**Subscription Calculator**

Features:
- Calculate subscription expiry date.
- Calculate remaining days.
- Calculate grace period end date.
- Check active subscription status.
- Check grace period status.
- Format dates.
- Search subscriptions using `Optional`.

## Project Structure
```text
Day-15/
├── pom.xml
├── README.md
├── AI-USAGE.md
└── src/
    └── main/
        └── java/
            └── com/hussain/bus/
                ├── BusReservationApp.java
                ├── model/Subscription.java
                └── service/
                    ├── SubscriptionCalculator.java
                    └── SubscriptionRepository.java
```

## Bus Reservation System Integration
- Use `Optional<Booking>` for booking lookup results.
- Avoid returning null from lookup methods.
- Use `LocalDate` for journey dates.
- Use `LocalDateTime` or `Instant` for booking timestamps.

## Build and Run
```powershell
mvn clean compile
mvn clean package
java -cp target\classes com.hussain.bus.BusReservationApp
```

## Completion Checklist
- [ ] Understand Optional and its methods.
- [ ] Understand map() and flatMap().
- [ ] Understand orElse() and orElseGet().
- [ ] Implement Subscription model.
- [ ] Implement SubscriptionCalculator.
- [ ] Implement Optional-based repository.
- [ ] Verify expiry and grace-period calculations.
- [ ] Practice all 12 exercises.
- [ ] Prepare interview questions.
- [ ] Update AI-USAGE.md.
- [ ] Build and run successfully.
- [ ] Integrate Optional and java.time into the main project where appropriate.

## Key Learning
Optional makes potentially missing return values explicit. The java.time API provides safer and clearer date/time handling than legacy date classes.
