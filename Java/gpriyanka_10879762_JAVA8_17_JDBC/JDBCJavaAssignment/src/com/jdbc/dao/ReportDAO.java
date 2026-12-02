package com.jdbc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.jdbc.model.Views.CustomerSpend;
import com.jdbc.model.Views.RestaurantRevenue;
import com.jdbc.model.Views.StatusCount;

/** Aggregate (COUNT / SUM / AVG, GROUP BY, HAVING) and JOIN reports. */
public class ReportDAO {

	/** LEFT JOIN + GROUP BY: restaurants with no orders still appear with 0. */
	public List<RestaurantRevenue> revenueByRestaurant(Connection c) throws SQLException {
		
		String sql = "SELECT r.restaurant_id, r.name, COUNT(o.order_id) AS orders, "
				+ "COALESCE(SUM(o.total_amount), 0) AS revenue " + "FROM restaurant r "
				+ "LEFT JOIN orders o ON o.restaurant_id = r.restaurant_id AND o.status <> 'CANCELLED' "
				+ "GROUP BY r.restaurant_id, r.name ORDER BY revenue DESC";
		
		List<RestaurantRevenue> list = new ArrayList<>();
		
		try (Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
			while (rs.next()) {
				list.add(new RestaurantRevenue(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getBigDecimal(4)));
			}
		}
		return list;
	}

	/** GROUP BY + HAVING + ORDER BY + LIMIT with parameters. */
	public List<CustomerSpend> topCustomers(Connection c, int minOrders, int limit) throws SQLException {
		
		String sql = "SELECT c.customer_id, c.full_name, COUNT(o.order_id) AS orders, "
				+ "SUM(o.total_amount) AS spent, AVG(o.total_amount) AS avg_order "
				+ "FROM customer c JOIN orders o ON o.customer_id = c.customer_id " + "WHERE o.status <> 'CANCELLED' "
				+ "GROUP BY c.customer_id, c.full_name " + "HAVING COUNT(o.order_id) >= ? "
				+ "ORDER BY spent DESC LIMIT ?";
		
		List<CustomerSpend> list = new ArrayList<>();
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, minOrders);
			ps.setInt(2, limit);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					list.add(new CustomerSpend(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getBigDecimal(4),
							rs.getBigDecimal(5)));
				}
			}
		}
		return list;
	}

	public List<StatusCount> orderCountByStatus(Connection c) throws SQLException {
		
		String sql = "SELECT status, COUNT(*) AS orders, SUM(total_amount) AS amount "
				+ "FROM orders GROUP BY status ORDER BY orders DESC";
		List<StatusCount> list = new ArrayList<>();
		try (Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
			while (rs.next()) {
				list.add(new StatusCount(rs.getString(1), rs.getInt(2), rs.getBigDecimal(3)));
			}
		}
		return list;
	}
}
