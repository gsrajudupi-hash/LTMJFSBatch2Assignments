package com.delivery.food.DAO;

import com.delivery.food.Util.ConnectionUtil;
import com.delivery.food.Model.Customer;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class CustomerDAOImpl implements CustomerDAO {

    @Override
    public boolean addCustomer(Customer customer) throws SQLException {

        String sql = """
                INSERT INTO customers
                (first_name, last_name, email, mobile, password_hash)
                VALUES (?, ?, ?, ?, ?)
                """;
        try (
                Connection con = ConnectionUtil.createConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, customer.getFirstName());
            ps.setString(2, customer.getLastName());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getMobile());
            ps.setString(5, customer.getPasswordHash());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }

    @Override
    public List<Customer> getAllCustomers() throws SQLException {

        String sql = "SELECT * FROM customers";

        List<Customer> customers = new ArrayList<>();

        try (
                Connection con = ConnectionUtil.createConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {
                customers.add(mapCustomer(rs));
            }
        }

        return customers;
    }

    @Override
    public Customer getCustomerById(int customerId)
            throws SQLException {

        String sql =
                "SELECT * FROM customers WHERE customer_id = ?";

        try (
                Connection con = ConnectionUtil.createConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, customerId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapCustomer(rs);
                }
            }
        }

        return null;
    }

    @Override
    public boolean updateCustomer(Customer customer) throws SQLException {

        String sql = """
            UPDATE customers
            SET first_name = ?,
                last_name = ?,
                email = ?,
                mobile = ?,
                is_active = ?
            WHERE customer_id = ?
            """;

        try (
                Connection con = ConnectionUtil.createConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, customer.getFirstName());
            ps.setString(2, customer.getLastName());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getMobile());
            ps.setBoolean(5, customer.isActive());
            ps.setInt(6, customer.getCustomerId());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }

    @Override
    public boolean deleteCustomer(int customerId) throws SQLException {

        String sql = "DELETE FROM customers WHERE customer_id = ?";

        try (
                Connection con = ConnectionUtil.createConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, customerId);

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }

    @Override
    public List<Customer> getCustomersByActiveStatus(boolean active) throws SQLException {

        String sql =
                "SELECT * FROM customers WHERE is_active = ?";

        List<Customer> customers = new ArrayList<>();

        try (
                Connection con = ConnectionUtil.createConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setBoolean(1, active);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    customers.add(mapCustomer(rs));
                }
            }
        }

        return customers;
    }

    private Customer mapCustomer(ResultSet rs) throws SQLException {

        Customer customer = new Customer();

        customer.setCustomerId(
                rs.getInt("customer_id")
        );

        customer.setFirstName(
                rs.getString("first_name")
        );

        customer.setLastName(
                rs.getString("last_name")
        );

        customer.setEmail(
                rs.getString("email")
        );

        customer.setMobile(
                rs.getString("mobile")
        );

        Timestamp timestamp =
                rs.getTimestamp("created_at");

        if (timestamp != null) {
            customer.setCreatedAt(
                    timestamp.toLocalDateTime()
            );
        }

        customer.setActive(
                rs.getBoolean("is_active")
        );

        customer.setPasswordHash(
                rs.getString("password_hash")
        );

        return customer;
    }

    @Override
    public int[] updateCustomerStatusBatch(
            List<Integer> customerIds,
            boolean active) throws SQLException {

        String sql = """
            UPDATE customers
            SET is_active = ?
            WHERE customer_id = ?
            """;

        Connection con = null;

        try {

            con = ConnectionUtil.createConnection();
            con.setAutoCommit(false);

            int[] results;

            try (PreparedStatement ps =
                         con.prepareStatement(sql)) {

                for (Integer customerId : customerIds) {

                    ps.setBoolean(1, active);
                    ps.setInt(2, customerId);

                    ps.addBatch();
                }

                results = ps.executeBatch();
            }

            con.commit();

            return results;

        } catch (SQLException e) {

            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException rollbackException) {
                    e.addSuppressed(rollbackException);
                }
            }

            throw e;

        } finally {

            if (con != null) {
                try {
                    con.close();
                } catch (SQLException ignored) {
                }
            }
        }
    }
}
