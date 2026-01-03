package examples.functional_programming;
import java.util.function.Supplier;
import java.util.List;
import java.util.stream.Stream;
import java.util.Random;

public class SupplierExample {
    public static void main(String[] args) {
        // 1. Basic Supplier
        Supplier<String> helloSupplier = () -> "Hello, World!";
        System.out.println(helloSupplier.get()); // Hello, World!

        // 2. Random number Supplier
        Supplier<Integer> randomSupplier = () -> new Random().nextInt(100);
        System.out.println("\nRandom numbers:");
        for (int i = 0; i < 5; i++) {
            System.out.println(randomSupplier.get());
        }

        // 3. Lazy initialization with Supplier
        Supplier<List<String>> expensiveListSupplier = () -> {
            System.out.println("Creating expensive list...");
            // Simulate expensive operation
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            return List.of("Data1", "Data2", "Data3");
        };

        System.out.println("\nLazy initialization example:");
        // List is not created yet
        Supplier<List<String>> listSupplier = expensiveListSupplier;

        // Only created when we call get()
        System.out.println("Before calling get()");
        List<String> data = listSupplier.get(); // List created here
        System.out.println("List: " + data);

        // 4. Using Supplier with Stream.generate()
        System.out.println("\nStream.generate() with Supplier:");
        Supplier<Double> randomDoubleSupplier = Math::random;

        Stream.generate(randomDoubleSupplier)
              .limit(5)
              .forEach(System.out::println);

        // 5. Custom object Supplier
        class Product {
            String name;
            double price;

            Product(String name, double price) {
                this.name = name;
                this.price = price;
            }

            @Override
            public String toString() {
                return name + " - $" + price;
            }
        }

        Supplier<Product> productSupplier = () ->
            new Product("Product" + new Random().nextInt(100),
                       new Random().nextDouble() * 100);

        System.out.println("\nRandom products:");
        for (int i = 0; i < 3; i++) {
            System.out.println(productSupplier.get());
        }
    }
}