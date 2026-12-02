package com.jdbc.assignment;

import java.math.BigDecimal;

public class Employee {

	private final int id;
	private final String name;
	private final BigDecimal salary;
	private final int departmentId;

	public Employee(int id, String name, BigDecimal salary, int departmentId) {

		this.id = id;
		this.name = name.trim();
		this.salary = salary;
		this.departmentId = departmentId;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public BigDecimal getSalary() {
		return salary;
	}

	public int getDepartmentId() {
		return departmentId;
	}

	@Override
	public String toString() {
		return String.format("ID: %d | Name: %s | Salary: %s | Department: %d", id, name, salary, departmentId);
	}
}