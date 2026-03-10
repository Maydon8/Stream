import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class task5 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 4, 2, 5, 3, 6));
        List<Integer> Max = numbers.stream()
                .max(Comparator.comparingInt(Integer::intValue))
                        .stream().toList();
        System.out.println(Max);
    }
}
