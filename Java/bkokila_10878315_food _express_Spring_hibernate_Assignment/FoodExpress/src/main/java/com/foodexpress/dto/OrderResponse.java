package com.foodexpress.dto;

import java.math.*;
import java.util.*;

public record OrderResponse(Long orderId, Long customerId, Long restaurantId, String status, BigDecimal totalAmount,
		List<Line> items) {
	public record Line(Long foodItemId, String foodName, int quantity, BigDecimal unitPrice, BigDecimal subtotal) {
	}
}
