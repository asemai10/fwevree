import java.util.*;
import java.util.stream.Collectors;
 class dublic {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3, 6, 2, 24, 6, 2, 17, 79, 3);
        List<Integer> uniqueNumbers = numbers.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Unique numbers: " + uniqueNumbers);
    }
}