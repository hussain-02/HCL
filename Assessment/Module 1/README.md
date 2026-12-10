# Module 1 – Modern Java (Java 8–21)

## Student Marks Processing System

### Objective
To demonstrate practical implementation of modern Java features through a student marks processing application.

### Technologies
- Java 21
- Apache Maven
- JUnit 5
- IntelliJ IDEA
- Stream API
- Functional Interfaces

### Practical Exercises
1. Predicate – Filter students based on marks.
2. Function – Transform student names.
3. Consumer – Display student records.
4. Supplier – Generate student records.
5. Comparator – Sort students by marks.
6. Stream API – Calculate marks statistics.
7. Optional – Search student records.
8. Date-Time API – Calculate examination dates.
9. Records – Create immutable student data models.
10. CompletableFuture – Process results asynchronously.

### Additional Concepts
- Lambda Expressions
- Method References
- Switch Expressions
- Text Blocks
- Local Variable Type Inference
- Unmodifiable Collections

### Project Structure
```text
Module 1/
├── pom.xml
├── README.md
├── ASSESSMENT-REPORT.md
└── src/
    ├── main/java/com/hcl/assessment/
    │   ├── ModernJavaAssessment.java
    │   ├── model/Student.java
    │   └── service/StudentService.java
    └── test/java/com/hcl/assessment/
        └── StudentServiceTest.java
```

### Execution
```bash
mvn clean compile
mvn test
mvn package
java -cp target/classes com.hcl.assessment.ModernJavaAssessment
```

### Expected Outcome
A functioning Java application that demonstrates student filtering, transformation, sorting, statistics, searching, date calculations and asynchronous processing.

### Learning Outcome
Gained practical experience with modern Java programming, functional interfaces, streams, immutable data models, asynchronous programming and automated testing.

### Verification
All six JUnit test cases should pass before submission.