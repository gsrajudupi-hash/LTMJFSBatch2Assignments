package com.bank.model;

import java.util.Objects;

/**
 * Author 	:10879762
 * Date  	:23 Nov 2026
 * Time 	:1:08:08 pm
 * Project	:BankingApplication
*/

/** Customer entity with identity based on customer ID. */
public class Customer {

	private final int customerId;
	private String name, email, city, phone, customerType;

	public Customer(int id, String name, String email, String city, String phone, String type) {
		if (id <= 0 || name == null || name.isBlank() || email == null
				|| !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$") || phone == null || !phone.matches("\\d{10}")
				|| !("PREMIUM".equalsIgnoreCase(type) || "REGULAR".equalsIgnoreCase(type)))
			throw new IllegalArgumentException("Invalid customer details");
		this.customerId = id;
		this.name = name;
		this.email = email;
		this.city = city;
		this.phone = phone;
		this.customerType = type.toUpperCase();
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

	public void setName(String v) {
		name = Objects.requireNonNull(v);
	}

	public void setCity(String v) {
		city = Objects.requireNonNull(v);
	}

	public void setEmail(String v) {
		email = Objects.requireNonNull(v);
	}

	public void setPhone(String v) {
		phone = Objects.requireNonNull(v);
	}

	public void setCustomerType(String v) {
		if (!"PREMIUM".equalsIgnoreCase(v) && !"REGULAR".equalsIgnoreCase(v))
			throw new IllegalArgumentException("Customer type");
		customerType = v.toUpperCase();
	}

	@Override
	public boolean equals(Object o) {
		return o instanceof Customer c && customerId == c.customerId;
	}

	@Override
	public int hashCode() {
		return Integer.hashCode(customerId);
	}

	@Override
	public String toString() {
		return "Customer{" + customerId + ", " + name + ", " + email + ", " + city + ", " + phone + ", " + customerType
				+ "}";
	}
}
