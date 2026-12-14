package com.foodexpress.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.*;

@Entity
@Table(name = "customers", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
@Getter
@Setter
@NoArgsConstructor
public class Customer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long customerId;
	@NotBlank
	private String name;
	@Email
	@NotBlank
	@Column(nullable = false, unique = true)
	private String email;
	@NotBlank
	private String phone;
	@NotBlank
	@JsonIgnore
	private String password;
	@OneToMany(mappedBy = "customer")
	@JsonIgnore
	private List<Address> addresses = new ArrayList<>();
	@OneToMany(mappedBy = "customer")
	@JsonIgnore
	private List<FoodOrder> orders = new ArrayList<>();
}
