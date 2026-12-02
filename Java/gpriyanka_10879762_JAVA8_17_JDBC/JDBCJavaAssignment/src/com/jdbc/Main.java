package com.jdbc;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.jdbc.exception.RecordNotFoundException;
import com.jdbc.exception.ServiceException;
import com.jdbc.exception.ValidationException;
import com.jdbc.model.Customer;
import com.jdbc.model.MenuItem;
import com.jdbc.model.Views.CustomerOrderSummary;
import com.jdbc.model.Views.MenuItemView;
import com.jdbc.model.Views.OrderDetail;
import com.jdbc.model.Views.OrderLine;
import com.jdbc.model.Views.OrderRow;
import com.jdbc.model.Views.RollbackResult;
import com.jdbc.service.CustomerService;
import com.jdbc.service.MenuService;
import com.jdbc.service.OrderService;
import com.jdbc.service.ProcedureService;
import com.jdbc.service.ReportService;
import com.jdbc.util.DBConnection;
import com.jdbc.util.InputUtil;
import com.jdbc.util.SqlErrorTranslator;

public class Main {

	private static final CustomerService customers = new CustomerService();
	private static final MenuService menus = new MenuService();
	private static final OrderService orders = new OrderService();
	private static final ReportService reports = new ReportService();
	private static final ProcedureService procedures = new ProcedureService();

	public static void main(String[] args) {
		System.out.println("Connecting to MySQL ...");
		try {
			System.out.println("Connected to " + DBConnection.testConnection());
		} catch (SQLException e) {
			System.out.println("[FATAL] " + SqlErrorTranslator.friendlyMessage(e));
			System.out.println("        Details: " + e.getMessage());
			return;
		}

		boolean running = true;
		while (running) {
			printMenu();
			int choice = InputUtil.readInt("Enter your choice: ");
			try {
				running = dispatch(choice);
			} catch (RecordNotFoundException e) {
				System.out.println("[NOT FOUND] " + e.getMessage());
			} catch (ValidationException e) {
				System.out.println("[INVALID INPUT] " + e.getMessage());
			} catch (ServiceException e) {
				System.out.println("[ERROR] " + e.getMessage());
				if (e.getCause() != null) {
					System.out.println("        Details: " + e.getCause().getMessage());
				}
			} catch (RuntimeException e) {
				System.out.println("[UNEXPECTED ERROR] " + e);
			}
		}
	}

	private static void printMenu() {
		System.out.println();
		System.out.println("=================================================");
		System.out.println("   ONLINE FOOD DELIVERY MANAGEMENT SYSTEM");
		System.out.println("=================================================");
		System.out.println(" CUSTOMERS");
		System.out.println("   1. Add Customer              2. View All Customers");
		System.out.println("   3. Find Customer by ID       4. Search Customers by Name");
		System.out.println("   5. Update Customer           6. Delete Customer");
		System.out.println(" MENU ITEMS");
		System.out.println("   7. View Restaurant Menu (JOIN)");
		System.out.println("   8. Search Menu Items (name + price range)");
		System.out.println("   9. Add Menu Item            10. Update Item Price (transaction)");
		System.out.println("  11. Batch Add Menu Items");
		System.out.println(" ORDERS");
		System.out.println("  12. Place Order (transaction) 13. View Order Details (JOIN)");
		System.out.println(" REPORTS (aggregates)");
		System.out.println("  14. Revenue by Restaurant    15. Top Customers (HAVING)");
		System.out.println("  16. Order Count by Status");
		System.out.println(" STORED PROCEDURES");
		System.out.println("  17. Update Order Status      18. Customer Order Summary (OUT params)");
		System.out.println("  19. Orders by Status (result set)");
		System.out.println(" TRANSACTIONS");
		System.out.println("  20. Rollback Demonstration");
		System.out.println("   0. Exit");
		System.out.println("-------------------------------------------------");
	}

	private static boolean dispatch(int choice) {
		switch (choice) {
		case 1 -> addCustomer();
		case 2 -> printCustomers(customers.getAll());
		case 3 -> printCustomers(List.of(customers.getById(InputUtil.readInt("Customer ID: "))));
		case 4 -> printCustomers(customers.searchByName(InputUtil.readString("Name contains: ")));
		case 5 -> updateCustomer();
		case 6 -> deleteCustomer();
		case 7 -> viewMenu();
		case 8 -> searchMenu();
		case 9 -> addMenuItem();
		case 10 -> updatePrice();
		case 11 -> batchAddItems();
		case 12 -> placeOrder();
		case 13 -> printOrder(orders.getDetail(InputUtil.readInt("Order ID: ")));
		case 14 -> revenueReport();
		case 15 -> topCustomers();
		case 16 -> statusReport();
		case 17 -> spUpdateStatus();
		case 18 -> spCustomerSummary();
		case 19 -> spOrdersByStatus();
		case 20 -> rollbackDemo();
		case 0 -> {
			System.out.println("Goodbye!");
			return false;
		}
		default -> System.out.println("Invalid choice. Enter a number from the menu.");
		}
		return true;
	}

	// ------------------------------------------------------------------ customers

	private static void addCustomer() {
		String name = InputUtil.readString("Full name: ");
		String email = InputUtil.readString("Email: ");
		String mobile = InputUtil.readString("Mobile (10-15 digits): ");
		String password = InputUtil.readString("Password (min 6 chars): ");
		int id = customers.addCustomer(name, email, mobile, password);
		System.out.println("Customer created with id " + id);
	}

	private static void printCustomers(List<Customer> list) {
		if (list.isEmpty()) {
			System.out.println("No customers found.");
			return;
		}
		System.out.printf("%-5s %-22s %-28s %-15s %-8s %s%n", "ID", "NAME", "EMAIL", "MOBILE", "STATUS", "CREATED");
		list.forEach(System.out::println);
	}

	private static void updateCustomer() {
		Customer c = customers.getById(InputUtil.readInt("Customer ID to update: "));
		System.out.println("Press Enter to keep the current value.");
		String name = InputUtil.readOptional("Full name [" + c.getFullName() + "]: ");
		String email = InputUtil.readOptional("Email [" + c.getEmail() + "]: ");
		String mobile = InputUtil.readOptional("Mobile [" + c.getMobile() + "]: ");
		String active = InputUtil.readOptional("Active y/n [" + (c.isActive() ? "y" : "n") + "]: ");
		if (!name.isEmpty())
			c.setFullName(name);
		if (!email.isEmpty())
			c.setEmail(email);
		if (!mobile.isEmpty())
			c.setMobile(mobile);
		if (active.equalsIgnoreCase("y"))
			c.setActive(true);
		if (active.equalsIgnoreCase("n"))
			c.setActive(false);
		customers.update(c);
		System.out.println("Customer updated.");
	}

	private static void deleteCustomer() {
		int id = InputUtil.readInt("Customer ID to delete: ");
		if (InputUtil.readYesNo("Really delete customer " + id + "?")) {
			customers.delete(id);
			System.out.println("Customer deleted.");
		} else {
			System.out.println("Cancelled.");
		}
	}

	// ------------------------------------------------------------------ menu items

	private static void showRestaurants() {
		System.out.println("Restaurants:");
		menus.listRestaurants().forEach(r -> System.out.printf("  %d - %s (%s)%s%n", r.restaurantId(), r.name(),
				r.city(), r.active() ? "" : " [closed]"));
	}

	private static void printMenuItems(List<MenuItemView> items) {
		if (items.isEmpty()) {
			System.out.println("No items found.");
			return;
		}
		System.out.printf("%-5s %-18s %-14s %-24s %9s %-4s %-5s%n", "ID", "RESTAURANT", "CATEGORY", "ITEM", "PRICE",
				"VEG", "AVAIL");
		for (MenuItemView m : items) {
			System.out.printf("%-5d %-18s %-14s %-24s %9.2f %-4s %-5s%n", m.itemId(), m.restaurant(), m.category(),
					m.name(), m.price(), m.veg() ? "Yes" : "No", m.available() ? "Yes" : "No");
		}
	}

	private static void viewMenu() {
		showRestaurants();
		printMenuItems(menus.viewMenu(InputUtil.readInt("Restaurant ID: ")));
	}

	private static void searchMenu() {
		String keyword = InputUtil.readOptional("Item name contains (Enter = any): ");
		BigDecimal min = InputUtil.readDecimal("Minimum price: ");
		BigDecimal max = InputUtil.readDecimal("Maximum price: ");
		printMenuItems(menus.search(keyword, min, max));
	}

	private static void showCategories() {
		System.out.println("Categories:");
		menus.listCategories().forEach((id, name) -> System.out.println("  " + id + " - " + name));
	}

	private static void addMenuItem() {
		showRestaurants();
		int restaurantId = InputUtil.readInt("Restaurant ID: ");
		showCategories();
		int categoryId = InputUtil.readInt("Category ID: ");
		MenuItem m = readItem(restaurantId, categoryId);
		System.out.println("Menu item created with id " + menus.addItem(m));
	}

	private static MenuItem readItem(int restaurantId, int categoryId) {
		String name = InputUtil.readString("Item name: ");
		String desc = InputUtil.readOptional("Description (optional): ");
		BigDecimal price = InputUtil.readDecimal("Price: ");
		boolean veg = InputUtil.readYesNo("Vegetarian?");
		return new MenuItem(restaurantId, categoryId, name, desc, price, veg);
	}

	private static void updatePrice() {
		int itemId = InputUtil.readInt("Item ID: ");
		BigDecimal newPrice = InputUtil.readDecimal("New price: ");
		BigDecimal old = menus.updatePrice(itemId, newPrice);
		System.out.printf("Price changed from %.2f to %.2f (history row written in the same transaction).%n", old,
				newPrice);
	}

	private static void batchAddItems() {
		showRestaurants();
		int restaurantId = InputUtil.readInt("Restaurant ID: ");
		showCategories();
		int categoryId = InputUtil.readInt("Category ID: ");
		int count = InputUtil.readInt("How many items to add? ");
		List<MenuItem> items = new ArrayList<>();
		for (int i = 1; i <= count; i++) {
			System.out.println("Item " + i + " of " + count);
			items.add(readItem(restaurantId, categoryId));
		}
		System.out.println(menus.addItemsBatch(items) + " item(s) inserted in one batch.");
	}

	// ------------------------------------------------------------------ orders

	private static void placeOrder() {
		int customerId = InputUtil.readInt("Customer ID: ");
		int addressId = InputUtil.readInt("Delivery address ID: ");
		showRestaurants();
		int restaurantId = InputUtil.readInt("Restaurant ID: ");
		printMenuItems(menus.viewMenu(restaurantId));

		Map<Integer, Integer> cart = new LinkedHashMap<>();
		while (true) {
			int itemId = InputUtil.readInt("Item ID to add (0 = finish): ");
			if (itemId == 0) {
				break;
			}
			int qty = InputUtil.readInt("Quantity: ");
			cart.merge(itemId, qty, Integer::sum);
		}
		int orderId = orders.placeOrder(customerId, addressId, restaurantId, cart);
		System.out.println("Order placed successfully! Order id = " + orderId);
		printOrder(orders.getDetail(orderId));
	}

	private static void printOrder(OrderDetail o) {
		System.out.println("-------------------------------------------------");
		System.out.printf("Order #%d   %s   [%s]%n", o.orderId(), o.orderDatetime(), o.status());
		System.out.println("Customer  : " + o.customerName());
		System.out.println("Restaurant: " + o.restaurantName());
		for (OrderLine l : o.lines()) {
			System.out.printf("   %-24s %3d x %8.2f = %9.2f%n", l.itemName(), l.quantity(), l.unitPrice(),
					l.lineTotal());
		}
		System.out.printf("Subtotal %.2f + Delivery %.2f - Discount %.2f = TOTAL %.2f%n", o.subtotal(),
				o.deliveryCharge(), o.discountAmount(), o.totalAmount());
		System.out.println("-------------------------------------------------");
	}

	// ------------------------------------------------------------------ reports

	private static void revenueReport() {
		System.out.printf("%-5s %-24s %8s %12s%n", "ID", "RESTAURANT", "ORDERS", "REVENUE");
		reports.revenueByRestaurant().forEach(
				r -> System.out.printf("%-5d %-24s %8d %12.2f%n", r.restaurantId(), r.name(), r.orders(), r.revenue()));
	}

	private static void topCustomers() {
		int min = InputUtil.readInt("Minimum number of orders: ");
		int limit = InputUtil.readInt("Show top how many customers? ");
		var list = reports.topCustomers(min, limit);
		if (list.isEmpty()) {
			System.out.println("No customers match.");
			return;
		}
		System.out.printf("%-5s %-22s %7s %12s %12s%n", "ID", "CUSTOMER", "ORDERS", "TOTAL SPENT", "AVG ORDER");
		list.forEach(c -> System.out.printf("%-5d %-22s %7d %12.2f %12.2f%n", c.customerId(), c.name(), c.orders(),
				c.spent(), c.average()));
	}

	private static void statusReport() {
		System.out.printf("%-18s %8s %12s%n", "STATUS", "ORDERS", "AMOUNT");
		reports.orderCountByStatus()
				.forEach(s -> System.out.printf("%-18s %8d %12.2f%n", s.status(), s.orders(), s.amount()));
	}

	// ------------------------------------------------------------------ stored
	// procedures

	private static void spUpdateStatus() {
		int orderId = InputUtil.readInt("Order ID: ");
		System.out.println(
				"Valid: PLACED, CONFIRMED, PREPARING, READY_FOR_PICKUP, OUT_FOR_DELIVERY, DELIVERED, CANCELLED");
		String status = InputUtil.readString("New status: ");
		String notes = InputUtil.readOptional("Notes (optional): ");
		procedures.updateOrderStatus(orderId, status, notes);
		System.out.println("Procedure sp_jdbc_update_order_status executed. Order " + orderId + " is now "
				+ status.toUpperCase() + ".");
	}

	private static void spCustomerSummary() {
		int id = InputUtil.readInt("Customer ID: ");
		CustomerOrderSummary s = procedures.customerOrderSummary(id);
		System.out.printf("Customer %d: %d non-cancelled order(s), total spent %.2f%n", id, s.totalOrders(),
				s.totalSpent());
	}

	private static void spOrdersByStatus() {
		String status = InputUtil.readString("Status: ");
		List<OrderRow> rows = procedures.ordersByStatus(status);
		if (rows.isEmpty()) {
			System.out.println("No orders with status " + status.toUpperCase());
			return;
		}
		System.out.printf("%-6s %-22s %-20s %10s  %s%n", "ORDER", "CUSTOMER", "RESTAURANT", "TOTAL", "WHEN");
		rows.forEach(r -> System.out.printf("%-6d %-22s %-20s %10.2f  %s%n", r.orderId(), r.customer(), r.restaurant(),
				r.total(), r.orderedAt()));
	}

	// ------------------------------------------------------------------
	// transaction demo

	private static void rollbackDemo() {
		System.out.println("This inserts a valid order, then a line with a non-existent item,");
		System.out.println("so MySQL rejects it and the WHOLE transaction is rolled back.");
		int customerId = InputUtil.readInt("Existing customer ID: ");
		int addressId = InputUtil.readInt("That customer's address ID: ");
		int restaurantId = InputUtil.readInt("Existing restaurant ID: ");
		int itemId = InputUtil.readInt("A valid item ID of that restaurant: ");
		RollbackResult r = orders.demonstrateRollback(customerId, addressId, restaurantId, itemId);
		System.out.println("Orders before : " + r.ordersBefore());
		System.out.println("Failure       : " + r.failureMessage());
		System.out.println("Orders after  : " + r.ordersAfter()
				+ (r.ordersBefore() == r.ordersAfter() ? "   -> ROLLBACK worked, nothing was saved."
						: "   -> unexpected!"));
	}
}
