
package com.hcl.student;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GradeCalculatorTest {

    private final GradeCalculator calculator = new GradeCalculator();

    @Test
    void shouldPassWhenMarksAreAbove50() {
        assertEquals("PASS", calculator.calculateGrade(75));
    }

    @Test
    void shouldPassWhenMarksAreExactly50() {
        assertEquals("PASS", calculator.calculateGrade(50));
    }

    @Test
    void shouldFailWhenMarksAreBelow50() {
        assertEquals("FAIL", calculator.calculateGrade(49));
    }

    @Test
    void shouldRejectNegativeMarks() {
        assertEquals("Invalid Marks", calculator.calculateGrade(-1));
    }

    @Test
    void shouldRejectMarksAbove100() {
        assertEquals("Invalid Marks", calculator.calculateGrade(101));
    }
}
