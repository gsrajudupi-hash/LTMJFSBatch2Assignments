package com.example.dao;

import com.example.config.DBConnection;
import com.example.model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public void addEmployee(Employee employee) throws SQLException {
        String sql = "INSERT INTO employee " + "(employee_name, email, salary, department_id) " + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, employee.getEmployeeName());
            ps.setString(2, employee.getEmail());
            ps.setDouble(3, employee.getSalary());
            ps.setInt(4, employee.getDepartmentId());
            ps.executeUpdate();
            System.out.println("Employee added successfully");
        }
    }

    public List<Employee> getAllEmployees() throws SQLException {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Employee employee = new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("email"),
                        rs.getDouble("salary"),
                        rs.getInt("department_id"));
                employees.add(employee);
            }
        }
        return employees;
    }

    public Employee getEmployeeById(int id) throws SQLException {
        String sql = "SELECT * FROM employee WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Employee(
                            rs.getInt("employee_id"),
                            rs.getString("employee_name"),
                            rs.getString("email"),
                            rs.getDouble("salary"),
                            rs.getInt("department_id"));
                }
            }
        }
        return null;
    }

    public void updateEmployee(Employee employee) throws SQLException {
        String sql = "UPDATE employee SET employee_name=?, " +
                "email=?, salary=?, department_id=? " +
                "WHERE employee_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, employee.getEmployeeName());
            ps.setString(2, employee.getEmail());
            ps.setDouble(3, employee.getSalary());
            ps.setInt(4, employee.getDepartmentId());
            ps.setInt(5, employee.getEmployeeId());
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ?
                    "Employee updated successfully" :
                    "Employee not found");
        }
    }

    public void deleteEmployee(int id) throws SQLException {
        String sql = "DELETE FROM employee WHERE employee_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ?
                    "Employee deleted successfully" :
                    "Employee not found");
        }
    }

    public void getEmployeeDepartmentDetails() throws SQLException {
        String sql = "SELECT e.employee_name, e.salary, " +
                "d.department_name " +
                "FROM employee e " +
                "INNER JOIN department d " +
                "ON e.department_id = d.department_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println(
                        rs.getString("employee_name") + " | " +
                                rs.getDouble("salary") + " | " +
                                rs.getString("department_name"));
            }
        }
    }

    public void getDepartmentWiseEmployeeCount() throws SQLException {
        String sql = "SELECT d.department_name, " +
                "COUNT(e.employee_id) AS employee_count " +
                "FROM department d " +
                "LEFT JOIN employee e " +
                "ON d.department_id = e.department_id " +
                "GROUP BY d.department_id, d.department_name";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println(
                        rs.getString("department_name") +
                                " : " +
                                rs.getInt("employee_count"));
            }
        }
    }

    public void executeEmployeeProcedure(int id) throws SQLException {
        String sql = "{CALL get_employee_by_id(?)}";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    System.out.println(
                            rs.getInt("employee_id") + " " +
                                    rs.getString("employee_name"));
                }
            }
        }
    }

    public void executeCountProcedure(int departmentId) throws SQLException {
        String sql = "{CALL get_employee_count(?, ?)}";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {
            cs.setInt(1, departmentId);
            cs.registerOutParameter(2, Types.INTEGER);
            cs.execute();
            System.out.println(
                    "Employee Count: " + cs.getInt(2));
        }
    }

    public void transferEmployee(int employeeId, int newDepartmentId) throws SQLException {
        String sql = "UPDATE employee SET department_id=? " + "WHERE employee_id=?";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, newDepartmentId);
                ps.setInt(2, employeeId);
                int rows = ps.executeUpdate();
                if (rows == 0) {
                    throw new SQLException("Employee not found");
                }
                con.commit();
                System.out.println("Transaction committed");
            } catch (SQLException e) {
                con.rollback();
                System.out.println("Transaction rolled back");
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public void batchInsertEmployees(List<Employee> employees) throws SQLException {
        String sql = "INSERT INTO employee " + "(employee_name, email, salary, department_id) " + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            for (Employee employee : employees) {
                ps.setString(1, employee.getEmployeeName());
                ps.setString(2, employee.getEmail());
                ps.setDouble(3, employee.getSalary());
                ps.setInt(4, employee.getDepartmentId());
                ps.addBatch();
            }
            ps.executeBatch();
            System.out.println("Batch insertion completed");
        }
    }
}