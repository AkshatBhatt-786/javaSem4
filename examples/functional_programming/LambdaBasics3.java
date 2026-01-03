package examples.functional_programming;

import java.util.function.*;

public class LambdaBasics3 {

    // Inner Product class
    static class Product {
        private String name;
        private double price;

        public Product(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getName() { return name; }
        public double getPrice() { return price; }

        @Override
        public String toString() {
            return String.format("%s: $%.2f", name, price);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== LAMBDA SYNTAX BASICS ===\n");

        // SYNTAX: (params) -> { body }
        // OR: (params) -> expression
        // OR: params -> expression

        // Example 1: No Parameters
        Runnable task1 = () -> System.out.println("Hello world!");
        task1.run();

        // Example 2: One Parameter
        Consumer<String> greeterFunc1 = (name) -> System.out.println("Hi, " + name);
        // parenthesis can be ignored
        Consumer<String> greeterFunc2 = name -> System.out.println("Hello, " + name);

        greeterFunc1.accept("Akshat");
        greeterFunc2.accept("Dhruv");

        // Example 3: Two Parameters
        BiFunction<Double, Integer, Double> calculateTotal = (price, quantity) -> price * quantity;
        BiFunction<String, Double, Product> productCreator = (name, price) -> new Product(name, price);

        System.out.println("\nTotal for 3 items at $750.15 each: $" + calculateTotal.apply(750.15, 3));

        Product laptop = productCreator.apply("Laptop", 750.15);
        System.out.println("New Product created " + laptop);

        // Example 4: More complex lambda
        BiFunction<Integer, Integer, String> compareNumbers = (a, b) -> {
            if (a > b) {
                return a + " is greater than " + b;
            } else if (a < b) {
                return a + " is less than " + b;
            } else {
                return "Both numbers are equal";
            }
        };

        System.out.println("\n" + compareNumbers.apply(5, 10));
        System.out.println(compareNumbers.apply(15, 10));
        System.out.println(compareNumbers.apply(10, 10));

    }
}