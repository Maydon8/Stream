import java.util.*;
import java.util.stream.*;

public class task6 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 4, 2, 5, 3, 6, 7, 3, 1, 6));
        Set<Integer> noDupl = numbers.stream()
                .collect(Collectors.toSet());
        System.out.println(noDupl);
    }
}
