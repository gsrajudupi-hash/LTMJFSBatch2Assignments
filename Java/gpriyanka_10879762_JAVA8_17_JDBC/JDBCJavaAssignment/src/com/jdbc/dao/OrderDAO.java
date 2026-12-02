package com.jdbc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.jdbc.model.NewOrder;
import com.jdbc.model.OrderItem;
import com.jdbc.model.Views.OrderDetail;
import com.jdbc.model.Views.OrderLine;

public class OrderDAO {

	public int insertOrder(Connection c, NewOrder o) throws SQLException {
		
		String sql = "INSERT INTO orders (customer_id, restaurant_id, address_id, subtotal, delivery_charge, "
				+ "discount_amount, total_amount) VALUES (?, ?, ?, ?, ?, ?, ?)";
		try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setInt(1, o.customerId());
			ps.setInt(2, o.restaurantId());
			ps.setInt(3, o.addressId());
			ps.setBigDecimal(4, o.subtotal());
			ps.setBigDecimal(5, o.deliveryCharge());
			ps.setBigDecimal(6, o.discountAmount());
			ps.setBigDecimal(7, o.total());
			ps.executeUpdate();
			try (ResultSet keys = ps.getGeneratedKeys()) {
				return keys.next() ? keys.getInt(1) : -1;
			}
		}
	}

	/** BATCH insert of all lines of an order. */
	public void insertOrderItems(Connection c, int orderId, List<OrderItem> lines) throws SQLException {
		
		String sql = "INSERT INTO order_item (order_id, item_id, item_name, unit_price, quantity) VALUES (?, ?, ?, ?, ?)";
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			for (OrderItem line : lines) {
				ps.setInt(1, orderId);
				ps.setInt(2, line.itemId());
				ps.setString(3, line.itemName());
				ps.setBigDecimal(4, line.unitPrice());
				ps.setInt(5, line.quantity());
				ps.addBatch();
			}
			ps.executeBatch();
		}
	}

	public void insertStatusHistory(Connection c, int orderId, String status, String notes) throws SQLException {
		
		String sql = "INSERT INTO order_status_history (order_id, status, notes) VALUES (?, ?, ?)";
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, orderId);
			ps.setString(2, status);
			ps.setString(3, notes);
			ps.executeUpdate();
		}
	}

	public boolean addressBelongsToCustomer(Connection c, int addressId, int customerId) throws SQLException {
		
		String sql = "SELECT 1 FROM customer_address WHERE address_id = ? AND customer_id = ?";
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, addressId);
			ps.setInt(2, customerId);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		}
	}

	public int countOrders(Connection c) throws SQLException {
		try (Statement st = c.createStatement(); ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM orders")) {
			
			rs.next();
			return rs.getInt(1);
		}
	}

	/** JOIN orders + customer + restaurant for the header, then the order lines. */
	public Optional<OrderDetail> findDetail(Connection c, int orderId) throws SQLException {
		
		String header = "SELECT o.order_id, o.order_datetime, o.status, c.full_name, r.name AS restaurant, "
				+ "o.subtotal, o.delivery_charge, o.discount_amount, o.total_amount " + "FROM orders o "
				+ "JOIN customer c ON c.customer_id = o.customer_id "
				+ "JOIN restaurant r ON r.restaurant_id = o.restaurant_id " + "WHERE o.order_id = ?";
		String linesSql = "SELECT item_name, unit_price, quantity FROM order_item WHERE order_id = ? ORDER BY order_item_id";

		try (PreparedStatement ps = c.prepareStatement(header)) {
			ps.setInt(1, orderId);
			try (ResultSet rs = ps.executeQuery()) {
				if (!rs.next()) {
					return Optional.empty();
				}
				List<OrderLine> lines = new ArrayList<>();
				try (PreparedStatement lp = c.prepareStatement(linesSql)) {
					lp.setInt(1, orderId);
					try (ResultSet lrs = lp.executeQuery()) {
						while (lrs.next()) {
							lines.add(new OrderLine(lrs.getString(1), lrs.getBigDecimal(2), lrs.getInt(3)));
						}
					}
				}
				return Optional
						.of(new OrderDetail(rs.getInt("order_id"), rs.getTimestamp("order_datetime").toLocalDateTime(),
								rs.getString("status"), rs.getString("full_name"), rs.getString("restaurant"),
								rs.getBigDecimal("subtotal"), rs.getBigDecimal("delivery_charge"),
								rs.getBigDecimal("discount_amount"), rs.getBigDecimal("total_amount"), lines));
			}
		}
	}
}
