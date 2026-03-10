import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Collectors;


public class task8 {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(List.of(
                new Student("Mansur", "SE", 3.7),
                new Student("Bob", "SE", 3.0),
                new Student("Sam", "Math", 3.2),
                new Student("Maria", "Design", 3.9))
        );

        Map<String, List<Student>> groups= students.stream()
                .collect(Collectors.groupingBy(Student :: getField));
        System.out.println(groups);
    }
}
