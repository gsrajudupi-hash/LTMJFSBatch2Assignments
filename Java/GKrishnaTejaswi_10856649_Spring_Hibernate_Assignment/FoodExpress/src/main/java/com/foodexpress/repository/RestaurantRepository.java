package com.foodexpress.repository;

import com.foodexpress.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
}
