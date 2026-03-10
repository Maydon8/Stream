import java.util.*;
import java.util.stream.Collectors;

public class filter {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> odds = numbers.stream()
                .filter(n->n%2==1)
                .collect(Collectors.toList());
        System.out.println(odds);

        List<Integer> squared = numbers.stream()
                .map(n->n*n)
                .collect(Collectors.toList());
        System.out.println(squared);

        List<Integer> evenSquared = numbers.stream()
                .filter(n->n%2==0)
                .map(n->n*n)
                .collect(Collectors.toList());
        System.out.println(evenSquared);

        List<String> names = Arrays.asList("Alice", "Michael", "Bob", "Richard");
        List<String> filteredNames = names.stream()
                .filter(n->n.startsWith("A"))
//                .map(n->n.toUpperCase())`
                .collect(Collectors.toList());
        System.out.println(filteredNames);
    }
}
