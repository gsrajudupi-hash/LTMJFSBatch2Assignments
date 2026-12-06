package com.bank.model;

import java.util.Objects;

public class Customer {
	private final int customerId;
	private String name, email, city, phone, customerType;

	public Customer(int customerId, String name, String email, String city, String phone, String customerType) {
		if (customerId <= 0)
			throw new IllegalArgumentException("Customer ID must be positive");
		this.customerId = customerId;
		this.name = Objects.requireNonNull(name);
		this.email = Objects.requireNonNull(email);
		this.city = Objects.requireNonNull(city);
		this.phone = Objects.requireNonNull(phone);
		this.customerType = Objects.requireNonNull(customerType).toUpperCase();
	}

	public int getCustomerId() {
		return customerId;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getCity() {
		return city;
	}

	public String getPhone() {
		return phone;
	}

	public String getCustomerType() {
		return customerType;
	}

	public void setName(String name) {
		this.name = Objects.requireNonNull(name);
	}

	public void setEmail(String email) {
		this.email = Objects.requireNonNull(email);
	}

	public void setCity(String city) {
		this.city = Objects.requireNonNull(city);
	}

	public void setPhone(String phone) {
		this.phone = Objects.requireNonNull(phone);
	}

	public void setCustomerType(String type) {
		this.customerType = Objects.requireNonNull(type).toUpperCase();
	}

	@Override
	public String toString() {
		return "Customer{id=" + customerId + ", name='" + name + "', email='" + email + "', city='" + city
				+ "', phone='" + phone + "', type='" + customerType + "'}";
	}

	@Override
	public boolean equals(Object o) {
		return this == o || (o instanceof Customer c && customerId == c.customerId);
	}

	@Override
	public int hashCode() {
		return Objects.hash(customerId);
	}
}
