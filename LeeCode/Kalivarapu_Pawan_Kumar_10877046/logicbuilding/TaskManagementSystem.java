package logicbuilding;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/**
 * Author  : Pawan Kumar
 * Date    : 04-12-2026
 * Time    : 00:34
 * Project : CoreJava
 *
 */

class Task {
    private final String description;
    private final int priority;

    Task(String description, int priority) {
        this.description = description;
        this.priority = priority;
    }

    String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "Task[Description: " + description + ", Priority: " + priority + "]";
    }
}

class TaskManager {
    private final LinkedList<Task> tasks = new LinkedList<>();

    void addTask(String description, int priority) {
        tasks.add(new Task(description, priority));
        System.out.println("Added task: " + description);
    }

    void removeTask(String description) {
        Iterator<Task> it = tasks.iterator();
        while (it.hasNext()) {
            if (it.next().getDescription().equals(description)) {
                it.remove();
                System.out.println("Removed task: " + description);
                return;
            }
        }
        System.out.println("Task not found: " + description);
    }

    List<Task> getAllTasks() {
        return new LinkedList<>(tasks);
    }
}


public class TaskManagementSystem {

    static void printAll(List<Task> tasks) {
        if (tasks.isEmpty())
            System.out.println("No tasks available.");
        else
            for (Task t : tasks)
                System.out.println(t);
    }

    public static void main(String[] args) {
        TaskManager tm = new TaskManager();
        tm.addTask("Complete assignment", 1);
        tm.addTask("Attend meeting", 2);
        tm.addTask("Go grocery shopping", 3);
        tm.removeTask("Attend meeting");
        tm.removeTask("Exercise");
        printAll(tm.getAllTasks());

        System.out.println("---");
        TaskManager tm2 = new TaskManager();
        printAll(tm2.getAllTasks());
        tm2.addTask("Study for exams", 1);
        tm2.addTask("Clean the house", 2);
        printAll(tm2.getAllTasks());
    }
}
