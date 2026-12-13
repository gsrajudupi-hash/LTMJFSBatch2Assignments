package com.foodexpress.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.domain.*;
import java.util.*;
import java.math.*;
import com.foodexpress.entity.*;

public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {
	List<FoodItem> findByRestaurantRestaurantIdAndAvailableTrue(Long restaurantId);

	Page<FoodItem> findByCategoryIgnoreCase(String category, Pageable pageable);

	Page<FoodItem> findByPriceBetween(BigDecimal min, BigDecimal max, Pageable pageable);
}
