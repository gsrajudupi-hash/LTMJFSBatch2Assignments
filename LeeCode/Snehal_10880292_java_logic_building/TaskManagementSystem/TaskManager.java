package TaskManagementSystem;

import java.util.LinkedList;
import java.util.List;

public class TaskManager {

	LinkedList<Task> tasks = new LinkedList<>();

	public void addTask(String description, int priority) {

		Task task = new Task(description, priority);

		tasks.add(task);

		System.out.println("Added task: " + description);
	}

	public void removeTask(String description) {

		for (Task task : tasks) {

			if (task.description.equals(description)) {

				tasks.remove(task);

				System.out.println("Removed task: " + description);
				return;
			}
		}

		System.out.println("Task not found: " + description);
	}

	public List<Task> getAllTasks() {

		if (tasks.isEmpty()) {
			System.out.println("No tasks available");
		}

		return new LinkedList<>(tasks);
	}

}
