
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.DoubleSummaryStatistics;

record Student(int studentId, String name, int marks) {}

public class Main {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Aarav", 85));
        students.add(new Student(102, "Diya", 45));
        students.add(new Student(103, "Kavin", 78));
        students.add(new Student(104, "Meera", 32));
        students.add(new Student(105, "Rahul", 95));
        students.add(new Student(106, "Sneha", 50));
        students.add(new Student(107, "Vikram", 49));
        students.add(new Student(108, "Ananya", 90));
        students.add(new Student(109, "Arjun", 84));
        students.add(new Student(110, "Nisha", 67));

        long passedCount = students.stream()
                .filter(s -> s.marks() >= 50)
                .count();

        DoubleSummaryStatistics statistics = students.stream()
                .mapToDouble(Student::marks)
                .summaryStatistics();

        int highestMark = statistics.getMax();
        double averageMark = statistics.getAverage();

        System.out.println("===== STUDENT STATISTICS =====");
        System.out.println("Total Students : " + students.size());
        System.out.println("Passed Students: " + passedCount);
        System.out.println("Highest Mark   : " + highestMark);
        System.out.printf("Average Mark   : %.2f%n", averageMark);

        Optional<Student> searchResult = students.stream()
                .filter(s -> s.studentId() == 105)
                .findFirst();

        System.out.println("\n===== STUDENT SEARCH =====");

        searchResult.ifPresentOrElse(
                s -> System.out.println("Student Found: " + s),
                () -> System.out.println("Student Not Found")
        );

        Optional<Student> missingStudent = students.stream()
                .filter(s -> s.studentId() == 999)
                .findFirst();

        missingStudent.ifPresentOrElse(
                s -> System.out.println("Student Found: " + s),
                () -> System.out.println("Student ID 999 not found")
        );

        System.out.println("\n===== STUDENT REPORT =====");

        for (Student student : students) {

            String grade = switch (student.marks()) {
                case 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100 -> "A";
                case 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85,
                     86, 87, 88, 89 -> "B";
                case 50, 51, 52, 53, 54, 55, 56, 57, 58, 59,
                     60, 61, 62, 63, 64, 65, 66, 67, 68, 69,
                     70, 71, 72, 73, 74 -> "C";
                default -> "F";
            };

            String report = """
                    Student ID : %d
                    Name       : %s
                    Marks      : %d
                    Grade      : %s
                    -------------------------
                    """.formatted(
                    student.studentId(),
                    student.name(),
                    student.marks(),
                    grade
            );

            System.out.print(report);
        }
    }
}
