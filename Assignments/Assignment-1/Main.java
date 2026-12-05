
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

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

        System.out.println("===== TASK 1: ALL STUDENTS =====");

        students.forEach(System.out::println);

        Predicate<Student> pass = s -> s.marks() >= 50;

        Function<Student, String> display =
                s -> "ID: " + s.studentId()
                   + ", Name: " + s.name()
                   + ", Marks: " + s.marks();

        Consumer<String> print = System.out::println;

        System.out.println("\n===== TASK 2: PASSED STUDENTS =====");

        students.stream()
                .filter(pass)
                .map(display)
                .forEach(print);
    }
}
