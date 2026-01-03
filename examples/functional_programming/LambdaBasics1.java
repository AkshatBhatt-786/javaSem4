package examples.functional_programming;

import java.util.*;

public class LambdaBasics1
{
	public static void main(String[] args)
	{
		List<String> names = Arrays.asList("Akshat", "Ayoosh", "Lukman", "Dhruv", "Daksh");

		// problem : we want to sort names by their length
		System.out.println("Array: " + names);

		// before java 8
		Collections.sort(names, new Comparator<String>() {
			@Override
			public int compare(String s1, String s2)
			{
				return Integer.compare(s1.length(), s2.length());
			}
		});

		System.out.println("Sorted by length: " + names);
	}
}