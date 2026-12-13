package com.foodexpress.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.*;
import java.math.*;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor
public class OrderItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long orderItemId;
	@Min(1)
	private int quantity;
	@Column(precision = 12, scale = 2)
	private BigDecimal unitPrice;
	@Column(precision = 12, scale = 2)
	private BigDecimal subtotal;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "order_id", nullable = false)
	@com.fasterxml.jackson.annotation.JsonIgnore
	private FoodOrder order;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "food_item_id", nullable = false)
	private FoodItem foodItem;
}
