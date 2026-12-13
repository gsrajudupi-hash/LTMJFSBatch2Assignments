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
@RequestMapping("/api/addresses")
@RequiredArgsConstructor
public class AddressController {
	private final AddressRepository repo;
	private final CustomerService customers;
	private final FoodOrderRepository orders;

	private Address get(Long id) {
		return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Address not found: " + id));
	}

	private void apply(Address a, AddressRequest r) {
		a.setHouseNumber(r.houseNumber());
		a.setStreet(r.street());
		a.setCity(r.city());
		a.setPincode(r.pincode());
	}

	@PostMapping("/customer/{customerId}")
	@ResponseStatus(HttpStatus.CREATED)
	public Address create(@PathVariable Long customerId, @Valid @RequestBody AddressRequest r) {
		Address a = new Address();
		a.setCustomer(customers.get(customerId));
		apply(a, r);
		return repo.save(a);
	}

	@GetMapping("/customer/{customerId}")
	public List<Address> all(@PathVariable Long customerId) {
		customers.get(customerId);
		return repo.findByCustomerCustomerId(customerId);
	}

	@GetMapping("/{id}")
	public Address one(@PathVariable Long id) {
		return get(id);
	}

	@PutMapping("/{id}")
	public Address update(@PathVariable Long id, @Valid @RequestBody AddressRequest r) {
		Address a = get(id);
		apply(a, r);
		return repo.save(a);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		Address a = get(id);
		if (orders.findAll().stream().anyMatch(o -> o.getAddress().getAddressId().equals(id)))
			throw new IllegalStateException("Address is used in historical orders");
		repo.delete(a);
	}
}
