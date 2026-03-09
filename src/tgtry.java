import java.util.*;
import java.util.stream.Collectors;

 class comma {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("fox", "bird", "bear");
        String joined = words.stream()
                .collect(Collectors.joining(", "));
        System.out.println("Joined: " + joined);
    }
}