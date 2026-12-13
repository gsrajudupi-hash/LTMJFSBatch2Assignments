package com.foodexpress.service;

import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.*;
import org.springframework.data.domain.*;
import java.util.*;
import java.math.*;
import com.foodexpress.entity.*;
import com.foodexpress.repository.*;
import com.foodexpress.dto.*;
import com.foodexpress.exception.*;
import lombok.*;
import org.springframework.security.crypto.password.*;

@Service
@RequiredArgsConstructor
public class CustomerService {
	private final CustomerRepository customers;
	private final FoodOrderRepository orders;
	private final PasswordEncoder encoder;

	public CustomerResponse response(Customer c) {
		return new CustomerResponse(c.getCustomerId(), c.getName(), c.getEmail(), c.getPhone());
	}

	public Customer get(Long id) {
		return customers.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));
	}

	public CustomerResponse create(CustomerRequest r) {
		Customer c = new Customer();
		updateFields(c, r);
		return response(customers.save(c));
	}

	private void updateFields(Customer c, CustomerRequest r) {
		c.setName(r.name());
		c.setEmail(r.email());
		c.setPhone(r.phone());
		c.setPassword(encoder.encode(r.password()));
	}

	public CustomerResponse update(Long id, CustomerRequest r) {
		Customer c = get(id);
		updateFields(c, r);
		return response(customers.save(c));
	}

	public void delete(Long id) {
		Customer c = get(id);
		if (!orders.findByCustomerCustomerId(id).isEmpty())
			throw new IllegalStateException("Customer has order history; deletion prohibited");
		customers.delete(c);
	}

	public List<CustomerResponse> all() {
		return customers.findAll().stream().map(this::response).toList();
	}
}
