package com.foodexpress.repository;

import com.foodexpress.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
