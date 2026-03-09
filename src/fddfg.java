import java.util.*;
class Student7 {
    String name;
    double gpa;
    Student7(String name, double gpa) { this.name = name; this.gpa = gpa; }
    double getGpa() { return gpa; }
}
 class greater {
    public static void main(String[] args) {
        List<Student7> students7 = Arrays.asList(
                new Student7("Amina", 4.8),
                new Student7("Samara", 3.2),
                new Student7("Akyl", 3.5),
                new Student7("Velina", 2.6)
        );
        long count = students7.stream()
                .filter(s -> s.getGpa() > 3.5)
                .count();
        System.out.println("Students with GPA > 3.5: " + count);
    }
}