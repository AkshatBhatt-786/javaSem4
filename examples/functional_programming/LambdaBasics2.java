package examples.functional_programming;

import java.util.*;

public class LambdaBasics2
{
	public static void main(String args[])
	{
		List<String> names = Arrays.asList("Akshat", "Ayoosh", "Lukman", "Dhruv", "Daksh");

		System.out.println("Arrays: " + names);

		// // lambda version 1: FULL SYNTAX
		// Collections.sort(names, (String s1, String s2) -> {
		// 	return Integer.compare(s1.length(), s2.length());
		// })

		// // lambda version 2: SHORTER SYNTAX
		// Collections.sort(names, (s1, s2) -> {
		// 	return Integer.compare(s1.length(), s2.length());
		// })

		Collections.sort(names, (s1, s2) -> Integer.compare(s1.length(), s2.length()));

		System.out.println("Sorted Array: " + names);

		// even shorter with method reference
		names.sort(Comparator.comparingInt(String::length));
		System.out.println("Names Sorted using Method Reference : " + names);
	}
}