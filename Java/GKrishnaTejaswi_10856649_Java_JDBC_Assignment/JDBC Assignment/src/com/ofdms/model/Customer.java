package com.ofdms.model;

public class Customer {
	private int customerId;
	private String name;
	private String email;
	private String mobile;
	private boolean isActive;

	public Customer() {
	}

	public Customer(int customerId, String name, String email, String mobile, boolean isActive) {
		this.customerId = customerId;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.isActive = isActive;
	}

	// Getters and Setters
	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean active) {
		isActive = active;
	}

	@Override
	public String toString() {
		return "Customer{id=" + customerId + ", name='" + name + "', email='" + email + "', mobile='" + mobile
				+ "', active=" + isActive + "}";
	}
}