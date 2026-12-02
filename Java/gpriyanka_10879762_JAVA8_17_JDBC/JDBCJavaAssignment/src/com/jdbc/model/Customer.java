package com.jdbc.model;

import java.time.LocalDateTime;


public class Customer {
	private int customerId;
	private String fullName;
	private String email;
	private String mobile;
	private String passwordHash;
	private boolean active = true;
	private LocalDateTime createdAt;

	public Customer() {
	}

	public Customer(String fullName, String email, String mobile, String passwordHash) {
		this.fullName = fullName;
		this.email = email;
		this.mobile = mobile;
		this.passwordHash = passwordHash;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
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

	public String getPasswordHash() {
		return passwordHash;
	}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	@Override
	public String toString() {
		return String.format("%-5d %-22s %-28s %-15s %-8s %s", customerId, fullName, email, mobile,
				active ? "ACTIVE" : "INACTIVE", createdAt);
	}
}
