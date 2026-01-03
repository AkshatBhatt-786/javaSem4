package examples.functional_programming;

import java.util.*;

// 1) our own simple functional interface
@FunctionalInterface // annotation is optional but recommended
interface StringProcessor
{
	// ONLY one ABSTRACT method
	String process(String input);

	// can have default methods
	default void showInfo()
	{
		System.out.println("I processes String");
	}

	// can have static methods
	static StringProcessor createDefault()
	{
		return s -> s.toUpperCase();
	}
}
// 2) another interface
@FunctionalInterface
interface NumberTester
{
	boolean test(int number);
}

// 3) more complex one

@FunctionalInterface
interface StringTransformer
{
	String transform(String s1, String s2);
}

public class FunctionalInterfaceBasics
{
	public static void main(String args[])
	{
		// example 1: Convert to uppercase
		StringProcessor toUpper = (text) -> text.toUpperCase();
		System.out.println("Uppercase : " + toUpper.process("pizza | burger"));

		// example 2: Add exclamation
		StringProcessor addExcitement = (text) -> text + "!";
		System.out.println("Excited: " + addExcitement.process("Java"));

		// example 3: testing number
		NumberTester isEven = n -> n % 2 == 0;
        System.out.println("Is 4 even? " + isEven.test(4));
        System.out.println("Is 7 even? " + isEven.test(7));

        // Using StringTransformer
        StringTransformer concatenator = (s1, s2) -> s1 + " " + s2;
        System.out.println("Concatenated: " + concatenator.transform("Hello", "World"));

        StringTransformer compareLength = (s1, s2) -> {
            if (s1.length() > s2.length()) {
                return s1 + " is longer";
            } else if (s1.length() < s2.length()) {
                return s2 + " is longer";
            } else {
                return "Same length";
            }
        };
        System.out.println("Compare: " + compareLength.transform("BURGER", "PIZZA"));
	}
}