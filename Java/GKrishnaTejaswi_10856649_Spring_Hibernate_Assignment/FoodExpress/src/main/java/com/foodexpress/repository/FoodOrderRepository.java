package com.foodexpress.repository;

import com.foodexpress.entity.FoodOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface FoodOrderRepository extends JpaRepository<FoodOrder, Long> {
	List<FoodOrder> findByCustomerCustomerId(Long id);
}
