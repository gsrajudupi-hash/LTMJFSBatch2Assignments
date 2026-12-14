package com.foodexpress.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "food_items")
public class FoodItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long foodItemId;
	@NotBlank
	private String name;
	private String description;
	@NotNull
	@DecimalMin("0.0")
	@Column(precision = 10, scale = 2)
	private BigDecimal price;
	@NotBlank
	private String category;
	private boolean available = true;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "restaurant_id", nullable = false)
	private Restaurant restaurant;

	public Long getFoodItemId() {
		return foodItemId;
	}

	public void setFoodItemId(Long v) {
		foodItemId = v;
	}

	public String getName() {
		return name;
	}

	public void setName(String v) {
		name = v;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String v) {
		description = v;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal v) {
		price = v;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String v) {
		category = v;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean v) {
		available = v;
	}

	public Restaurant getRestaurant() {
		return restaurant;
	}

	public void setRestaurant(Restaurant v) {
		restaurant = v;
	}
}
