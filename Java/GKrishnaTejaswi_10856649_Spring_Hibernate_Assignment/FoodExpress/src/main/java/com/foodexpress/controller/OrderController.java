package com.foodexpress.controller;

import com.foodexpress.dto.*;
import com.foodexpress.entity.*;
import com.foodexpress.repository.*;
import com.foodexpress.service.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	private final OrderService service;
	private final FoodOrderRepository repo;

	public OrderController(OrderService s, FoodOrderRepository r) {
		service = s;
		repo = r;
	}

	@PostMapping
	public ResponseEntity<?> place(@Valid @RequestBody CreateOrderRequest r) {
		return ResponseEntity.status(201).body(service.place(r));
	}

	@GetMapping
	public Object all() {
		return repo.findAll();
	}

	@GetMapping("/{id}")
	public Object one(@PathVariable Long id) {
		return service.get(id);
	}

	@GetMapping("/customer/{id}")
	public Object customer(@PathVariable Long id) {
		return repo.findByCustomerCustomerId(id);
	}

	@PatchMapping("/{id}/cancel")
	public Object cancel(@PathVariable Long id) {
		return service.cancel(id);
	}

	@PatchMapping("/{id}/status")
	public Object status(@PathVariable Long id, @RequestParam OrderStatus status) {
		FoodOrder o = service.get(id);
		if (o.getStatus() == OrderStatus.CANCELLED)
			throw new IllegalArgumentException("Cancelled order cannot be updated");
		o.setStatus(status);
		return repo.save(o);
	}
}
