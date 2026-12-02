package com.jdbc.model;

import java.math.BigDecimal;

public record NewOrder(int customerId, int restaurantId, int addressId, BigDecimal subtotal, BigDecimal deliveryCharge,
		BigDecimal discountAmount) {

	public BigDecimal total() {
		return subtotal.add(deliveryCharge).subtract(discountAmount);
	}
}
