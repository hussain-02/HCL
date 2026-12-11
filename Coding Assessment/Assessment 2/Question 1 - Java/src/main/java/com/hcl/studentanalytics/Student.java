
package com.hcl.studentanalytics;

public class Student {

    private final int studentId;
    private final String studentName;
    private final String department;
    private final int semester;

    private final double subject1;
    private final double subject2;
    private final double subject3;

    public Student(int studentId, String studentName,
                   String department, int semester,
                   double subject1, double subject2,
                   double subject3) {

        if (studentId <= 0 || semester <= 0) {
            throw new IllegalArgumentException(
                "Invalid student ID or semester");
        }

        if (studentName == null || studentName.isBlank()
                || department == null || department.isBlank()) {
            throw new IllegalArgumentException(
                "Student name and department are required");
        }

        if (!validMark(subject1) ||
            !validMark(subject2) ||
            !validMark(subject3)) {
            throw new IllegalArgumentException(
                "Marks must be between 0 and 100");
        }

        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.semester = semester;
        this.subject1 = subject1;
        this.subject2 = subject2;
        this.subject3 = subject3;
    }

    private boolean validMark(double mark) {
        return Double.isFinite(mark) && mark >= 0 && mark <= 100;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getSemester() {
        return semester;
    }

    public double getTotalMarks() {
        return subject1 + subject2 + subject3;
    }

    public double getPercentage() {
        return getTotalMarks() / 3.0;
    }

    @Override
    public String toString() {
        return String.format(
            "ID: %d | Name: %-12s | Department: %-5s | " +
            "Semester: %d | Total: %.2f/300 | Percentage: %.2f%%",
            studentId,
            studentName,
            department,
            semester,
            getTotalMarks(),
            getPercentage()
        );
    }
}
