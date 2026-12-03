package com.delivery.food.DAO;

import com.delivery.food.Model.Customer;
import java.sql.SQLException;
import java.util.List;

public interface CustomerDAO {

    boolean addCustomer(Customer customer) throws SQLException;

    List<Customer> getAllCustomers() throws SQLException;

    Customer getCustomerById(int customerId) throws SQLException;

    boolean updateCustomer(Customer customer) throws SQLException;

    boolean deleteCustomer(int customerId) throws SQLException;

    List<Customer> getCustomersByActiveStatus(boolean active)
            throws SQLException;

    int[] updateCustomerStatusBatch(
            List<Integer> customerIds,
            boolean active
    ) throws SQLException;
}