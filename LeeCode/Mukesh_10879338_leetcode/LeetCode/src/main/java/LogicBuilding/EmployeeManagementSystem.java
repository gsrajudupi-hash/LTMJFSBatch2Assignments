package LogicBuilding;

import java.util.ArrayList;
import java.util.List;

public class EmployeeManagementSystem {

    class Employee{
        String name;
        double salary;

        public Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }
        public String getDetails(){
            return "Name: " + name + ", Salary: " + salary;
        }
    }

    class Developer extends Employee{
        String programmingLanguage;

        public Developer(String name, double salary, String programmingLanguage) {
            super(name, salary);
            this.programmingLanguage = programmingLanguage;
        }
        @Override
        public String getDetails() {
            return super.getDetails() + ", Programming Language: " + programmingLanguage;
        }
    }

    class Manager extends Employee{
        List<Developer> developers;

        public Manager(String name, double salary, int capacity) {
            super(name, salary);
            developers = new ArrayList<>(capacity);
        }
        public void addDeveloper(Developer developer) {
            developers.add(developer);
        }

        @Override
        public String getDetails() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.getDetails());
            sb.append(", Managing Developers:");

            for(Developer developer : developers){
                sb.append("\n ");
                sb.append(developer.getDetails());
            }
            return sb.toString();
        }
    }

    public static void main(String[] args){
        EmployeeManagementSystem ems = new EmployeeManagementSystem();

            Developer dev1 = ems.new Developer("Alice", 70000, "Java");
            Developer dev2 = ems.new Developer("Bob", 75000, "Python");

            Manager manager = ems.new Manager("Charlie", 90000, 2);
            manager.addDeveloper(dev1);
            manager.addDeveloper(dev2);

            System.out.println(manager.getDetails());
        }
    }

