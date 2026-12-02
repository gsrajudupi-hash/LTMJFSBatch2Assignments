package logic;

import java.util.LinkedList;
import java.util.List;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:2:36:53 PM
* ProjectName	:JavaLogicBuilding
*/
public class Task {

	private String description;
    private int priority;

    public Task(String description, int priority) {
        this.description = description;
        this.priority = priority;
    }

    public String getDescription() {
        return description;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return "Task[Description: " + description
                + ", Priority: " + priority + "]";
    }
}


class TaskManager {

    private LinkedList<Task> tasks = new LinkedList<>();

    // Add a task
    public void addTask(String description, int priority) {

        Task task = new Task(description, priority);
        tasks.add(task);

        System.out.println("Added task: " + description);
    }

    // Remove a task using its description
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
            System.out.println("Removed task: " + description);
        } else {
            System.out.println("Task not found: " + description);
        }
    }

    // Retrieve all tasks
    public List<Task> getAllTasks() {
        return tasks;
    }

    // Display all tasks
    public void displayTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task);
        }
    }
}