package com.foodexpress.repository;

import com.foodexpress.entity.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {
	List<FoodItem> findByCategoryIgnoreCase(String category);

	List<FoodItem> findByRestaurantRestaurantIdAndAvailableTrue(Long id);
}
