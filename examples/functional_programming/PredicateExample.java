package examples.functional_programming;

import java.util.function.Predicate;
import java.util.Arrays;
import java.util.List;

public class PredicateExample {
    public static void main(String[] args) {
        // 1. Basic Predicate
        Predicate<Integer> isEven = num -> num % 2 == 0;
        System.out.println("10 is even? " + isEven.test(10)); // true
        System.out.println("15 is even? " + isEven.test(15)); // false
        
        // 2. String Predicate
        Predicate<String> startsWithA = str -> str.startsWith("A");
        System.out.println("\"Apple\" starts with A? " + startsWithA.test("Apple")); // true
        
        // 3. Chaining Predicates
        Predicate<Integer> isGreaterThan10 = num -> num > 10;
        Predicate<Integer> isLessThan50 = num -> num < 50;
        
        // AND operation
        Predicate<Integer> between10And50 = isGreaterThan10.and(isLessThan50);
        System.out.println("25 between 10 and 50? " + between10And50.test(25)); // true
        
        // OR operation
        Predicate<Integer> isOddOrGreaterThan100 = isEven.negate().or(num -> num > 100);
        System.out.println("105 is odd or >100? " + isOddOrGreaterThan100.test(105)); // true
        
        // 4. Using with Collections
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Anna");
        System.out.println("\nNames starting with A:");
        names.stream()
             .filter(startsWithA)
             .forEach(System.out::println); // Alice, Anna
        
        // 5. Complex Predicate
        Predicate<String> isShortName = name -> name.length() <= 4;
        Predicate<String> startsWithAAndShort = startsWithA.and(isShortName);
        
        System.out.println("\nShort names starting with A:");
        names.stream()
             .filter(startsWithAAndShort)
             .forEach(System.out::println); // Anna
    }
}