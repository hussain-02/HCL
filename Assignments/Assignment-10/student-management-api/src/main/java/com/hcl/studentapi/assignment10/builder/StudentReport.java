package com.hcl.studentapi.assignment10.builder;

public class StudentReport {

    private final String studentName;
    private final String department;
    private final double percentage;
    private final String remarks;

    private StudentReport(Builder builder) {
        this.studentName = builder.studentName;
        this.department = builder.department;
        this.percentage = builder.percentage;
        this.remarks = builder.remarks;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public double getPercentage() {
        return percentage;
    }

    public String getRemarks() {
        return remarks;
    }

    public static class Builder {

        private final String studentName;
        private final String department;

        private double percentage;
        private String remarks = "No remarks";

        public Builder(String studentName, String department) {
            this.studentName = studentName;
            this.department = department;
        }

        public Builder percentage(double percentage) {
            if (percentage < 0 || percentage > 100) {
                throw new IllegalArgumentException(
                        "Percentage must be between 0 and 100"
                );
            }

            this.percentage = percentage;
            return this;
        }

        public Builder remarks(String remarks) {
            this.remarks = remarks;
            return this;
        }

        public StudentReport build() {
            if (studentName == null || studentName.isBlank()) {
                throw new IllegalArgumentException("Student name is required");
            }

            if (department == null || department.isBlank()) {
                throw new IllegalArgumentException("Department is required");
            }

            return new StudentReport(this);
        }
    }
}
