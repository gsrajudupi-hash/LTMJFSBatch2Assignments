package LogicBuilding;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class TaskManagementSystem {

    String description;
    int priority;

    public TaskManagementSystem(String description, int priority) {
        this.description = description;
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "TaskManagementSystem{" +
                "description='" + description + '\'' +
                ", priority=" + priority +
                '}';
    }

    static class TaskManager{
        LinkedList<TaskManagementSystem> tasks = new LinkedList<>();

        public void addTask(String description, int priority) {
            TaskManagementSystem task = new TaskManagementSystem(description, priority);
            tasks.add(task);
            System.out.println("Task added: " + task);
        }

        public void removeTask(String description) {
            Iterator<TaskManagementSystem> iterator = tasks.iterator();
            while (iterator.hasNext()) {
                TaskManagementSystem task = iterator.next();
                if (task.description.equals(description)) {
                    iterator.remove();
                    System.out.println("Task removed: " + task);
                    return;
                }
            }
            System.out.println("Task not found: " + description);
        }

        public List<TaskManagementSystem> getAllTasks() {
            return new LinkedList<>(tasks);
        }

        public static void main(String[] args) {
            TaskManager taskManager = new TaskManager();

            taskManager.addTask("Complete project report", 1);
            taskManager.addTask("Prepare presentation slides", 2);
            taskManager.addTask("Attend team meeting", 3);

            System.out.println("All tasks: " + taskManager.getAllTasks());

            taskManager.removeTask("Prepare presentation slides");

            System.out.println("All tasks after removal: " + taskManager.getAllTasks());
        }
    }
}

