import java.util.*;
import java.util.stream.Collectors;

public class task7 {
    public static void main(String[] args) {
        List<String> strings = new ArrayList<>(Arrays.asList("Maria", "Bob", "clock", "java"));
        String noComma = strings.stream()
                .collect(Collectors.joining(""));
        System.out.println(noComma);
    }
}
