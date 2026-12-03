package com.delivery.food.service;

import com.delivery.food.DAO.CustomerDAO;
import com.delivery.food.DAO.CustomerDAOImpl;
import com.delivery.food.Model.Customer;
import java.sql.SQLException;
import java.util.List;

public class CustomerServiceImpl implements CustomerService {

    private final CustomerDAO customerDAO;

    public CustomerServiceImpl() {
        this.customerDAO = new CustomerDAOImpl();
    }

    @Override
    public boolean addCustomer(Customer customer) throws SQLException {

        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        if (customer.getFirstName() == null ||
                customer.getFirstName().isBlank()) {
            throw new IllegalArgumentException("First name cannot be empty");
        }

        if (customer.getLastName() == null ||
                customer.getLastName().isBlank()) {
            throw new IllegalArgumentException("Last name cannot be empty");
        }

        if (customer.getEmail() == null ||
                customer.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }

        if (customer.getMobile() == null ||
                customer.getMobile().isBlank()) {
            throw new IllegalArgumentException("Mobile cannot be empty");
        }

        if (customer.getPasswordHash() == null ||
                customer.getPasswordHash().isBlank()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        return customerDAO.addCustomer(customer);
    }

    @Override
    public List<Customer> getAllCustomers() throws SQLException {
        return customerDAO.getAllCustomers();
    }

    @Override
    public Customer getCustomerById(int customerId)
            throws SQLException {

        if (customerId <= 0) {
            throw new IllegalArgumentException(
                    "Customer ID must be greater than 0"
            );
        }

        Customer customer =
                customerDAO.getCustomerById(customerId);

        if (customer == null) {
            throw new IllegalArgumentException(
                    "Customer not found with ID: " + customerId
            );
        }

        return customer;
    }

    @Override
    public boolean updateCustomer(Customer customer) throws SQLException {

        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        if (customer.getCustomerId() <= 0) {
            throw new IllegalArgumentException(
                    "Invalid customer ID"
            );
        }

        return customerDAO.updateCustomer(customer);
    }

    @Override
    public boolean deleteCustomer(int customerId) throws SQLException {

        if (customerId <= 0) {
            throw new IllegalArgumentException(
                    "Customer ID must be greater than 0"
            );
        }

        return customerDAO.deleteCustomer(customerId);
    }

    @Override
    public List<Customer> getCustomersByActiveStatus(boolean active) throws SQLException {
        return customerDAO.getCustomersByActiveStatus(active);
    }

    @Override
    public int[] updateCustomerStatusBatch(
            List<Integer> customerIds,
            boolean active) throws SQLException {

        if (customerIds == null || customerIds.isEmpty()) {
            throw new IllegalArgumentException(
                    "Customer ID list cannot be empty"
            );
        }

        for (Integer customerId : customerIds) {

            if (customerId == null || customerId <= 0) {
                throw new IllegalArgumentException(
                        "Customer IDs must be greater than 0"
                );
            }
        }

        return customerDAO.updateCustomerStatusBatch(
                customerIds,
                active
        );
    }
}