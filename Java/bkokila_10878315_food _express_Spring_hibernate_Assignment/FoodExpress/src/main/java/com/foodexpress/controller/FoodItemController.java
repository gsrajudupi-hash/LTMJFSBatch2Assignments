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
@RequestMapping("/api/food-items")
@RequiredArgsConstructor
public class FoodItemController {
	private final FoodItemService service;

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public FoodItem create(@Valid @RequestBody FoodItemRequest r) {
		return service.create(r);
	}

	@GetMapping
	public Page<FoodItem> all(@PageableDefault(size = 20) Pageable page) {
		return service.all(page);
	}

	@GetMapping("/{id}")
	public FoodItem get(@PathVariable Long id) {
		return service.get(id);
	}

	@PutMapping("/{id}")
	public FoodItem update(@PathVariable Long id, @Valid @RequestBody FoodItemRequest r) {
		return service.update(id, r);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		service.delete(id);
	}

	@GetMapping("/category/{category}")
	public Page<FoodItem> category(@PathVariable String category, @PageableDefault(size = 20) Pageable page) {
		return service.category(category, page);
	}

	@GetMapping("/price-range")
	public Page<FoodItem> range(@RequestParam BigDecimal min, @RequestParam BigDecimal max, Pageable page) {
		return service.range(min, max, page);
	}
}
