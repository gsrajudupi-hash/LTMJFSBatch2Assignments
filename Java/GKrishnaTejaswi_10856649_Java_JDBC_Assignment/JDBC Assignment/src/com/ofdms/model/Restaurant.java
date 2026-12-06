package com.ofdms.model;

public class Restaurant {

	private int restaurantId;

	private String name;

	private String address;

	private String contactNumber;

	private boolean isActive;

	private double avgRating;

	public Restaurant() {
	}

	public Restaurant(int restaurantId, String name, String address, String contactNumber,

			boolean isActive, double avgRating) {

		this.restaurantId = restaurantId;

		this.name = name;

		this.address = address;

		this.contactNumber = contactNumber;

		this.isActive = isActive;

		this.avgRating = avgRating;

	}

	// Getters & Setters

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean active) {
		isActive = active;
	}

	public double getAvgRating() {
		return avgRating;
	}

	public void setAvgRating(double avgRating) {
		this.avgRating = avgRating;
	}

	@Override

	public String toString() {

		return "Restaurant{id=" + restaurantId + ", name='" + name + "', address='" + address +

				"', active=" + isActive + ", rating=" + avgRating + "}";

	}

}
