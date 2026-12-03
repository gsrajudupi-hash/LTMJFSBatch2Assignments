package com.delivery.food;

import com.delivery.food.Model.Customer;
import com.delivery.food.Model.Order;
import com.delivery.food.Model.OrderDetails;
import com.delivery.food.Model.OrderItem;
import com.delivery.food.Model.RestaurantReport;
import com.delivery.food.service.CustomerService;
import com.delivery.food.service.CustomerServiceImpl;
import com.delivery.food.service.OrderService;
import com.delivery.food.service.OrderServiceImpl;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FoodDeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);

    private static final CustomerService customerService =
            new CustomerServiceImpl();

    private static final OrderService orderService =
            new OrderServiceImpl();

    public static void main(String[] args) {

        int choice;
        do {
            printMenu();
            System.out.print("Enter your choice: ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        addCustomer();
                        break;

                    case 2:
                        viewAllCustomers();
                        break;

                    case 3:
                        findCustomerById();
                        break;

                    case 4:
                        updateCustomer();
                        break;

                    case 5:
                        deleteCustomer();
                        break;

                    case 6:
                        viewCustomersByStatus();
                        break;

                    case 7:
                        viewOrderDetails();
                        break;

                    case 8:
                        viewRestaurantReport();
                        break;

                    case 9:
                        customerOrdersProcedure();
                        break;

                    case 10:
                        restaurantRevenueProcedure();
                        break;

                    case 11:
                        placeOrder();
                        break;

                    case 12:
                        batchUpdateCustomerStatus();
                        break;

                    case 0:
                        System.out.println(
                                "Exiting Food Delivery Management System."
                        );
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number."
                );
                choice = -1;

            } catch (IllegalArgumentException e) {

                System.out.println(
                        "Invalid input: " + e.getMessage()
                );
                choice = -1;

            } catch (SQLException e) {
                handleSQLException(e);
                choice = -1;
            }
            System.out.println();
        } while (choice != 0);

        scanner.close();
    }

    private static void printMenu() {

        System.out.println(
                "================================================"
        );

        System.out.println(
                "       FOOD DELIVERY MANAGEMENT SYSTEM"
        );

        System.out.println(
                "================================================"
        );

        System.out.println("1.  Add Customer");
        System.out.println("2.  View All Customers");
        System.out.println("3.  Find Customer by ID");
        System.out.println("4.  Update Customer");
        System.out.println("5.  Delete Customer");
        System.out.println("6.  View Active/Inactive Customers");
        System.out.println("7.  View Complete Order Details");
        System.out.println("8.  Restaurant-wise Revenue Report");
        System.out.println(
                "9.  Customer Orders - Stored Procedure"
        );

        System.out.println(
                "10. Restaurant Revenue - Stored Procedure"
        );

        System.out.println(
                "11. Place Order - Transaction"
        );

        System.out.println(
                "12. Batch Update Customer Status"
        );

        System.out.println("0.  Exit");
        System.out.println(
                "================================================"
        );
    }

    // --------------------------------------------------
    // 1. ADD CUSTOMER
    // --------------------------------------------------

    private static void addCustomer() throws SQLException {

        System.out.println("\n--- Add Customer ---");

        System.out.print("First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Mobile: ");
        String mobile = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        Customer customer = new Customer(
                firstName,
                lastName,
                email,
                mobile,
                password
        );

        boolean inserted =
                customerService.addCustomer(customer);

        if (inserted) {
            System.out.println(
                    "Customer added successfully."
            );
        } else {
            System.out.println(
                    "Customer could not be added."
            );
        }
    }

    // --------------------------------------------------
    // 2. VIEW ALL CUSTOMERS
    // --------------------------------------------------

    private static void viewAllCustomers()
            throws SQLException {

        System.out.println("\n--- All Customers ---");

        List<Customer> customers =
                customerService.getAllCustomers();

        if (customers.isEmpty()) {

            System.out.println("No customers found.");
            return;
        }

        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }

    // --------------------------------------------------
    // 3. FIND CUSTOMER
    // --------------------------------------------------

    private static void findCustomerById()
            throws SQLException {

        System.out.print("Enter Customer ID: ");

        int customerId =
                Integer.parseInt(scanner.nextLine());

        Customer customer =
                customerService.getCustomerById(customerId);

        System.out.println(customer);
    }

    // --------------------------------------------------
    // 4. UPDATE CUSTOMER
    // --------------------------------------------------

    private static void updateCustomer()
            throws SQLException {

        System.out.print("Enter Customer ID: ");

        int customerId =
                Integer.parseInt(scanner.nextLine());

        // Retrieve existing customer first.
        Customer customer =
                customerService.getCustomerById(customerId);

        System.out.println(
                "Current customer: " + customer
        );

        System.out.print("New First Name: ");
        customer.setFirstName(scanner.nextLine());

        System.out.print("New Last Name: ");
        customer.setLastName(scanner.nextLine());

        System.out.print("New Email: ");
        customer.setEmail(scanner.nextLine());

        System.out.print("New Mobile: ");
        customer.setMobile(scanner.nextLine());

        System.out.print(
                "Active? (true/false): "
        );

        customer.setActive(
                Boolean.parseBoolean(scanner.nextLine())
        );

        boolean updated =
                customerService.updateCustomer(customer);

        if (updated) {
            System.out.println(
                    "Customer updated successfully."
            );
        } else {
            System.out.println(
                    "Customer could not be updated."
            );
        }
    }

    // --------------------------------------------------
    // 5. DELETE CUSTOMER
    // --------------------------------------------------

    private static void deleteCustomer()
            throws SQLException {

        System.out.print("Enter Customer ID: ");

        int customerId =
                Integer.parseInt(scanner.nextLine());

        boolean deleted =
                customerService.deleteCustomer(customerId);

        if (deleted) {

            System.out.println(
                    "Customer deleted successfully."
            );

        } else {

            System.out.println(
                    "Customer not found."
            );
        }
    }

    // --------------------------------------------------
    // 6. PARAMETERIZED QUERY
    // --------------------------------------------------

    private static void viewCustomersByStatus()
            throws SQLException {

        System.out.print(
                "Enter status (true = active, false = inactive): "
        );

        boolean active =
                Boolean.parseBoolean(scanner.nextLine());

        List<Customer> customers =
                customerService
                        .getCustomersByActiveStatus(active);

        if (customers.isEmpty()) {

            System.out.println(
                    "No matching customers found."
            );

            return;
        }

        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }

    // --------------------------------------------------
    // 7. JOIN QUERY
    // --------------------------------------------------

    private static void viewOrderDetails()
            throws SQLException {

        List<OrderDetails> orders =
                orderService.getOrderDetails();

        if (orders.isEmpty()) {

            System.out.println(
                    "No orders found."
            );

            return;
        }

        for (OrderDetails order : orders) {

            System.out.println(
                    "--------------------------------"
            );

            System.out.println(
                    "Order ID       : " +
                            order.getOrderId()
            );

            System.out.println(
                    "Customer       : " +
                            order.getCustomerName()
            );

            System.out.println(
                    "Customer Email : " +
                            order.getCustomerEmail()
            );

            System.out.println(
                    "Restaurant     : " +
                            order.getRestaurantName()
            );

            System.out.println(
                    "Amount         : " +
                            order.getTotalAmount()
            );

            System.out.println(
                    "Status         : " +
                            order.getOrderStatus()
            );

            System.out.println(
                    "Order Date     : " +
                            order.getOrderDate()
            );
        }
    }

    // --------------------------------------------------
    // 8. AGGREGATE QUERY
    // --------------------------------------------------

    private static void viewRestaurantReport()
            throws SQLException {

        List<RestaurantReport> reports =
                orderService.getRestaurantReport();

        if (reports.isEmpty()) {

            System.out.println(
                    "No restaurant data found."
            );

            return;
        }

        for (RestaurantReport report : reports) {

            System.out.println(
                    "--------------------------------"
            );

            System.out.println(
                    "Restaurant ID   : " +
                            report.getRestaurantId()
            );

            System.out.println(
                    "Restaurant Name : " +
                            report.getRestaurantName()
            );

            System.out.println(
                    "Total Orders    : " +
                            report.getTotalOrders()
            );

            System.out.println(
                    "Total Revenue   : " +
                            report.getTotalRevenue()
            );
        }
    }

    // --------------------------------------------------
    // 9. STORED PROCEDURE 1
    // --------------------------------------------------

    private static void customerOrdersProcedure()
            throws SQLException {

        System.out.print("Enter Customer ID: ");

        int customerId =
                Integer.parseInt(scanner.nextLine());

        List<OrderDetails> orders =
                orderService.getCustomerOrders(customerId);

        if (orders.isEmpty()) {

            System.out.println(
                    "No orders found for this customer."
            );

            return;
        }

        for (OrderDetails order : orders) {

            System.out.println(
                    "--------------------------------"
            );

            System.out.println(
                    "Order ID   : " +
                            order.getOrderId()
            );

            System.out.println(
                    "Customer   : " +
                            order.getCustomerName()
            );

            System.out.println(
                    "Restaurant : " +
                            order.getRestaurantName()
            );

            System.out.println(
                    "Amount     : " +
                            order.getTotalAmount()
            );

            System.out.println(
                    "Status     : " +
                            order.getOrderStatus()
            );
        }
    }

    // --------------------------------------------------
    // 10. STORED PROCEDURE 2
    // --------------------------------------------------

    private static void restaurantRevenueProcedure()
            throws SQLException {

        System.out.print("Enter Restaurant ID: ");

        int restaurantId =
                Integer.parseInt(scanner.nextLine());

        RestaurantReport report =
                orderService
                        .getRestaurantRevenue(restaurantId);

        if (report == null) {

            System.out.println(
                    "Restaurant not found."
            );

            return;
        }

        System.out.println(
                "Restaurant : " +
                        report.getRestaurantName()
        );

        System.out.println(
                "Orders     : " +
                        report.getTotalOrders()
        );

        System.out.println(
                "Revenue    : " +
                        report.getTotalRevenue()
        );
    }

    // --------------------------------------------------
    // 11. TRANSACTION
    // --------------------------------------------------

    private static void placeOrder()
            throws SQLException {

        System.out.println("\n--- Place Order ---");

        Order order = new Order();

        System.out.print("Customer ID: ");

        order.setCustomerId(
                Integer.parseInt(scanner.nextLine())
        );

        System.out.print("Restaurant ID: ");

        order.setRestaurantId(
                Integer.parseInt(scanner.nextLine())
        );

        System.out.print("Address Line 1: ");
        order.setDeliveryAddressLine1(
                scanner.nextLine()
        );

        System.out.print(
                "Address Line 2 (optional): "
        );

        String line2 = scanner.nextLine();

        if (!line2.isBlank()) {
            order.setDeliveryAddressLine2(line2);
        }

        System.out.print("City: ");
        order.setDeliveryCity(scanner.nextLine());

        System.out.print("State: ");
        order.setDeliveryState(scanner.nextLine());

        System.out.print("Pincode: ");
        order.setDeliveryPincode(scanner.nextLine());

        System.out.print("Delivery Charge: ");

        BigDecimal deliveryCharge =
                new BigDecimal(scanner.nextLine());

        System.out.print("Discount Amount: ");

        BigDecimal discount =
                new BigDecimal(scanner.nextLine());

        System.out.print(
                "How many different food items? "
        );

        int numberOfItems =
                Integer.parseInt(scanner.nextLine());

        if (numberOfItems <= 0) {
            throw new IllegalArgumentException(
                    "Order must contain at least one item"
            );
        }

        List<OrderItem> orderItems =
                new ArrayList<>();

        BigDecimal subtotal = BigDecimal.ZERO;

        for (int i = 1; i <= numberOfItems; i++) {

            System.out.println(
                    "\nFood Item " + i
            );

            System.out.print("Menu Item ID: ");

            int menuItemId =
                    Integer.parseInt(scanner.nextLine());

            System.out.print("Food Name: ");

            String foodName =
                    scanner.nextLine();

            System.out.print("Quantity: ");

            int quantity =
                    Integer.parseInt(scanner.nextLine());

            if (quantity <= 0) {
                throw new IllegalArgumentException(
                        "Quantity must be greater than 0"
                );
            }

            System.out.print("Price: ");

            BigDecimal price =
                    new BigDecimal(scanner.nextLine());

            if (price.signum() < 0) {
                throw new IllegalArgumentException(
                        "Price cannot be negative"
                );
            }

            BigDecimal itemTotal =
                    price.multiply(
                            BigDecimal.valueOf(quantity)
                    );

            subtotal =
                    subtotal.add(itemTotal);

            OrderItem item =
                    new OrderItem(
                            menuItemId,
                            foodName,
                            quantity,
                            price,
                            itemTotal
                    );

            orderItems.add(item);
        }

        BigDecimal totalAmount =
                subtotal
                        .add(deliveryCharge)
                        .subtract(discount);

        if (totalAmount.signum() < 0) {
            throw new IllegalArgumentException(
                    "Total amount cannot be negative"
            );
        }

        order.setSubtotal(subtotal);
        order.setDeliveryCharge(deliveryCharge);
        order.setDiscountAmount(discount);
        order.setTotalAmount(totalAmount);
        order.setOrderStatus("PLACED");

        boolean placed =
                orderService.placeOrder(
                        order,
                        orderItems
                );

        if (placed) {

            System.out.println(
                    "Order placed successfully."
            );

            System.out.println(
                    "Generated Order ID: " +
                            order.getOrderId()
            );

            System.out.println(
                    "Subtotal: " + subtotal
            );

            System.out.println(
                    "Final Amount: " + totalAmount
            );
        }
    }

    // --------------------------------------------------
    // 12. BATCH PROCESSING
    // --------------------------------------------------

    private static void batchUpdateCustomerStatus()
            throws SQLException {

        System.out.print(
                "Enter Customer IDs separated by commas: "
        );

        String input = scanner.nextLine();

        String[] ids = input.split(",");

        List<Integer> customerIds =
                new ArrayList<>();

        for (String id : ids) {

            customerIds.add(
                    Integer.parseInt(id.trim())
            );
        }

        System.out.print(
                "Set active status (true/false): "
        );

        boolean active =
                Boolean.parseBoolean(scanner.nextLine());

        int[] results =
                customerService
                        .updateCustomerStatusBatch(
                                customerIds,
                                active
                        );

        int affected = 0;

        for (int result : results) {

            if (result > 0) {
                affected++;
            }
        }

        System.out.println(
                "Batch completed."
        );

        System.out.println(
                "Requested customers: " +
                        customerIds.size()
        );

        System.out.println(
                "Customers affected: " +
                        affected
        );
    }

    // --------------------------------------------------
    // SQL EXCEPTION HANDLING
    // --------------------------------------------------

    private static void handleSQLException(
            SQLException e) {

        String sqlState = e.getSQLState();

        System.out.println("\nDatabase operation failed.");

        if (sqlState != null &&
                sqlState.startsWith("23")) {

            System.out.println(
                    "Constraint violation."
            );

            System.out.println(
                    "This may be caused by a duplicate " +
                            "email/mobile or invalid foreign key."
            );

        } else if (sqlState != null &&
                sqlState.startsWith("08")) {

            System.out.println(
                    "Unable to connect to the database."
            );

            System.out.println(
                    "Check MySQL server and connection settings."
            );

        } else {

            System.out.println(
                    "SQL error: " + e.getMessage()
            );
        }

        System.out.println(
                "SQL State: " + e.getSQLState()
        );

        System.out.println(
                "Error Code: " + e.getErrorCode()
        );
    }
}