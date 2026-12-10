
package com.hcl.debugging;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        AverageCalculator calculator = new AverageCalculator();

        List<Integer> marks = List.of(70, 75, 80, 77);

        double average = calculator.calculateAverage(marks);

        System.out.println("Student Marks Analyzer");
        System.out.println("----------------------");
        System.out.println("Marks: " + marks);
        System.out.println("Average: " + average);
    }
}
