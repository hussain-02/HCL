# Day 16 — Concurrency Essentials in Java

## Objective
Understand Java concurrency and asynchronous programming using Threads, ExecutorService, Callable, Future, and CompletableFuture.

## Topics Covered
- Threads and multithreading
- Concurrency vs parallelism
- Runnable vs Callable
- ExecutorService and thread pools
- Future and blocking get()
- CompletableFuture
- supplyAsync()
- thenApply()
- thenCombine()
- allOf()
- exceptionally()
- Exception handling in asynchronous tasks

## Practical Implementation
**Price Aggregator**

Simulates three external travel suppliers and retrieves their ticket prices.

### Implemented Features
- Sequential supplier execution
- Concurrent execution using ExecutorService
- Callable task submission
- Future result retrieval
- CompletableFuture asynchronous execution
- Combining supplier results
- Waiting for all tasks
- Handling supplier failures
- Comparing execution times

## Project Structure
```text
Day-16/
├── pom.xml
├── README.md
├── AI-USAGE.md
└── src/
    └── main/
        └── java/
            └── com/hussain/bus/
                ├── BusReservationApp.java
                ├── model/
                │   ├── SupplierRequest.java
                │   └── PriceQuote.java
                └── service/
                    ├── SupplierClient.java
                    ├── PriceAggregator.java
                    └── CompletableFuturePractice.java
```

## Build and Run

```powershell
mvn clean
mvn compile
mvn clean package

java -cp target\classes com.hussain.bus.BusReservationApp

java -cp target\classes com.hussain.bus.service.CompletableFuturePractice
```

## Bus Reservation System Application
Concurrency can be applied to independent operations such as:
- Seat availability checks
- Bus price retrieval
- Operator information retrieval
- Parallel notification processing

## Learning Outcome
Understood how to execute independent tasks concurrently, retrieve asynchronous results, combine operations, and handle failures using Java concurrency APIs.

## Completion Checklist
- [ ] Understand threads and concurrency
- [ ] Understand Runnable and Callable
- [ ] Implement ExecutorService
- [ ] Implement Future
- [ ] Implement CompletableFuture
- [ ] Practice thenApply and thenCombine
- [ ] Practice allOf and exceptionally
- [ ] Implement Price Aggregator
- [ ] Compare sequential and concurrent execution
- [ ] Test supplier failure handling
- [ ] Complete interview questions
- [ ] Update AI-USAGE.md
- [ ] Successfully compile and execute the application
