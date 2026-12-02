package com.jdbc.service;

import java.util.List;

import com.jdbc.dao.ReportDAO;
import com.jdbc.exception.ValidationException;
import com.jdbc.model.Views.CustomerSpend;
import com.jdbc.model.Views.RestaurantRevenue;
import com.jdbc.model.Views.StatusCount;
import com.jdbc.util.TransactionManager;

public class ReportService {

	private final ReportDAO dao = new ReportDAO();

	public List<RestaurantRevenue> revenueByRestaurant() {
		return TransactionManager.execute(dao::revenueByRestaurant);
	}

	public List<CustomerSpend> topCustomers(int minOrders, int limit) {
		if (minOrders < 1 || limit < 1) {
			throw new ValidationException("Minimum orders and limit must both be at least 1.");
		}
		return TransactionManager.execute(c -> dao.topCustomers(c, minOrders, limit));
	}

	public List<StatusCount> orderCountByStatus() {
		return TransactionManager.execute(dao::orderCountByStatus);
	}
}
