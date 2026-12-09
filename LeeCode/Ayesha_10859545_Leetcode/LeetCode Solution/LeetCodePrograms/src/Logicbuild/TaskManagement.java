package Logicbuild;

import java.util.LinkedList;
import java.util.List;

class Task {

    String description;
    int priority;

    Task(String description, int priority) {
        this.description = description;
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "Task[Description: " + description
                + ", Priority: " + priority + "]";
    }
}

class TaskManager {

    LinkedList<Task> tasks = new LinkedList<>();

    void addTask(String description, int priority) {

        tasks.add(new Task(description, priority));

        System.out.println("Added task: " + description);
    }

    void removeTask(String description) {

        boolean removed = tasks.removeIf(
                task -> task.description.equals(description));

        if (removed) {
            System.out.println("Removed task: " + description);
        } else {
            System.out.println("Task not found: " + description);
        }
    }

    List<Task> getAllTasks() {
        return new LinkedList<>(tasks);
    }
}

public class TaskManagement {

    public static void main(String[] args) {

        TaskManager manager = new TaskManager();

        manager.addTask("Complete assignment", 1);
        manager.addTask("Attend meeting", 2);
        manager.addTask("Go grocery shopping", 3);

        manager.removeTask("Attend meeting");
        manager.removeTask("Exercise");

        for (Task task : manager.getAllTasks()) {
            System.out.println(task);
        }
    }
}