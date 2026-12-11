
package employeemanagementsystem;

public class EmployeeManagementDemo {

	public static void main(String[] args) {

		Manager manager = new Manager("Alice", 90000, 2);

		Developer dev1 = new Developer("Bob", 70000, "Java");
		Developer dev2 = new Developer("Charlie", 75000, "Python");

		manager.addDeveloper(dev1);
		manager.addDeveloper(dev2);

		System.out.println(manager.getDetails());
	}
}
