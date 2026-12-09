package logicbuilding;

/**
 * Author  : Pawan Kumar
 * Date    : 03-12-2026
 * Time    : 22:55
 * Project : CoreJava
 *
 */

class Employee{
    private String name;
    private double Salary;

    public Employee() {
    }

    public Employee(String name, double salary) {
        this.name = name;
        Salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return Salary;
    }

    public void setSalary(double salary) {
        Salary = salary;
    }

    public void displayDetails() {
        System.out.println("Name: " + name + ", Salary: " + Salary);
    }
}

class Developer extends Employee {
    private String programmingLanguage;

    public Developer(String name, double salary, String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    public void setProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Programming Language: " + programmingLanguage);
    }
}

class Manager extends Employee{
    private Developer[] developers;
    private int count = 0;


    public Manager(String name, double salary, int capacity) {
        super(name, salary);
        developers = new Developer[capacity];
    }

    public Developer[] getDevelopers() {
        return developers;
    }

    public void addDeveloper(Developer developer) {
        if (count == developers.length) {
            System.out.println("Cannot add " + developer.getName() + ": team is full");
            return;
        }
        developers[count++] = developer;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Developers under this manager:");
        for (Developer developer : developers) {
            developer.displayDetails();
        }
    }
}


public class EmployeeManagementSystem {
    public static void main(String[] args) {

        Manager manager = new Manager("Alice", 90000, 2);
        Developer dev1 = new Developer("Bob", 70000, "Java");
        Developer dev2 = new Developer("Charlie", 75000, "Python");
        manager.addDeveloper(dev1);
        manager.addDeveloper(dev2);
        manager.displayDetails();
    }
}
