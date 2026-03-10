import java.util.ArrayList;
import java.util.List;

public class task9 {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(List.of(
                new Student("Mansur", "SE", 3.7),
                new Student("Bob", "SE", 3.0),
                new Student("Sam", "Math", 3.2),
                new Student("Maria", "Design", 3.9))
        );

        double avgGpa = students.stream()
                .mapToDouble(s -> s.gpa)
                .average()
                .orElse(0.0); // Default if list is empty

        System.out.println("Average GPA: " + avgGpa);

    }
}
