package com.foodexpress.repository;

import org.springframework.data.jpa.repository.*;
import java.util.*;
import com.foodexpress.entity.*;

public interface AddressRepository extends JpaRepository<Address, Long> {
	List<Address> findByCustomerCustomerId(Long customerId);
}
