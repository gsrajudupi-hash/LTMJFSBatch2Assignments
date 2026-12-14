package com.foodexpress.controller;

import com.foodexpress.entity.*;
import com.foodexpress.repository.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/food-items")
public class FoodItemController {
	private final FoodItemRepository r;
	private final RestaurantRepository rr;

	public FoodItemController(FoodItemRepository r, RestaurantRepository rr) {
		this.r = r;
		this.rr = rr;
	}

	@PostMapping
	public ResponseEntity<?> add(@Valid @RequestBody FoodItem x, @RequestParam Long restaurantId) {
		x.setFoodItemId(null);
		x.setRestaurant(rr.findById(restaurantId).orElseThrow());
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
	public Object update(@PathVariable Long id, @Valid @RequestBody FoodItem x) {
		FoodItem f = r.findById(id).orElseThrow();
		f.setName(x.getName());
		f.setDescription(x.getDescription());
		f.setPrice(x.getPrice());
		f.setCategory(x.getCategory());
		f.setAvailable(x.isAvailable());
		return r.save(f);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		r.deleteById(id);
	}

	@GetMapping("/category/{category}")
	public Object category(@PathVariable String category) {
		return r.findByCategoryIgnoreCase(category);
	}
}
