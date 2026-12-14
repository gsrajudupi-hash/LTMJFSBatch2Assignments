package com.foodexpress.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.*;
import java.util.*;
import com.foodexpress.entity.*;

public interface FoodOrderRepository extends JpaRepository<FoodOrder, Long> {
	List<FoodOrder> findByCustomerCustomerId(Long customerId);

	@Query("select o from FoodOrder o where o.customer.customerId=:customerId and o.status=:status")
	List<FoodOrder> findByCustomerAndStatus(@Param("customerId") Long customerId, @Param("status") OrderStatus status);

	@Query("select o.customer.customerId,count(o) from FoodOrder o group by o.customer.customerId")
	List<Object[]> countOrdersPerCustomer();
}
