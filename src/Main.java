import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main{
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(6, 2, 4, 9, 8, 3, 1));
        numbers.stream()
                .forEach(System.out::print);

        numbers.stream()
                .forEach(n-> System.out.println(n+" is a number"));

        int sum = numbers.stream()
                .mapToInt(n->(int)n)
                .sum();
        System.out.println(sum);

        double average = numbers.stream()
                .mapToInt(n->(int)n)
                .average()
                .getAsDouble();
        System.out.println(average);

        List<Integer> numbers1 = Arrays.asList(4, 6, 2, 6, 3, 8, 4, 1, 0);
        List<Integer> sorted = numbers1.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(sorted);

    }
}