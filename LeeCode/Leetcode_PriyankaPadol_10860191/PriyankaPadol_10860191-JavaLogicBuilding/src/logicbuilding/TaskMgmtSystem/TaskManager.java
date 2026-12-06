package logicbuilding.TaskMgmtSystem;

import java.util.LinkedList;
import java.util.List;

public class TaskManager {

    private LinkedList<Task> tasks;

    public TaskManager() {
        tasks = new LinkedList<>();
    }

    // Add a task
    public void addTask(String description, int priority) {

        Task task = new Task(description, priority);

        tasks.add(task);

        System.out.println("Added task: " + description);
    }

    // Remove a task
    public void removeTask(String description) {

        Task taskToRemove = null;

        for (Task task : tasks) {

            if (task.getDescription().equalsIgnoreCase(description)) {

                taskToRemove = task;
                break;
            }
        }

        if (taskToRemove != null) {

            tasks.remove(taskToRemove);

            System.out.println(
                    "Removed task: " + description
            );

        } else {

            System.out.println(
                    "Task not found: " + description
            );
        }
    }

    // Retrieve all tasks
    public List<Task> getAllTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        }

        return tasks;
    }
}