package logic;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:1:58:27 PM
* ProjectName	:JavaLogicBuilding
*/
public class Employee {

	protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    
    

    public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public double getSalary() {
		return salary;
	}



	public void setSalary(double salary) {
		this.salary = salary;
	}



	public String getDetails() {
        return "Name: " + name
                + ", Salary: " + salary;
    }
}


class Developer extends Employee {

    private String programmingLanguage;

    public Developer(String name,
                     double salary,
                     String programmingLanguage) {

        super(name, salary);
        this.programmingLanguage =
                programmingLanguage;
    }

    @Override
    public String getDetails() {

        return super.getDetails()
                + ", Programming Language: "
                + programmingLanguage;
    }
}

class Manager extends Employee {

    private Developer[] developers;
    private int count = 0;

    public Manager(String name,
                   double salary,
                   int numberOfDevelopers) {

        super(name, salary);

        developers =
                new Developer[numberOfDevelopers];
    }

    public void addDeveloper(Developer developer) {

        if (count < developers.length) {
            developers[count++] = developer;
        }
    }

    @Override
    public String getDetails() {

        StringBuilder details =
                new StringBuilder();

        details.append(
                super.getDetails()
                + ", Managing Developers:\n"
        );

        for (int i = 0; i < count; i++) {

            details.append("  ")
                   .append(developers[i].getDetails())
                   .append("\n");
        }

        return details.toString();
    }
}
