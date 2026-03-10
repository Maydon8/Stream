import java.util.ArrayList;
import java.util.List;

public class task11 {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(List.of(
                new Student("Mansur", "SE", 3.7),
                new Student("Bob", "SE", 3.0),
                new Student("Sam", "Math", 3.2),
                new Student("Maria", "Design", 2.8),
                new Student("Alex", "Design", 3.1),
                new Student("Max", "Design", 3.87),
                new Student("Richard", "Design", 3.9),
                new Student("Nicole", "Design", 3.57))
        );
        long top = students.stream()
                .filter(student -> student.gpa > 3.5)
                .count();
        System.out.println("Students with gpa>3.5 "+top);
    }
}
