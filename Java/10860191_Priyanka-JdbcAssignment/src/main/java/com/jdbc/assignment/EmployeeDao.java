package com.jdbc.assignment;

import java.math.BigDecimal;
import java.util.List;

public interface EmployeeDao {

	void addEmployee(Employee employee) throws Exception;

	void viewEmployees() throws Exception;

	void findEmployee(int id) throws Exception;

	void updateEmployee(Employee employee) throws Exception;

	void deleteEmployee(int id) throws Exception;

	void employeeDepartmentJoin() throws Exception;

	void departmentEmployeeCount() throws Exception;

	void getEmployeeProcedure(int id) throws Exception;

	void getDepartmentProcedure(int departmentId) throws Exception;

	void transferEmployee(int employeeId, int departmentId) throws Exception;

	void salaryTransaction(int fromId, int toId, BigDecimal amount) throws Exception;

	void batchInsert(List<Employee> employees) throws Exception;

	void searchBySalary(BigDecimal salary) throws Exception;
}
