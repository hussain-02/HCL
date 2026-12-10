
package com.hcl.assessment.service;

import com.hcl.assessment.model.Student;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.*;
import java.util.stream.Collectors;

public class StudentService {

    // Exercise 04: Supplier
    private final Supplier<List<Student>> studentSupplier = () ->
            List.of(
                    new Student(101, "Arun", 85),
                    new Student(102, "Bala", 67),
                    new Student(103, "Charan", 92),
                    new Student(104, "David", 48),
                    new Student(105, "Ethan", 76)
            );

    public List<Student> getStudents() {
        return studentSupplier.get();
    }

    // Exercise 01: Predicate
    public List<Student> getTopPerformers(List<Student> students) {

        Predicate<Student> condition =
                student -> student.mark() >= 75;

        return students.stream()
                .filter(condition)
                .toList();
    }

    // Exercise 02: Function
    public List<String> getUppercaseNames(List<Student> students) {

        Function<Student, String> converter =
                student -> student.name().toUpperCase();

        return students.stream()
                .map(converter)
                .toList();
    }

    // Exercise 03: Consumer
    public void displayStudents(List<Student> students) {

        Consumer<Student> display =
                System.out::println;

        students.forEach(display);
    }

    // Exercise 05: Comparator and Method Reference
    public List<Student> sortByMarks(List<Student> students) {

        return students.stream()
                .sorted(
                        Comparator.comparingInt(Student::mark)
                                .reversed()
                )
                .toList();
    }

    // Exercise 06: Stream API
    public double calculateAverage(List<Student> students) {

        return students.stream()
                .mapToInt(Student::mark)
                .average()
                .orElse(0.0);
    }

    public int getHighestMark(List<Student> students) {

        return students.stream()
                .mapToInt(Student::mark)
                .max()
                .orElse(0);
    }

    public int getLowestMark(List<Student> students) {

        return students.stream()
                .mapToInt(Student::mark)
                .min()
                .orElse(0);
    }

    // Exercise 07: Optional
    public Optional<Student> findStudentById(
            List<Student> students, int id) {

        return students.stream()
                .filter(student -> student.id() == id)
                .findFirst();
    }
}
