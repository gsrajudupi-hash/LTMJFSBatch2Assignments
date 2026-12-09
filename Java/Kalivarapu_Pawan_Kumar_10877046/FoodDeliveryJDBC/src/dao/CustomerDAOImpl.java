package dao;

import model.Customer;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Author  : Pawan Kumar
 * Date    : 30-11-2026
 * Time    : 21:48
 * Project : FoodDeliveryJDBC
 *
 */
public class CustomerDAOImpl implements CustomerDAO {

    private static final String INSERT_CUSTOMER=
            """
                    INSERT INTO customers
                    (first_name,last_name,email,phone_number,address)
                    VALUES(?,?,?,?,?)
                     """;

    private static final String GET_ALL_CUSTOMERS =
            """
            SELECT customer_id,
                   first_name,
                   last_name,
                   email,
                   mobile_number,
                   password
            FROM customer
            """;

    @Override
    public boolean addCustomer(Customer customer) {
        try(
                Connection connection= DBConnection.getConnection();
                PreparedStatement statement=connection.prepareStatement(INSERT_CUSTOMER);
                ){
            statement.setString(1,customer.getFirst_name());
            statement.setString(2,customer.getLast_name());
            statement.setString(3,customer.getEmail());
            statement.setString(4,customer.getMobile_number());
            statement.setString(5,customer.getPassword());

            int rowAffected=statement.executeUpdate();

            return (rowAffected>0);
        }catch (SQLException e){
            System.out.println("Unable to insert customer: "+e.getMessage() );
            return false;
        }
    }

    @Override
    public List<Customer> getAllCustomers() {

        List<Customer> customers = new ArrayList<>();

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(GET_ALL_CUSTOMERS);

                ResultSet resultSet =
                        statement.executeQuery()
        ) {

            while (resultSet.next()) {

                Customer customer = new Customer(
                        resultSet.getInt("customer_id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getString("email"),
                        resultSet.getString("mobile_number"),
                        resultSet.getString("password")
                );

                customers.add(customer);
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error while retrieving customers: "
                            + e.getMessage()
            );
        }

        return customers;
    }

    @Override
    public Customer getCustomerById(int customerId) {

        String sql = """
            SELECT *
            FROM customer
            WHERE customer_id = ?
            """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setInt(1, customerId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Customer(
                            rs.getInt("customer_id"),
                            rs.getString("first_name"),
                            rs.getString("last_name"),
                            rs.getString("email"),
                            rs.getString("mobile_number"),
                            rs.getString("password")
                    );
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error retrieving customer: " + e.getMessage(), e
            );
        }

        return null;
    }
    @Override
    public boolean updateCustomer(Customer customer) {

        String sql = """
            UPDATE customer
            SET first_name = ?,
                last_name = ?,
                email = ?,
                mobile_number = ?
            WHERE customer_id = ?
            """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setString(1, customer.getFirst_name());
            ps.setString(2, customer.getLast_name());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getMobile_number());
            ps.setInt(5, customer.getCustomer_id());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error updating customer: " + e.getMessage(), e
            );
        }
    }

    @Override
    public boolean deleteCustomer(int customerId) {

        String sql = "DELETE FROM customer WHERE customer_id = ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setInt(1, customerId);

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;

        } catch (SQLException e) {

            if (e.getErrorCode() == 1451) {
                System.out.println(
                        "Cannot delete customer. Related records exist."
                );
            } else {
                System.out.println(
                        "Error deleting customer: " + e.getMessage()
                );
            }

            return false;
        }
    }


    @Override
    public int[] addCustomersBatch(List<Customer> customers) {

        String sql = """
            INSERT INTO customer
            (first_name, last_name, email, mobile_number, password)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            for (Customer customer : customers) {

                ps.setString(1, customer.getFirst_name());
                ps.setString(2, customer.getLast_name());
                ps.setString(3, customer.getEmail());
                ps.setString(4, customer.getMobile_number());
                ps.setString(5, customer.getPassword());

                ps.addBatch();
            }

            return ps.executeBatch();

        } catch (SQLIntegrityConstraintViolationException e) {

            System.out.println(
                    "Batch failed: Duplicate email or mobile number."
            );

            return new int[0];

        } catch (SQLException e) {

            System.out.println(
                    "Batch insertion failed: " + e.getMessage()
            );

            return new int[0];
        }
    }


}
