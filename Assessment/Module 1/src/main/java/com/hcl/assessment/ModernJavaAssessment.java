
package com.hcl.assessment;

import com.hcl.assessment.model.Student;
import com.hcl.assessment.service.StudentService;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class ModernJavaAssessment {

    public static void main(String[] args) {

        StudentService service = new StudentService();

        // Exercise 04: Supplier
        var students = service.getStudents();

        System.out.println("""
                ==========================================
                    MODERN JAVA ASSESSMENT
                    Student Marks Processing System
                ==========================================
                """);

        // Exercise 01: Predicate
        System.out.println("\n1. STUDENTS SCORING 75 OR ABOVE");

        service.getTopPerformers(students)
                .forEach(System.out::println);

        // Exercise 02: Function
        System.out.println("\n2. STUDENT NAMES IN UPPERCASE");

        service.getUppercaseNames(students)
                .forEach(System.out::println);

        // Exercise 03: Consumer
        System.out.println("\n3. DISPLAY ALL STUDENTS");

        service.displayStudents(students);

        // Exercise 05: Comparator
        System.out.println("\n4. SORT STUDENTS BY MARKS");

        service.sortByMarks(students)
                .forEach(System.out::println);

        // Exercise 06: Stream API
        System.out.println("\n5. MARKS STATISTICS");

        System.out.println("Average: "
                + service.calculateAverage(students));

        System.out.println("Highest: "
                + service.getHighestMark(students));

        System.out.println("Lowest: "
                + service.getLowestMark(students));

        // Exercise 07: Optional
        System.out.println("\n6. SEARCH STUDENT BY ID");

        Optional<Student> result =
                service.findStudentById(students, 103);

        result.ifPresentOrElse(
                student -> System.out.println("Found: " + student),
                () -> System.out.println("Student not found")
        );

        // Exercise 08: Date-Time API
        System.out.println("\n7. EXAMINATION DATE");

        LocalDate today = LocalDate.now();
        LocalDate examDate = today.plusDays(30);

        long remainingDays =
                ChronoUnit.DAYS.between(today, examDate);

        System.out.println("Today: " + today);
        System.out.println("Exam date: " + examDate);
        System.out.println("Days remaining: " + remainingDays);

        // Exercise 10: CompletableFuture
        System.out.println("\n8. ASYNCHRONOUS PROCESSING");

        CompletableFuture<Void> future =
                CompletableFuture.supplyAsync(service::getStudents)
                        .thenApply(service::getTopPerformers)
                        .thenAccept(passedStudents -> {

                            System.out.println(
                                    "Asynchronous processing completed");

                            passedStudents.forEach(System.out::println);
                        });

        future.join();

        // Additional concept: Switch expression
        System.out.println("\n9. GRADE CLASSIFICATION");

        students.forEach(student ->
                System.out.println(
                        student.name() + " : " + student.getGrade()
                )
        );

        System.out.println("""
                
                ==========================================
                    ASSESSMENT COMPLETED SUCCESSFULLY
                ==========================================
                """);
    }
}
