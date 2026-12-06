package com.ofdms.dao;

import com.ofdms.util.DBConnection;
import java.math.BigDecimal;
import java.sql.*;

public class OrderDAO {
	// Transaction example: Place a simple order
	public boolean placeOrder(int customerId, int restaurantId, int addressId, BigDecimal amount) {
		Connection con = null;
		try {
			con = DBConnection.getConnection();
			con.setAutoCommit(false); // start transaction
			// 1. Insert into Orders
			String orderSql = """
					INSERT INTO Orders (customer_id, restaurant_id, address_id, status, subtotal,
					                    delivery_charge, discount_amount, final_amount)
					VALUES (?, ?, ?, 'PLACED', ?, 40.00, 0.00, ?)
					""";
			try (PreparedStatement ps = con.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS)) {
				ps.setInt(1, customerId);
				ps.setInt(2, restaurantId);
				ps.setInt(3, addressId);
				ps.setBigDecimal(4, amount);
				ps.setBigDecimal(5, amount.add(new BigDecimal("40.00")));
				ps.executeUpdate();
			}
			// 2. Insert status history
			String histSql = "INSERT INTO Order_Status_History (order_id, status, remarks) VALUES (LAST_INSERT_ID(), 'PLACED', 'Order placed via JDBC')";
			try (PreparedStatement ps = con.prepareStatement(histSql)) {
				ps.executeUpdate();
			}
			con.commit();
			System.out.println("Order placed successfully (Transaction committed)");
			return true;
		} catch (SQLException e) {
			if (con != null) {
				try {
					con.rollback();
				} catch (SQLException ex) {
					ex.printStackTrace();
				}
			}
			System.err.println("Transaction rolled back: " + e.getMessage());
			return false;
		} finally {
			if (con != null) {
				try {
					con.setAutoCommit(true);
					con.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}

	
	public void callGetCustomerOrders(int customerId) {

	    String sql = "{CALL get_customer_orders(?)}";

	    try (Connection con = DBConnection.getConnection();
	         CallableStatement cs = con.prepareCall(sql)) {

	        cs.setInt(1, customerId);

	        try (ResultSet rs = cs.executeQuery()) {

	            if (!rs.next()) {
	                System.out.println("No orders found for Customer ID: " + customerId);
	            } else {

	                System.out.println("\nOrders of Customer ID: " + customerId);

	                do {
	                    System.out.println(
	                        "Order ID: " + rs.getInt("order_id")
	                        + " | Status: " + rs.getString("status")
	                        + " | Amount: " + rs.getBigDecimal("final_amount")
	                    );
	                } while (rs.next());

	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

	// Call Stored Procedure 2
	public void callUpdateOrderStatus(int orderId, String newStatus) {
		String sql = "{CALL update_order_status(?, ?)}";
		try (Connection con = DBConnection.getConnection(); CallableStatement cs = con.prepareCall(sql)) {
			cs.setInt(1, orderId);
			cs.setString(2, newStatus);
			cs.execute();
			System.out.println("Order status updated via Stored Procedure");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}