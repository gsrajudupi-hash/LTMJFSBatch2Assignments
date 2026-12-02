package com.jdbc.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.jdbc.model.Views.CustomerOrderSummary;
import com.jdbc.model.Views.OrderRow;

/**
 * Calls the stored procedures from sql/02_stored_procedures.sql using
 * CallableStatement.
 */
public class StoredProcedureDAO {

	/** IN parameters only. */
	public void updateOrderStatus(Connection c, int orderId, String newStatus, String notes) throws SQLException {
		
		try (CallableStatement cs = c.prepareCall("{CALL sp_jdbc_update_order_status(?, ?, ?)}")) {
			cs.setInt(1, orderId);
			cs.setString(2, newStatus);
			if (notes == null || notes.isBlank()) {
				cs.setNull(3, Types.VARCHAR);
			} else {
				cs.setString(3, notes);
			}
			cs.execute();
		}
	}

	/** IN + OUT parameters. */
	public CustomerOrderSummary customerOrderSummary(Connection c, int customerId) throws SQLException {
		
		try (CallableStatement cs = c.prepareCall("{CALL sp_jdbc_customer_order_summary(?, ?, ?)}")) {
			cs.setInt(1, customerId);
			cs.registerOutParameter(2, Types.INTEGER);
			cs.registerOutParameter(3, Types.DECIMAL);
			cs.execute();
			return new CustomerOrderSummary(cs.getInt(2), cs.getBigDecimal(3));
		}
	}

	/** Procedure that returns a result set. */
	public List<OrderRow> ordersByStatus(Connection c, String status) throws SQLException {
		
		List<OrderRow> list = new ArrayList<>();
		try (CallableStatement cs = c.prepareCall("{CALL sp_jdbc_orders_by_status(?)}")) {
			cs.setString(1, status);
			try (ResultSet rs = cs.executeQuery()) {
				while (rs.next()) {
					list.add(new OrderRow(rs.getInt("order_id"), rs.getString("customer"), rs.getString("restaurant"),
							rs.getBigDecimal("total_amount"), rs.getTimestamp("order_datetime").toLocalDateTime()));
				}
			}
		}
		return list;
	}
}
