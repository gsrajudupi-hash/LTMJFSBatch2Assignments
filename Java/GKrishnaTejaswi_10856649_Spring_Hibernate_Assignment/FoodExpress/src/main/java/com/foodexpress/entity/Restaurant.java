package com.foodexpress.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.*;

@Entity
@Table(name = "restaurants")
public class Restaurant {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long restaurantId;
	@NotBlank
	private String name;
	@NotBlank
	private String location;
	@NotBlank
	private String contactNumber;
	private boolean active = true;
	@OneToMany(mappedBy = "restaurant")
	private List<FoodItem> foodItems = new ArrayList<>();
	@OneToMany(mappedBy = "restaurant")
	private List<FoodOrder> orders = new ArrayList<>();

	public Long getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(Long v) {
		restaurantId = v;
	}

	public String getName() {
		return name;
	}

	public void setName(String v) {
		name = v;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String v) {
		location = v;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String v) {
		contactNumber = v;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean v) {
		active = v;
	}

	public List<FoodItem> getFoodItems() {
		return foodItems;
	}
}
