package dao;

import model.Customer;

import java.util.List;

/**
 * Author  : Pawan Kumar
 * Date    : 30-11-2026
 * Time    : 21:45
 * Project : FoodDeliveryJDBC
 *
 */
public interface CustomerDAO {

    boolean addCustomer(Customer customer);

    List<Customer> getAllCustomers();

    Customer getCustomerById(int customerId);

    boolean updateCustomer(Customer customer);

    boolean deleteCustomer(int customerId);

    int[] addCustomersBatch(List<Customer> customers);

}
