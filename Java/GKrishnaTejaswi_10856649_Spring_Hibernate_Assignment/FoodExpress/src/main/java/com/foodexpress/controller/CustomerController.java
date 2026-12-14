package com.foodexpress.controller;

import com.foodexpress.entity.*;
import com.foodexpress.repository.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
	private final CustomerRepository r;

	public CustomerController(CustomerRepository r) {
		this.r = r;
	}

	@PostMapping
	public ResponseEntity<?> add(@Valid @RequestBody Customer x) {
		x.setCustomerId(null);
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
	public Object update(@PathVariable Long id, @Valid @RequestBody Customer x) {
		Customer c = r.findById(id).orElseThrow();
		c.setName(x.getName());
		c.setEmail(x.getEmail());
		c.setPhone(x.getPhone());
		c.setPassword(x.getPassword());
		return r.save(c);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		r.deleteById(id);
	}
}
