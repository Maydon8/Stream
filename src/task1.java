import java.util.*;
import java.lang.*;
import java.util.stream.Collectors;

public class task1 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6));
        List<Integer> even = numbers.stream()
                .filter(n->n%2==0)
                .toList();
        System.out.println(even);
    }
}
