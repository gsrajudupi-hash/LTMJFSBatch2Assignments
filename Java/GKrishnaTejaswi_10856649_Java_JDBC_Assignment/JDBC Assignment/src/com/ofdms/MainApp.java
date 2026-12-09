package com.ofdms;

import com.ofdms.model.Customer;

import com.ofdms.service.CustomerService;

import com.ofdms.service.OrderService;

import com.ofdms.service.RestaurantService;

import java.math.BigDecimal;

import java.util.List;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create Service objects

        CustomerService customerService = new CustomerService();

        RestaurantService restaurantService = new RestaurantService();

        OrderService orderService = new OrderService();

        while (true) {

            System.out.println("\n=================================================");

            System.out.println("     ONLINE FOOD DELIVERY MANAGEMENT SYSTEM");

            System.out.println("=================================================");

            System.out.println("1.  Add Customer");

            System.out.println("2.  View All Customers");

            System.out.println("3.  Find Customer by ID");

            System.out.println("4.  Update Customer");

            System.out.println("5.  Delete Customer");

            System.out.println("6.  View Active Restaurants");

            System.out.println("7.  Restaurant Menu Count (JOIN)");

            System.out.println("8.  Restaurant Sales Report (Aggregate)");

            System.out.println("9.  Place Order (Transaction)");

            System.out.println("10. Get Customer Orders (Stored Procedure)");

            System.out.println("11. Update Order Status (Stored Procedure)");

            System.out.println("12. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            sc.nextLine(); // consume newline

            try {

                switch (choice) {

                    case 1 -> { // Add Customer

                        System.out.print("Name: ");

                        String name = sc.nextLine();

                        System.out.print("Email: ");

                        String email = sc.nextLine();

                        System.out.print("Mobile: ");

                        String mobile = sc.nextLine();

                        Customer customer = new Customer(0, name, email, mobile, true);

                        boolean result = customerService.addCustomer(customer);

                        System.out.println(result ? "Customer added successfully!" : "Failed to add customer.");

                    }

                    case 2 -> { // View All Customers

                        List<Customer> customers = customerService.getAll();

                        if (customers.isEmpty()) {

                            System.out.println("No customers found.");

                        } else {

                            customers.forEach(System.out::println);

                        }

                    }

                    case 3 -> { // Find Customer

                        System.out.print("Enter Customer ID: ");

                        int id = sc.nextInt();

                        Customer customer = customerService.find(id);

                        System.out.println(customer != null ? customer : "Customer not found.");

                    }

                    case 4 -> { // Update Customer

                        System.out.print("Enter Customer ID to update: ");

                        int id = sc.nextInt();

                        sc.nextLine();

                        Customer customer = customerService.find(id);

                        if (customer == null) {

                            System.out.println("Customer not found.");

                            break;

                        }

                        System.out.print("New Name: ");

                        customer.setName(sc.nextLine());

                        System.out.print("New Email: ");

                        customer.setEmail(sc.nextLine());

                        System.out.print("New Mobile: ");

                        customer.setMobile(sc.nextLine());

                        boolean updated = customerService.update(customer);

                        System.out.println(updated ? "Customer updated successfully!" : "Update failed.");

                    }

                    case 5 -> { // Delete Customer

                        System.out.print("Enter Customer ID to delete: ");

                        int id = sc.nextInt();

                        boolean deleted = customerService.delete(id);

                        System.out.println(deleted ? "Customer deleted successfully!" : "Delete failed (maybe foreign key constraint).");

                    }

                    case 6 -> { // View Active Restaurants

                        restaurantService.getAllActiveRestaurants()

                                .forEach(System.out::println);

                    }

                    case 7 -> { // JOIN

                        restaurantService.showRestaurantWithMenuCount();

                    }

                    case 8 -> { // Aggregate

                        restaurantService.showRestaurantSales();

                    }

                    case 9 -> { // Transaction - Place Order

                        System.out.print("Customer ID: ");

                        int customerId = sc.nextInt();

                        System.out.print("Restaurant ID: ");

                        int restaurantId = sc.nextInt();

                        System.out.print("Address ID: ");

                        int addressId = sc.nextInt();

                        System.out.print("Amount: ");

                        BigDecimal amount = sc.nextBigDecimal();

                        boolean placed = orderService.placeOrder(customerId, restaurantId, addressId, amount);

                        System.out.println(placed ? "Order placed successfully!" : "Order placement failed.");

                    }

                    case 10 -> { // Stored Procedure 1

                        System.out.print("Enter Customer ID: ");

                        int customerId = sc.nextInt();

                        orderService.getCustomerOrders(customerId);

                    }

                    case 11 -> { // Stored Procedure 2

                        System.out.print("Enter Order ID: ");

                        int orderId = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter New Status: ");

                        String status = sc.nextLine();

                        orderService.updateOrderStatus(orderId, status);

                    }

                    case 12 -> {

                        System.out.println("Thank you! Exiting...");

                        sc.close();

                        return;

                    }

                    default -> System.out.println("Invalid choice! Please try again.");

                }

            } catch (Exception e) {

                System.err.println("Error occurred: " + e.getMessage());

            }

        }

    }

}
 