
package com.hcl.studentanalytics;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StudentService {

    private final List<Student> students = new ArrayList<>();

    // Add student
    public void addStudent(Student student) {

        Objects.requireNonNull(student);

        boolean exists = students.stream()
            .anyMatch(s ->
                s.getStudentId() == student.getStudentId());

        if (exists) {
            throw new IllegalArgumentException(
                "Duplicate student ID");
        }

        students.add(student);
    }

    // Display all students
    public void displayAllStudents() {
        students.forEach(System.out::println);
    }

    // Immutable snapshot
    public List<Student> getAllStudents() {
        return List.copyOf(students);
    }

    // Filter students above 75%
    public List<Student> getHighPerformers() {

        Predicate<Student> highScore =
            student -> student.getPercentage() > 75;

        return students.stream()
            .filter(highScore)
            .toList();
    }

    // Calculate average percentage
    public double calculateAveragePercentage() {

        return students.stream()
            .mapToDouble(Student::getPercentage)
            .average()
            .orElse(0.0);
    }

    // Find topper
    public Optional<Student> findTopper() {

        return students.stream()
            .max(Comparator.comparingDouble(
                Student::getTotalMarks));
    }

    // Find student using ID
    public Optional<Student> findStudentById(int id) {

        return students.stream()
            .filter(s -> s.getStudentId() == id)
            .findFirst();
    }

    // Sort students by total marks
    public List<Student> sortByMarks() {

        return students.stream()
            .sorted(
                Comparator.comparingDouble(
                    Student::getTotalMarks
                ).reversed()
            )
            .toList();
    }

    // Group students by department
    public Map<String, List<Student>> groupByDepartment() {

        return students.stream()
            .collect(Collectors.collectingAndThen(
                Collectors.groupingBy(Student::getDepartment),
                Map::copyOf
            ));
    }

    // Department-wise performance report
    public void departmentReport() {

        Map<String, List<Student>> departments =
            groupByDepartment();

        departments.forEach((department, records) -> {

            double average = records.stream()
                .mapToDouble(Student::getPercentage)
                .average()
                .orElse(0.0);

            long highPerformers = records.stream()
                .filter(s -> s.getPercentage() > 75)
                .count();

            System.out.println("\nDepartment: " + department);
            System.out.println("Total Students: " + records.size());

            System.out.printf(
                "Average Percentage: %.2f%%%n", average);

            System.out.println(
                "Students above 75%: " + highPerformers);
        });
    }
}
