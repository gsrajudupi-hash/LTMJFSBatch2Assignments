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
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {
	private final CustomerService service;
	private final FoodOrderService orders;

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public CustomerResponse create(@Valid @RequestBody CustomerRequest r) {
		return service.create(r);
	}

	@GetMapping
	public List<CustomerResponse> all() {
		return service.all();
	}

	@GetMapping("/{id}")
	public CustomerResponse get(@PathVariable Long id) {
		return service.response(service.get(id));
	}

	@PutMapping("/{id}")
	public CustomerResponse update(@PathVariable Long id, @Valid @RequestBody CustomerRequest r) {
		return service.update(id, r);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		service.delete(id);
	}

	@GetMapping("/{id}/orders")
	public List<OrderResponse> orders(@PathVariable Long id) {
		return orders.byCustomer(id);
	}
}
