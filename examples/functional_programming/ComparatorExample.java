package examples.functional_programming;
import java.util.Comparator;
import java.util.List;
import java.util.Arrays;
import java.util.Collections;

class Student {
    String name;
    int age;
    double grade;
    
    Student(String name, int age, double grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }
    
    @Override
    public String toString() {
        return name + " (Age: " + age + ", Grade: " + grade + ")";
    }
}

public class ComparatorExample {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Alice", 20, 85.5),
            new Student("Bob", 22, 78.0),
            new Student("Charlie", 19, 92.0),
            new Student("David", 21, 85.5)
        );
        
        // 1. Traditional Comparator
        Comparator<Student> byName = (s1, s2) -> s1.name.compareTo(s2.name);
        
        System.out.println("Sorted by name:");
        students.stream()
                .sorted(byName)
                .forEach(System.out::println);
        
        // 2. Using lambda
        Comparator<Student> byAge = (s1, s2) -> Integer.compare(s1.age, s2.age);
        
        System.out.println("\nSorted by age:");
        students.stream()
                .sorted(byAge)
                .forEach(System.out::println);
        
        // 3. Using Comparator.comparing()
        Comparator<Student> byGrade = Comparator.comparing(s -> s.grade);
        System.out.println("\nSorted by grade:");
        students.stream()
                .sorted(byGrade)
                .forEach(System.out::println);
        
        // 4. Method reference
        Comparator<Student> byNameMethodRef = Comparator.comparing(s -> s.name);
        System.out.println("\nSorted by name (method ref):");
        students.stream()
                .sorted(byNameMethodRef)
                .forEach(System.out::println);
        
        // 5. Chaining comparators
        Comparator<Student> byGradeThenAge = 
            Comparator.comparing((Student s) -> s.grade)
                     .thenComparing(s -> s.age);
        
        System.out.println("\nSorted by grade then age:");
        students.stream()
                .sorted(byGradeThenAge)
                .forEach(System.out::println);
        
        // 6. Reverse order
        System.out.println("\nSorted by grade (descending):");
        students.stream()
                .sorted(Comparator.comparing((Student s) -> s.grade).reversed())
                .forEach(System.out::println);
        
        // 7. Handling null values
        List<String> namesWithNulls = Arrays.asList("Bob", null, "Alice", null, "Charlie");
        
        Comparator<String> nullsFirst = Comparator.nullsFirst(String::compareTo);
        System.out.println("\nWith nulls first:");
        namesWithNulls.stream()
                      .sorted(nullsFirst)
                      .forEach(System.out::println);
        
        // 8. Natural order
        List<Integer> numbers = Arrays.asList(5, 1, 8, 3, 9);
        System.out.println("\nNatural order:");
        numbers.stream()
               .sorted(Comparator.naturalOrder())
               .forEach(System.out::println);
    }
}