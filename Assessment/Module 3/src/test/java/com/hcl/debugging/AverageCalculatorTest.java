
package com.hcl.debugging;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AverageCalculatorTest {

    private final AverageCalculator calculator =
            new AverageCalculator();

    @Test
    void shouldCalculateAverageCorrectly() {

        List<Integer> marks = List.of(70, 75, 80, 77);

        double result = calculator.calculateAverage(marks);

        assertEquals(75.5, result, 0.001);
    }

    @Test
    void shouldHandleSingleMark() {

        double result =
                calculator.calculateAverage(List.of(90));

        assertEquals(90.0, result, 0.001);
    }

    @Test
    void shouldRejectEmptyList() {

        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculateAverage(List.of())
        );
    }

    @Test
    void shouldRejectInvalidMarks() {

        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculateAverage(List.of(80, 120))
        );
    }

    @Test
    void shouldRejectNullList() {

        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculateAverage(null)
        );
    }
}
