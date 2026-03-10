import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class task2 {
    public static void main(String[] args) {
        List<String> strings = new ArrayList<>(Arrays.asList("Maria", "Bob", "clock", "java"));
        List<String> upperCase = strings.stream()
                .map(n->n.toUpperCase())
                .toList();
        System.out.println(strings+", "+upperCase);
    }
}
