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
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class FoodOrderController {
	private final FoodOrderService service;

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public OrderResponse create(@Valid @RequestBody CreateOrderRequest r) {
		return service.place(r);
	}

	@GetMapping
	public List<OrderResponse> all() {
		return service.all();
	}

	@GetMapping("/{id}")
	public OrderResponse get(@PathVariable Long id) {
		return service.detail(id);
	}

	@GetMapping("/customer/{customerId}")
	public List<OrderResponse> byCustomer(@PathVariable Long customerId) {
		return service.byCustomer(customerId);
	}

	@PatchMapping("/{id}/status")
	public OrderResponse status(@PathVariable Long id, @RequestParam OrderStatus status) {
		return service.status(id, status);
	}

	@PatchMapping("/{id}/cancel")
	public OrderResponse cancel(@PathVariable Long id) {
		return service.cancel(id);
	}
}
