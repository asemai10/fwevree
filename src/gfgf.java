import java.util.*;
import java.util.stream.Collectors;
 class order{
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(4, 6, 8, 5, 6, 5);
        List<Integer> sortedDesc = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println("Descending: " + sortedDesc);
    }
}