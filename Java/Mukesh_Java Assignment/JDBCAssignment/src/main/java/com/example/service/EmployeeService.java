package com.example.service;

import com.example.dao.EmployeeDAO;
import com.example.model.Employee;

import java.sql.SQLException;
import java.util.List;

public class EmployeeService {

    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    public void addEmployee(Employee employee) throws SQLException {
        employeeDAO.addEmployee(employee);
    }

    public List<Employee> getAllEmployees() throws SQLException {
        return employeeDAO.getAllEmployees();
    }

    public Employee getEmployeeById(int id) throws SQLException {
        return employeeDAO.getEmployeeById(id);
    }

    public void updateEmployee(Employee employee) throws SQLException {
        employeeDAO.updateEmployee(employee);
    }

    public void deleteEmployee(int id) throws SQLException {
        employeeDAO.deleteEmployee(id);
    }

    public void getEmployeeDepartmentDetails() throws SQLException {
        employeeDAO.getEmployeeDepartmentDetails();
    }

    public void getDepartmentWiseEmployeeCount() throws SQLException {
        employeeDAO.getDepartmentWiseEmployeeCount();
    }

    public void executeEmployeeProcedure(int id) throws SQLException {
        employeeDAO.executeEmployeeProcedure(id);
    }

    public void executeCountProcedure(int id) throws SQLException {
        employeeDAO.executeCountProcedure(id);
    }

    public void transferEmployee(int employeeId, int departmentId)
            throws SQLException {
        employeeDAO.transferEmployee(employeeId, departmentId);
    }
}