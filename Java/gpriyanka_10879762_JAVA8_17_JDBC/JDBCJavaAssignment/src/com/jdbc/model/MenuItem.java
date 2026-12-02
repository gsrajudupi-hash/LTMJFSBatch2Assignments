package com.jdbc.model;

import java.math.BigDecimal;


public class MenuItem {
	
	private int itemId;
	private int restaurantId;
	private int categoryId;
	private String name;
	private String description;
	private BigDecimal price;
	private boolean veg;
	private boolean available = true;

	public MenuItem() {
	}

	public MenuItem(int restaurantId, int categoryId, String name, String description, BigDecimal price, boolean veg) {
		this.restaurantId = restaurantId;
		this.categoryId = categoryId;
		this.name = name;
		this.description = description;
		this.price = price;
		this.veg = veg;
	}

	public int getItemId() {
		return itemId;
	}

	public void setItemId(int itemId) {
		this.itemId = itemId;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public int getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public boolean isVeg() {
		return veg;
	}

	public void setVeg(boolean veg) {
		this.veg = veg;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}
}
