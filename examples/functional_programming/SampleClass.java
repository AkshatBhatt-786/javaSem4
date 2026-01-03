package examples.functional_programming;
import java.lang.annotation.*;

// Annotation definitions should use only primitive types, String, Class, enum,
// other annotations, or arrays of these types
@interface Name {
    String firstName() default "akshat";
    String lastName() default "bhatt";
}

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@interface Developer {
    Name name();  // This is allowed because Name is another annotation
    String email() default "akshatbhatt@gmail.com";
}

// Usage
@Developer(
    name = @Name(firstName = "Akshat", lastName = "Kumar"),
    email = "akshat@email.com"
)
class SampleClass {

    @Developer(
        name = @Name(firstName = "Alice", lastName = "Smith"),
        email = "alice@email.com"
    )
    public void sampleMethod() {}

    public static void main(String[] args) {
        // Get annotations
        Developer classAnnotation = SampleClass.class.getAnnotation(Developer.class);
        if (classAnnotation != null) {
            System.out.println("Class Developer: " + classAnnotation.name().firstName() +
                             " " + classAnnotation.name().lastName());
            System.out.println("Email: " + classAnnotation.email());
        }

        try {
            Developer methodAnnotation = SampleClass.class.getMethod("sampleMethod")
                .getAnnotation(Developer.class);
            if (methodAnnotation != null) {
                System.out.println("\nMethod Developer: " + methodAnnotation.name().firstName() +
                                 " " + methodAnnotation.name().lastName());
                System.out.println("Email: " + methodAnnotation.email());
            }
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }
}