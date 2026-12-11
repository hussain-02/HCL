
package com.hcl.studentanalytics;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class Main {

    public static void main(String[] args) {

        StudentService service = new StudentService();

        // 10 student records
        List<Student> initialStudents = List.of(

            new Student(101, "Arun", "ECE", 5, 85, 90, 88),
            new Student(102, "Rahul", "CSE", 5, 78, 82, 80),
            new Student(103, "Priya", "ECE", 5, 95, 92, 98),
            new Student(104, "Karthik", "EEE", 5, 65, 70, 68),
            new Student(105, "Divya", "CSE", 5, 88, 91, 85),
            new Student(106, "Vijay", "MECH", 5, 72, 75, 70),
            new Student(107, "Sneha", "ECE", 5, 90, 94, 92),
            new Student(108, "Ajay", "EEE", 5, 80, 85, 82),
            new Student(109, "Meena", "CSE", 5, 60, 65, 70),
            new Student(110, "Sanjay", "MECH", 5, 92, 89, 95)
        );

        initialStudents.forEach(service::addStudent);

        // Display all
        System.out.println("\n========== ALL STUDENTS ==========");
        service.displayAllStudents();

        // Filter
        System.out.println("\n========== HIGH PERFORMERS ==========");
        service.getHighPerformers()
            .forEach(System.out::println);

        // Average
        System.out.printf(
            "\nAverage Percentage: %.2f%%%n",
            service.calculateAveragePercentage());

        // Topper
        System.out.println("\n========== TOPPER ==========");

        service.findTopper().ifPresentOrElse(
            System.out::println,
            () -> System.out.println("No records found")
        );

        // Sorting
        System.out.println("\n========== SORTED STUDENTS ==========");

        service.sortByMarks()
            .forEach(System.out::println);

        // Optional
        System.out.println("\n========== SEARCH STUDENT ==========");

        service.findStudentById(103).ifPresentOrElse(
            System.out::println,
            () -> System.out.println("Student not found")
        );

        service.findStudentById(999).ifPresentOrElse(
            System.out::println,
            () -> System.out.println("Student ID 999 unavailable")
        );

        // Department report
        System.out.println("\n========== DEPARTMENT REPORT ==========");

        service.departmentReport();

        // Asynchronous report
        System.out.println("\nGenerating asynchronous report...");

        CompletableFuture<String> future =
            PerformanceReport.generateReport(service);

        try {
            System.out.println(future.join());
        } catch (RuntimeException exception) {
            System.err.println(
                "Report generation failed: " + exception.getMessage());
        }
    }
}
