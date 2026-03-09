import java.util.*;
 class specific {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("pencil", "job", "alma", "akcha", "umbrella");
        long countA = words.stream()
                .filter(s -> s.startsWith("a"))
                .count();
        System.out.println("Strings starting with 'a': " + countA);
    }
}