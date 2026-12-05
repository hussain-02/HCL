
package com.hcl.student;

import org.apache.commons.lang3.StringUtils;

public class Main {

    public static void main(String[] args) {

        String studentName = "Mohammed";
        int marks = 85;

        if (StringUtils.isBlank(studentName)) {
            System.out.println("Student name is required");
            return;
        }

        GradeCalculator calculator = new GradeCalculator();

        String grade = calculator.calculateGrade(marks);

        System.out.println("Student Name : " + studentName);
        System.out.println("Student Marks: " + marks);
        System.out.println("Student Grade: " + grade);
    }
}
