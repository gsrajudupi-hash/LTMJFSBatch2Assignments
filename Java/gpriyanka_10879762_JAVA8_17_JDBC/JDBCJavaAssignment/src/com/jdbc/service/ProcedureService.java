package com.jdbc.service;

import java.util.List;

import com.jdbc.dao.StoredProcedureDAO;
import com.jdbc.model.Views.CustomerOrderSummary;
import com.jdbc.model.Views.OrderRow;
import com.jdbc.util.TransactionManager;

/** Executes the stored procedures defined in sql/02_stored_procedures.sql. */
public class ProcedureService {

	private final StoredProcedureDAO dao = new StoredProcedureDAO();

	public void updateOrderStatus(int orderId, String status, String notes) {
		TransactionManager.execute(c -> {
			dao.updateOrderStatus(c, orderId, status.trim().toUpperCase(), notes);
			return null;
		});
	}

	public CustomerOrderSummary customerOrderSummary(int customerId) {
		return TransactionManager.execute(c -> dao.customerOrderSummary(c, customerId));
	}

	public List<OrderRow> ordersByStatus(String status) {
		return TransactionManager.execute(c -> dao.ordersByStatus(c, status.trim().toUpperCase()));
	}
}
