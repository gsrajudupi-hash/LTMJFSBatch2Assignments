package logicbuilding.TaskMgmtSystem;

import java.util.List;

public class TaskMain {

    public static void main(String[] args) {

        TaskManager taskManager = new TaskManager();

        // Add tasks
        taskManager.addTask("Complete assignment", 1);

        taskManager.addTask("Attend meeting", 2);

        taskManager.addTask("Go grocery shopping", 3);

        // Remove existing task
        taskManager.removeTask("Attend meeting");

        // Try removing non-existing task
        taskManager.removeTask("Exercise");

        // Get remaining tasks
        List<Task> tasks = taskManager.getAllTasks();

        for (Task task : tasks) {
            System.out.println(task);
        }
    }
}