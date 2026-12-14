package com.foodexpress.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "restaurants")
@Getter
@Setter
@NoArgsConstructor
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
	@JsonIgnore
	private List<FoodItem> foodItems = new ArrayList<>();
	@OneToMany(mappedBy = "restaurant")
	@JsonIgnore
	private List<FoodOrder> orders = new ArrayList<>();
}
