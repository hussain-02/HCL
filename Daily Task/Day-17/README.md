\# Day 17 — Java 9–21 Features



\## Objective

Understand modern Java language features and use them to write concise, maintainable and type-safe applications.



\## Topics Covered

\- Records

\- Sealed classes and interfaces

\- Text blocks

\- Switch expressions

\- Local variable type inference (`var`)

\- Pattern matching with instanceof

\- Pattern matching with switch

\- Immutable collections

\- Modern String methods:

&#x20; - isBlank()

&#x20; - strip()

&#x20; - lines()

&#x20; - repeat()



\## Practical Implementation

\*\*Shape \& Invoice Lab\*\*



\### Shape Module

\- Circle and Rectangle records

\- Sealed Shape interface

\- Area calculation using pattern matching with switch

\- Shape identification using instanceof



\### Invoice Module

\- Invoice record

\- Sealed PaymentStatus interface

\- Paid, Pending and Overdue status types

\- Payment status processing using switch expressions

\- Tax calculation

\- Invoice report using text blocks



\### Collections and String Module

\- Immutable List

\- Immutable Set

\- Immutable Map

\- String validation and formatting



\## Project Structure



```text

Day-17/

├── pom.xml

├── README.md

├── AI-USAGE.md

└── src/

&#x20;   └── main/

&#x20;       └── java/

&#x20;           └── com/hussain/bus/

&#x20;               ├── BusReservationApp.java

&#x20;               ├── model/

&#x20;               │   ├── Shape.java

&#x20;               │   ├── Circle.java

&#x20;               │   ├── Rectangle.java

&#x20;               │   ├── PaymentStatus.java

&#x20;               │   ├── Paid.java

&#x20;               │   ├── Pending.java

&#x20;               │   ├── Overdue.java

&#x20;               │   └── Invoice.java

&#x20;               └── service/

&#x20;                   ├── ShapeCalculator.java

&#x20;                   ├── InvoiceService.java

&#x20;                   └── CollectionPractice.java

```



\## Build and Execute



```powershell

mvn clean compile

mvn clean package

java -cp target\\classes com.hussain.bus.BusReservationApp

java -cp target\\classes com.hussain.bus.service.CollectionPractice

```



\## Bus Reservation System Integration

\- Represent DTOs using records where suitable.

\- Use sealed interfaces for restricted domain hierarchies.

\- Use switch expressions for status handling.

\- Use immutable collections for fixed configuration data.

\- Use text blocks for readable SQL and multiline reports.



\## Key Learning

Modern Java features reduce boilerplate, improve type safety and make application code easier to maintain.



\## Completion Checklist

\- \[ ] Records

\- \[ ] Sealed interfaces

\- \[ ] Switch expressions

\- \[ ] Pattern matching

\- \[ ] Text blocks

\- \[ ] var

\- \[ ] Immutable collections

\- \[ ] String methods

\- \[ ] Shape \& Invoice Lab

\- \[ ] Additional exercises

\- \[ ] Maven build successful

\- \[ ] Application execution verified

\- \[ ] Git commit and merge completed



