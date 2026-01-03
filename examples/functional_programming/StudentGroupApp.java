package examples.functional_programming;

import java.util.*;
import java.util.stream.*;

public class StudentGroupApp
{
	static class Student
	{
		int roll; String name;
		Student(int r, String n) {roll = r; name = n;}
		public boolean equals(Object o)
		{
			return o instanceof Student && ((Student)o).roll == this.roll;
		}
		public int hashCode() {return roll; }
		public String toString() { return roll + "-" + name;}
	}

	public static void main(String[] args)
	{
		List<Student> students = Arrays.asList(
			new Student(1, "Akshat"),
			new Student(2, "Ayoosh"),
			new Student(3, "Preet")
		);

		Set<Student> math = new HashSet<>(Arrays.asList(students.get(0), students.get(1)));
		Set<Student> cs = new HashSet<>(Arrays.asList(students.get(1), students.get(2)));
		Set<Student> sports = new HashSet<>(Arrays.asList(students.get(1)));

		// find unique using stream
		System.out.println("Unique Math vs CS");
		findUnique(math, cs).forEach(System.out::println);

		System.out.println("Unique CS vs Sports");
		findUnique(cs, sports).forEach(System.out::println);
	}

	static Set<Student> findUnique(Set<Student> g1, Set<Student> g2)
	{
		return Stream.concat(
			g1.stream().filter(s -> !g2.contains(s)),
			g2.stream().filter(s -> !g1.contains(s))
		).collect(Collectors.toSet());
	}
}