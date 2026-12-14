package com.foodexpress.controller;

import com.foodexpress.entity.*;
import com.foodexpress.repository.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {
	private final RestaurantRepository r;
	private final FoodItemRepository foods;

	public RestaurantController(RestaurantRepository r, FoodItemRepository f) {
		this.r = r;
		foods = f;
	}

	@PostMapping
	public ResponseEntity<?> add(@Valid @RequestBody Restaurant x) {
		x.setRestaurantId(null);
		return ResponseEntity.status(201).body(r.save(x));
	}

	@GetMapping
	public Object all() {
		return r.findAll();
	}

	@GetMapping("/{id}")
	public Object one(@PathVariable Long id) {
		return r.findById(id).orElseThrow();
	}

	@PutMapping("/{id}")
	public Object update(@PathVariable Long id, @Valid @RequestBody Restaurant x) {
		Restaurant a = r.findById(id).orElseThrow();
		a.setName(x.getName());
		a.setLocation(x.getLocation());
		a.setContactNumber(x.getContactNumber());
		a.setActive(x.isActive());
		return r.save(a);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		r.deleteById(id);
	}

	@GetMapping("/{id}/menu")
	public Object menu(@PathVariable Long id) {
		return foods.findByRestaurantRestaurantIdAndAvailableTrue(id);
	}
}
