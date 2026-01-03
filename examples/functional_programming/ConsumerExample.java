package examples.functional_programming;

import java.util.function.Consumer;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class ConsumerExample {
    public static void main(String[] args) {
        // 1. Basic Consumer
        Consumer<String> printUpperCase = str -> System.out.println(str.toUpperCase());
        printUpperCase.accept("hello"); // HELLO
        
        // 2. Chaining Consumers
        Consumer<String> printLength = str -> System.out.println("Length: " + str.length());
        Consumer<String> printAndPrintLength = printUpperCase.andThen(printLength);
        
        System.out.println("\nChaining consumers:");
        printAndPrintLength.accept("Java"); 
        // Output: JAVA
        //         Length: 4
        
        // 3. List modification using Consumer
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        System.out.println("\nProcessing list:");
        names.forEach(printAndPrintLength);
        
        // 4. Stateful Consumer (using external variable)
        Map<String, Integer> nameLengths = new HashMap<>();
        Consumer<String> storeLength = name -> nameLengths.put(name, name.length());
        
        names.forEach(storeLength);
        System.out.println("\nName lengths map: " + nameLengths);
        
        // 5. BiConsumer (two arguments)
        java.util.function.BiConsumer<String, Integer> printNameAndAge = 
            (name, age) -> System.out.println(name + " is " + age + " years old");
        
        System.out.println("\nBiConsumer example:");
        printNameAndAge.accept("Alice", 25);
    }
}