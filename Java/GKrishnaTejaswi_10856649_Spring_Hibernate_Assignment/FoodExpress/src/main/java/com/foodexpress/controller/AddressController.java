package com.foodexpress.controller;

import com.foodexpress.entity.*;
import com.foodexpress.repository.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {
	private final AddressRepository r;
	private final CustomerRepository cr;

	public AddressController(AddressRepository r, CustomerRepository cr) {
		this.r = r;
		this.cr = cr;
	}

	@PostMapping("/customer/{customerId}")
	public ResponseEntity<?> add(@PathVariable Long customerId, @Valid @RequestBody Address a) {
		a.setAddressId(null);
		a.setCustomer(cr.findById(customerId).orElseThrow());
		return ResponseEntity.status(201).body(r.save(a));
	}

	@GetMapping("/customer/{customerId}")
	public Object all(@PathVariable Long customerId) {
		return r.findByCustomerCustomerId(customerId);
	}

	@GetMapping("/{id}")
	public Object one(@PathVariable Long id) {
		return r.findById(id).orElseThrow();
	}

	@PutMapping("/{id}")
	public Object update(@PathVariable Long id, @Valid @RequestBody Address x) {
		Address a = r.findById(id).orElseThrow();
		a.setHouseNumber(x.getHouseNumber());
		a.setStreet(x.getStreet());
		a.setCity(x.getCity());
		a.setPincode(x.getPincode());
		return r.save(a);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		r.deleteById(id);
	}
}
