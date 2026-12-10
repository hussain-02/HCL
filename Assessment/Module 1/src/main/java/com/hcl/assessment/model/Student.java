
package com.hcl.assessment.model;

// Exercise 09: Java Record
public record Student(int id, String name, int mark) {

    public Student {
        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Student ID must be positive");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Student name cannot be empty");
        }

        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException(
                    "Mark must be between 0 and 100");
        }
    }

    // Switch expression
    public String getGrade() {
        return switch (mark / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            case 5 -> "E";
            default -> "F";
        };
    }
}
