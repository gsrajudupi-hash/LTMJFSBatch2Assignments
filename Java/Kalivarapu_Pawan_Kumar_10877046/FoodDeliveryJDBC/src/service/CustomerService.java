package service;

import dao.CustomerDAO;
import model.Customer;

import java.util.List;

/**
 * Author  : Pawan Kumar
 * Date    : 30-11-2026
 * Time    : 22:22
 * Project : FoodDeliveryJDBC
 *
 */
public class CustomerService {

    private final CustomerDAO customerDAO;



    public CustomerService(CustomerDAO customerDAO) {
        this.customerDAO = customerDAO;
    }



    public boolean addCustomer(Customer customer) {
        if(customer== null){
            throw new IllegalArgumentException("Customer is null");
        }
        return customerDAO.addCustomer(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerDAO.getAllCustomers();
    }

    public Customer getCustomerById(int customerId) {

        if (customerId <= 0) {
            throw new IllegalArgumentException(
                    "Customer ID must be positive"
            );
        }

        return customerDAO.getCustomerById(customerId);
    }

    public boolean updateCustomer(Customer customer) {

        if (customer == null || customer.getCustomer_id() <= 0) {
            throw new IllegalArgumentException(
                    "Invalid customer details"
            );
        }

        return customerDAO.updateCustomer(customer);
    }

    public boolean deleteCustomer(int customerId) {

        if (customerId <= 0) {
            throw new IllegalArgumentException(
                    "Customer ID must be positive"
            );
        }

        return customerDAO.deleteCustomer(customerId);
    }

    public int[] addCustomersBatch(List<Customer> customers) {

        if (customers == null || customers.isEmpty()) {
            throw new IllegalArgumentException(
                    "Customer list cannot be empty"
            );
        }

        return customerDAO.addCustomersBatch(customers);
    }



}
