import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        List<String> strings = new ArrayList<>(Arrays.asList("Maria", "Bob", "clock", "java"));
        String letter = scan.next();
        List<String> startLetter = strings.stream()
                .filter(n -> n.startsWith(letter))
                .toList();
        System.out.println(startLetter.toArray().length);
    }
}
