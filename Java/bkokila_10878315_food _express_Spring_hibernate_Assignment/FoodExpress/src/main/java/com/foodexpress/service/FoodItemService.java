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

@Service
@RequiredArgsConstructor
public class FoodItemService {
	private final FoodItemRepository foods;
	private final RestaurantService restaurants;
	private final OrderItemRepository orderItems;

	public FoodItem get(Long id) {
		return foods.findById(id).orElseThrow(() -> new ResourceNotFoundException("Food item not found: " + id));
	}

	public FoodItem create(FoodItemRequest r) {
		FoodItem f = new FoodItem();
		apply(f, r);
		return foods.save(f);
	}

	private void apply(FoodItem f, FoodItemRequest r) {
		f.setName(r.name());
		f.setDescription(r.description());
		f.setPrice(r.price());
		f.setCategory(r.category());
		f.setAvailable(r.available());
		f.setRestaurant(restaurants.get(r.restaurantId()));
	}

	public FoodItem update(Long id, FoodItemRequest r) {
		FoodItem f = get(id);
		apply(f, r);
		return foods.save(f);
	}

	public void delete(Long id) {
		FoodItem f = get(id);
		f.setAvailable(false);
		foods.save(f);
	}

	public Page<FoodItem> all(Pageable p) {
		return foods.findAll(p);
	}

	public Page<FoodItem> category(String category, Pageable p) {
		return foods.findByCategoryIgnoreCase(category, p);
	}

	public Page<FoodItem> range(BigDecimal min, BigDecimal max, Pageable p) {
		return foods.findByPriceBetween(min, max, p);
	}
}
