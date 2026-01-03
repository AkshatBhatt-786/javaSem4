/*
Apply the concept of generic collection and implement TODO application using which a new Todo task can be added in a List<TodoItem>. The task contains title and description of todo item. Initially, added task would be in a pending state; however, we should be able to change the state to completed by selecting the todo item present at a particular index. After change in the state, we have to print two lists: Pending Todos and Completed Todos.
*/

package examples.functional_programming;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;


// 1. TodoItem class with state
class TodoItem
{
	private String title;
	private String desc;
	private boolean completed;

	TodoItem(String title, String desc)
	{
		this.title = title;
		this.desc = desc;
		completed = false;
	}

	// Setter for state
    public void markCompleted() { this.completed = true; }

    // getters
	public boolean isCompleted() {return completed;}

	String getTitle() {return this.title;}

	String getDesc() {return this.desc;}

	@Override
    public String toString() {
        return title + " - " + desc + " [" + (completed ? "COMPLETED" : "PENDING") + "]";
    }
}

public class ToDoApp
{
	private List<TodoItem> todos = new ArrayList<>();

	public void addTodo(String title, String desc)
	{
		todos.add(new TodoItem(title, desc));
		System.out.println("Added: " + title);
	}

	// marked as completed by index
	public void markCompleted(int index)
	{
		if (index >= 0 && index < todos.size())
		{
			todos.get(index).markCompleted();
			System.out.println("marked as Completed" + todos.get(index).getTitle());
			printSeperatedList();
		} else
		{
			System.out.println("Invalid Index!");
		}
	}

	// print pending list and completed todos seperately using streams
	private void printSeperatedList()
	{
		// using predicate with Stream Filter
		Predicate<TodoItem> isPending = item -> !item.isCompleted();
		Predicate<TodoItem> isCompleted = TodoItem::isCompleted;

		System.out.println("\n=== Pending Todos ===");
		todos.stream()
			 .filter(isPending)
			 .forEach(System.out::println);

		System.out.println("\n=== COMPLETED TODOS ===");
        todos.stream()
             .filter(isCompleted)
             .forEach(System.out::println);
	}

	public static void main(String[] args)
	{
		ToDoApp app = new ToDoApp();

		// add todos
		BiFunction<String, String> addTodoItem = (title, desc) -> {
			TodoItem item = new TodoItem(title, desc);
			app.todos.add(item);
			return item;
		};
		addTodoItem.apply("Study Java", "Complete collections tutorial");
        addTodoItem.apply("Buy groceries", "Milk, eggs, bread");
        addTodoItem.apply("Call mom", "Weekly call");

        System.out.println("\nInitial state:");
        app.printSeperatedList();

        // Mark first todo as completed
        System.out.println("\n--- Marking index 0 as completed ---");
        app.markCompleted(0);

        // Mark second todo as completed
        System.out.println("\n--- Marking index 1 as completed ---");
        app.markCompleted(1);
	}
}