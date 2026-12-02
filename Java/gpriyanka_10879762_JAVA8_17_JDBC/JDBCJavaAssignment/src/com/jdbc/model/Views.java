package com.jdbc.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Read-only result shapes (DTOs) returned by JOIN / aggregate queries and
 * stored procedures.
 */
public final class Views {

	private Views() {
	}

	public record RestaurantRow(int restaurantId, String name, String city, boolean active) {
	}

	public record MenuItemView(int itemId, String restaurant, String category, String name, BigDecimal price,
			boolean veg, boolean available) {
	}

	public record OrderLine(String itemName, BigDecimal unitPrice, int quantity) {
		public BigDecimal lineTotal() {
			return unitPrice.multiply(BigDecimal.valueOf(quantity));
		}
	}

	public record OrderDetail(int orderId, LocalDateTime orderDatetime, String status, String customerName,
			String restaurantName, BigDecimal subtotal, BigDecimal deliveryCharge, BigDecimal discountAmount,
			BigDecimal totalAmount, List<OrderLine> lines) {
	}

	public record RestaurantRevenue(int restaurantId, String name, int orders, BigDecimal revenue) {
	}

	public record CustomerSpend(int customerId, String name, int orders, BigDecimal spent, BigDecimal average) {
	}

	public record StatusCount(String status, int orders, BigDecimal amount) {
	}

	public record OrderRow(int orderId, String customer, String restaurant, BigDecimal total, LocalDateTime orderedAt) {
	}

	public record CustomerOrderSummary(int totalOrders, BigDecimal totalSpent) {
	}

	public record RollbackResult(int ordersBefore, int ordersAfter, String failureMessage) {
	}
}
