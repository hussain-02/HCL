
package com.hcl.debugging;

import java.util.List;

public class AverageCalculator {

    public double calculateAverage(List<Integer> marks) {

        if (marks == null || marks.isEmpty()) {
            throw new IllegalArgumentException(
                "Marks list cannot be null or empty"
            );
        }

        int total = 0;

        for (Integer mark : marks) {

            if (mark == null || mark < 0 || mark > 100) {
                throw new IllegalArgumentException(
                    "Marks must be between 0 and 100"
                );
            }

            total += mark;
        }

        // INTENTIONAL LOGICAL DEFECT:
        // Integer division loses the decimal portion.
        return total / marks.size();
    }
}
