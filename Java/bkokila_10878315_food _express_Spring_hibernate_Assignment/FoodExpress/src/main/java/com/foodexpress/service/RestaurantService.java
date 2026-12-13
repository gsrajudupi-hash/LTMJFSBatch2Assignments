package com.foodexpress.service;

import org.springframework.stereotype.*;
import com.foodexpress.entity.*;
import com.foodexpress.repository.*;
import com.foodexpress.exception.*;
import lombok.*;

@Service
@RequiredArgsConstructor
public class RestaurantService {
	private final RestaurantRepository restaurants;
	private final FoodOrderRepository orders;

	public Restaurant get(Long id) {
		return restaurants.findById(id).orElseThrow(() -> new ResourceNotFoundException("Restaurant not found: " + id));
	}

	public Restaurant create(Restaurant r) {
		r.setRestaurantId(null);
		return restaurants.save(r);
	}

	public Restaurant update(Long id, Restaurant r) {
		Restaurant x = get(id);
		x.setName(r.getName());
		x.setLocation(r.getLocation());
		x.setContactNumber(r.getContactNumber());
		x.setActive(r.isActive());
		return restaurants.save(x);
	}

	public void delete(Long id) {
		Restaurant r = get(id);
		if (orders.findAll().stream().anyMatch(o -> o.getRestaurant().getRestaurantId().equals(id)))
			throw new IllegalStateException("Restaurant has historical orders");
		r.setActive(false);
		restaurants.save(r);
	}
}
