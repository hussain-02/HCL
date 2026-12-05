
package com.hcl.student;

public class GradeCalculator {

    public String calculateGrade(int marks) {

        if (marks < 0 || marks > 100) {
            return "Invalid Marks";
        }

        if (marks > 50) {
            return "PASS";
        }

        return "FAIL";
    }
}
