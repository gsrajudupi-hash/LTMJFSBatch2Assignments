package com.foodexpress.repository;

import org.springframework.data.jpa.repository.*;
import com.foodexpress.entity.*;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
