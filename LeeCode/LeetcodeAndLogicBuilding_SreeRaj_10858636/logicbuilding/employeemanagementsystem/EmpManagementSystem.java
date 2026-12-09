package logicbuilding.employeemanagementsystem;

public class EmpManagementSystem {
    public static void empManagementSystem() {
        Manager manager = new Manager("Alice", 90000, 2);
        Developer dev1 = new Developer("Bob", 70000, "Java");
        Developer dev2 = new Developer("Charlie", 75000, "Python");
        manager.addDeveloper(dev1);
        manager.addDeveloper(dev2);
        System.out.println(manager.getDetails());
    }
}
