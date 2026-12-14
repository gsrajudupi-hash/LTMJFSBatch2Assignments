package com.foodexpress.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "addresses")
public class Address {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long addressId;
	@NotBlank
	private String houseNumber;
	@NotBlank
	private String street;
	@NotBlank
	private String city;
	@NotBlank
	private String pincode;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "customer_id", nullable = false)
	private Customer customer;

	public Long getAddressId() {
		return addressId;
	}

	public void setAddressId(Long v) {
		addressId = v;
	}

	public String getHouseNumber() {
		return houseNumber;
	}

	public void setHouseNumber(String v) {
		houseNumber = v;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String v) {
		street = v;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String v) {
		city = v;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String v) {
		pincode = v;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer v) {
		customer = v;
	}
}
