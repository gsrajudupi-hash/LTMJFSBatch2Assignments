package com.foodexpress.repository;

import org.springframework.data.jpa.repository.*;
import com.foodexpress.entity.*;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
