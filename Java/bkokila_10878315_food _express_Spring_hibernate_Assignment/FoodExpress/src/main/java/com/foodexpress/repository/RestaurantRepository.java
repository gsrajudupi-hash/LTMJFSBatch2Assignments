package com.foodexpress.repository;

import org.springframework.data.jpa.repository.*;
import com.foodexpress.entity.*;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
}
