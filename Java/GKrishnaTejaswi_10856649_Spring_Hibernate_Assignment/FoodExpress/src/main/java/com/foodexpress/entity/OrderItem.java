package com.foodexpress.entity;

import jakarta.persistence.*;
import java.math.*;

@Entity
@Table(name = "order_items")
public class OrderItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long orderItemId;
	private int quantity;
	@Column(precision = 10, scale = 2)
	private BigDecimal unitPrice;
	@Column(precision = 10, scale = 2)
	private BigDecimal subtotal;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "order_id", nullable = false)
	private FoodOrder foodOrder;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "food_item_id", nullable = false)
	private FoodItem foodItem;

	public Long getOrderItemId() {
		return orderItemId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int v) {
		quantity = v;
	}

	public BigDecimal getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(BigDecimal v) {
		unitPrice = v;
	}

	public BigDecimal getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(BigDecimal v) {
		subtotal = v;
	}

	public FoodOrder getFoodOrder() {
		return foodOrder;
	}

	public void setFoodOrder(FoodOrder v) {
		foodOrder = v;
	}

	public FoodItem getFoodItem() {
		return foodItem;
	}

	public void setFoodItem(FoodItem v) {
		foodItem = v;
	}
}
