package TaskManagementSystem;

import java.util.List;

public class Demo {

	public static void main(String[] args) {

		TaskManager taskManager = new TaskManager();

		taskManager.addTask("Study for exams", 1);
		taskManager.addTask("Clean the house", 2);

		List<Task> tasks = taskManager.getAllTasks();

		for (Task task : tasks) {
		    System.out.println(task);
		}
	}

}
