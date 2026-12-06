package com.ofdms.model;

import java.math.BigDecimal;

import java.time.LocalDateTime;

public class Order {

	private int orderId;

	private int customerId;

	private int restaurantId;

	private LocalDateTime orderDatetime;

	private String status;

	private BigDecimal finalAmount;

	public Order() {
	}

	// Getters & Setters

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public LocalDateTime getOrderDatetime() {
		return orderDatetime;
	}

	public void setOrderDatetime(LocalDateTime orderDatetime) {
		this.orderDatetime = orderDatetime;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public BigDecimal getFinalAmount() {
		return finalAmount;
	}

	public void setFinalAmount(BigDecimal finalAmount) {
		this.finalAmount = finalAmount;
	}

	@Override

	public String toString() {

		return "Order{id=" + orderId + ", customerId=" + customerId +

				", restaurantId=" + restaurantId + ", status='" + status +

				"', amount=" + finalAmount + "}";

	}

}
