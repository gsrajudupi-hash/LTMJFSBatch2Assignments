import dao.CustomerDAO;
import dao.CustomerDAOImpl;
import dao.OrderDAO;
import dao.OrderDAOImpl;
import model.Customer;
import model.OrderDetails;
import service.CustomerService;
import service.OrderService;
import util.DBConnection;

import java.sql.Connection;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Author  : Pawan Kumar
 * Date    : 29-11-2026
 * Time    : 13:17
 * Project : Default (Template) Project
 *
 *///TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        CustomerDAO customerDAO=new CustomerDAOImpl();
        CustomerService customerService=new CustomerService(customerDAO);

        List<Customer> customers =
                customerService.getAllCustomers();

        customers.forEach(System.out::println);


        System.out.println("Enter Customer ID:");

        Scanner sc = new Scanner(System.in);
        int customerId = sc.nextInt();

        Customer customer =
                customerService.getCustomerById(customerId);

        if (customer != null) {
            System.out.println(customer);
        } else {
            System.out.println("Customer not found");
        }

        Customer customer1 = customerService.getCustomerById(1);

        if (customer1 != null) {

            customer1.setFirst_name("Rahul");
            customer1.setLast_name("Kumar");
            customer1.setEmail("rahul.updated@gmail.com");
            customer1.setMobile_number("9876500099");

            boolean updated = customerService.updateCustomer(customer1);

            if (updated) {
                System.out.println("Customer updated successfully");
            } else {
                System.out.println("Customer update failed");
            }

        } else {
            System.out.println("Customer not found");
        }


        System.out.println("Enter Customer ID to delete:");
        int customerId1 = sc.nextInt();

        boolean deleted = customerService.deleteCustomer(customerId1);

        if (deleted) {
            System.out.println("Customer deleted successfully");
        } else {
            System.out.println(
                    "Customer not found or cannot be deleted"
            );
        }

        OrderDAO orderDAO = new OrderDAOImpl();

        OrderService orderService =
                new OrderService(orderDAO);

        List<OrderDetails> orderDetails =
                orderService.getOrderDetails();

        orderDetails.forEach(System.out::println);


        System.out.println("---------------------------------");

        System.out.println("Restaurant Revenue Report:");

        Map<String, Double> revenue =
                orderService.getRestaurantRevenue();

        revenue.forEach((restaurant, amount) ->
                System.out.println(
                        restaurant + " : ₹" + amount
                )
        );

        System.out.println("---------------------------------");

        System.out.println("Customer Order History:");

        orderService.getCustomerOrderHistory(1);

        System.out.println("---------------------------------");

        System.out.println("Restaurant Revenue Using Stored Procedure:");

        orderService.getRestaurantRevenueProcedure();

        System.out.println("---------------------------------");

        boolean placed = orderService.placeOrder(
                1,  // Customer ID
                1,  // Restaurant ID
                1,  // Address ID
                1,  // Food Item ID
                2   // Quantity
        );

        System.out.println("Order transaction result: " + placed);

        System.out.println("---------------------------------");
        List<Customer> customers2 = List.of(

                new Customer(
                        6,
                        "Ravi",
                        "Kumar",
                        "ravi.batch@example.com",
                        "9999900001",
                        "demo_hash_1"
                ),

                new Customer(
                        7,
                        "Sneha",
                        "Reddy",
                        "sneha.batch@example.com",
                        "9999900002",
                        "demo_hash_2"
                ),

                new Customer(
                        8,
                        "Arun",
                        "Sharma",
                        "arun.batch@example.com",
                        "9999900003",
                        "demo_hash_3"
                )
        );

        int[] results =
                customerService.addCustomersBatch(customers);

        System.out.println(
                "Batch executed. Results: "
                        + Arrays.toString(results)
        );


        System.out.println("---------------------------------");

        boolean running = true;

        while (running) {

            System.out.println("""
                    
                    =====================================
                         FOOD DELIVERY JDBC APPLICATION
                    =====================================
                    1. Add Customer
                    2. View All Customers
                    3. Find Customer By ID
                    4. Update Customer
                    5. Delete Customer
                    6. View Order Details
                    7. Restaurant Revenue Report
                    8. Customer Order History Procedure
                    9. Restaurant Revenue Procedure
                    10. Place Order (JDBC Transaction)
                    11. Batch Insert Customers
                    12. Exit
                    
                    Enter your choice:
                    """);

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1 -> {
                        System.out.println("Enter Id:");
                        int id = sc.nextInt();

                        System.out.println("Enter First Name:");
                        String firstName = sc.nextLine();

                        System.out.println("Enter Last Name:");
                        String lastName = sc.nextLine();

                        System.out.println("Enter Email:");
                        String email = sc.nextLine();

                        System.out.println("Enter Mobile Number:");
                        String mobile = sc.nextLine();

                        System.out.println("Enter Password:");
                        String password = sc.nextLine();

                        Customer customer3 = new Customer(
                                id, firstName, lastName, email, mobile, password
                        );

                        boolean added = customerService.addCustomer(customer3);
                        System.out.println(added
                                ? "Customer added successfully"
                                : "Customer insertion failed");
                    }

                    case 2 -> {
                        customerService.getAllCustomers()
                                .forEach(System.out::println);
                    }

                    case 3 -> {
                        System.out.println("Enter Customer ID:");
                        int id = Integer.parseInt(sc.nextLine());

                        Customer customer4 = customerService.getCustomerById(id);
                        System.out.println(customer4 != null
                                ? customer4
                                : "Customer not found");
                    }

                    case 4 -> {
                        System.out.println("Enter Customer ID:");
                        int id = Integer.parseInt(sc.nextLine());

                        Customer customer5 = customerService.getCustomerById(id);

                        if (customer5 == null) {
                            System.out.println("Customer not found");
                            break;
                        }

                        System.out.println("Enter New First Name:");
                        customer5.setFirst_name(sc.nextLine());

                        System.out.println("Enter New Last Name:");
                        customer5.setLast_name(sc.nextLine());

                        System.out.println("Enter New Email:");
                        customer5.setEmail(sc.nextLine());

                        System.out.println("Enter New Mobile:");
                        customer5.setMobile_number(sc.nextLine());

                        boolean updated = customerService.updateCustomer(customer5);
                        System.out.println(updated
                                ? "Customer updated successfully"
                                : "Update failed");
                    }

                    case 5 -> {
                        System.out.println("Enter Customer ID:");
                        int id = Integer.parseInt(sc.nextLine());

                        boolean deleted1 = customerService.deleteCustomer(id);
                        System.out.println(deleted1
                                ? "Customer deleted successfully"
                                : "Customer not found or related records exist");
                    }

                    case 6 -> {
                        List<OrderDetails> details =
                                orderService.getOrderDetails();

                        details.forEach(System.out::println);
                    }

                    case 7 -> {
                        Map<String, Double> revenue1 =
                                orderService.getRestaurantRevenue();

                        revenue1.forEach((name, amount) ->
                                System.out.println(name + " : " + amount));
                    }

                    case 8 -> {
                        System.out.println("Enter Customer ID:");
                        int id = Integer.parseInt(sc.nextLine());

                        orderService.getCustomerOrderHistory(id);
                    }

                    case 9 -> {
                        orderService.getRestaurantRevenueProcedure();
                    }

                    case 10 -> {
                        System.out.println("Enter Customer ID:");
                        int customerId2 = Integer.parseInt(sc.nextLine());

                        System.out.println("Enter Restaurant ID:");
                        int restaurantId = Integer.parseInt(sc.nextLine());

                        System.out.println("Enter Address ID:");
                        int addressId = Integer.parseInt(sc.nextLine());

                        System.out.println("Enter Food Item ID:");
                        int foodItemId = Integer.parseInt(sc.nextLine());

                        System.out.println("Enter Quantity:");
                        int quantity = Integer.parseInt(sc.nextLine());

                        boolean placed1 = orderService.placeOrder(
                                customerId2,
                                restaurantId,
                                addressId,
                                foodItemId,
                                quantity
                        );

                        System.out.println(placed1
                                ? "Order transaction completed"
                                : "Order transaction failed");
                    }

                    case 11 -> {
                        System.out.println("Enter number of customers:");
                        int count = Integer.parseInt(sc.nextLine());

                        if (count <= 0) {
                            System.out.println("Count must be positive.");
                            break;
                        }

                        List<Customer> batch = new java.util.ArrayList<>();

                        for (int i = 0; i < count; i++) {
                            System.out.println("Customer " + (i + 1));

                            System.out.println("Customer id:");
                            int customerId3 = Integer.parseInt(sc.nextLine());

                            System.out.println("First Name:");
                            String firstName = sc.nextLine();

                            System.out.println("Last Name:");
                            String lastName = sc.nextLine();

                            System.out.println("Email:");
                            String email = sc.nextLine();

                            System.out.println("Mobile:");
                            String mobile = sc.nextLine();

                            System.out.println("Password:");
                            String password = sc.nextLine();

                            batch.add(new Customer(
                                    customerId3, firstName, lastName, email, mobile, password
                            ));
                        }

                        int[] results1 =
                                customerService.addCustomersBatch(batch);

                        System.out.println(
                                "Batch results: "
                                        + java.util.Arrays.toString(results1)
                        );
                    }

                    case 12 -> {
                        running = false;
                        System.out.println("Exiting Food Delivery JDBC Application.");
                    }

                    default -> System.out.println("Invalid menu choice.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid numeric input.");
            } catch (RuntimeException e) {
                System.out.println("Operation failed: " + e.getMessage());
            }
        }


    }





}