package javaLogicBuilder.solutions;

class Employee {
	protected String name;
	protected double salary;

	Employee(String name, double salary) {
		this.name = name;
		this.salary = salary;
	}

	String getDetails() {
		return "Name: " + name + ", Salary: " + salary;
	}
}

class Developer extends Employee {
	private final String programmingLanguage;

	Developer(String name, double salary, String lang) {
		super(name, salary);
		this.programmingLanguage = lang;
	}

	@Override
	String getDetails() {
		return super.getDetails() + ", Programming Language: " + programmingLanguage;
	}
}

class Manager extends Employee {
	private final Developer[] developers;
	private int count = 0;

	Manager(String name, double salary, int capacity) {
		super(name, salary);
		developers = new Developer[capacity];
	}

	void addDeveloper(Developer d) {
		if (count == developers.length) {
			System.out.println("Cannot add " + d.name + ": team is full");
			return;
		}
		developers[count++] = d;
	}

	@Override
	String getDetails() {
		StringBuilder sb = new StringBuilder(super.getDetails()).append(", Managing Developers:");
		for (int i = 0; i < count; i++)
			sb.append("\n ").append(developers[i].getDetails());
		return sb.toString();
	}
}

public class EmployeeManagementSystem {
	public static void main(String[] args) {
		Manager manager = new Manager("Alice", 90000, 2);
		Developer dev1 = new Developer("Bob", 70000, "Java");
		Developer dev2 = new Developer("Charlie", 75000, "Python");
		manager.addDeveloper(dev1);
		manager.addDeveloper(dev2);
		System.out.println(manager.getDetails());
	}
}
