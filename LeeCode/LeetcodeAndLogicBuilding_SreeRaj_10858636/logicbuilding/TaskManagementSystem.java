package logicbuilding;

import java.util.LinkedList;

public class TaskManagementSystem {
    private LinkedList<Task> tasks= new LinkedList<>();

    public void addTask(String taskName, int taskPriority) {
        Task newTask = new Task(taskName, taskPriority);
        tasks.add(newTask);
        System.out.println("Added task: " + taskName);
    }

    public void removeTask(String taskName) {
        if (!tasks.removeIf(task -> task.getTaskName().equals(taskName))) {
            System.out.println("Task not found: " + taskName);
            return;
        }

        System.out.println("Removed task: " + taskName);
    }

    public void getAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    public static void main(String[] args) {
        TaskManagementSystem taskManager = new TaskManagementSystem();
        taskManager.addTask("Complete assignment", 1);
        taskManager.addTask("Attend meeting", 2);
        taskManager.addTask("Go grocery shopping", 3);
        taskManager.removeTask("Attend meeting");
        taskManager.removeTask("Exercise");
        taskManager.getAllTasks();
    }
}

class Task {
    private String taskName;
    private int taskPriority;

    public Task(String taskName, int taskPriority) {
        this.taskName = taskName;
        this.taskPriority = taskPriority;
    }

    public String getTaskName() {
        return taskName;
    }

    public int getTaskPriority() {
        return taskPriority;
    }

    @Override
    public String toString() {
        return "Task[Description: " + taskName + ", Priority: " + taskPriority + "]";
    }
}