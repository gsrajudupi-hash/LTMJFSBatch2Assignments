package com.foodexpress.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.data.domain.*;
import jakarta.validation.*;
import java.util.*;
import java.math.*;
import com.foodexpress.entity.*;
import com.foodexpress.service.*;
import com.foodexpress.dto.*;
import com.foodexpress.repository.*;
import com.foodexpress.exception.*;
import lombok.*;
import org.springframework.data.web.PageableDefault;

@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor
public class RestaurantController {
	private final RestaurantService service;
	private final RestaurantRepository repo;
	private final FoodItemRepository foods;

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Restaurant create(@Valid @RequestBody Restaurant r) {
		return service.create(r);
	}

	@GetMapping
	public List<Restaurant> all() {
		return repo.findAll();
	}

	@GetMapping("/{id}")
	public Restaurant get(@PathVariable Long id) {
		return service.get(id);
	}

	@PutMapping("/{id}")
	public Restaurant update(@PathVariable Long id, @Valid @RequestBody Restaurant r) {
		return service.update(id, r);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		service.delete(id);
	}

	@GetMapping("/{id}/menu")
	public List<FoodItem> menu(@PathVariable Long id) {
		service.get(id);
		return foods.findByRestaurantRestaurantIdAndAvailableTrue(id);
	}
}
