package com.foodexpress.service;

import com.foodexpress.dto.*;
import com.foodexpress.entity.*;
import com.foodexpress.repository.*;
import com.foodexpress.exception.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.*;
import java.time.*;

@Service
public class OrderService {
	private final CustomerRepository cr;
	private final RestaurantRepository rr;
	private final AddressRepository ar;
	private final FoodItemRepository fr;
	private final FoodOrderRepository or;

	public OrderService(CustomerRepository c, RestaurantRepository r, AddressRepository a, FoodItemRepository f,
			FoodOrderRepository o) {
		cr = c;
		rr = r;
		ar = a;
		fr = f;
		or = o;
	}

	@Transactional
	public FoodOrder place(CreateOrderRequest req) {
		Customer c = cr.findById(req.customerId())
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
		Restaurant r = rr.findById(req.restaurantId())
				.orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));
		Address a = ar.findById(req.addressId()).orElseThrow(() -> new ResourceNotFoundException("Address not found"));
		if (!r.isActive())
			throw new IllegalArgumentException("Restaurant is inactive");
		if (!a.getCustomer().getCustomerId().equals(c.getCustomerId()))
			throw new IllegalArgumentException("Address does not belong to customer");
		FoodOrder o = new FoodOrder();
		o.setCustomer(c);
		o.setRestaurant(r);
		o.setAddress(a);
		o.setOrderDate(LocalDateTime.now());
		o.setStatus(OrderStatus.PLACED);
		BigDecimal total = BigDecimal.ZERO;
		for (OrderItemRequest x : req.items()) {
			FoodItem f = fr.findById(x.foodItemId())
					.orElseThrow(() -> new ResourceNotFoundException("Food item not found"));
			if (!f.isAvailable())
				throw new IllegalArgumentException("Food item unavailable");
			if (!f.getRestaurant().getRestaurantId().equals(r.getRestaurantId()))
				throw new IllegalArgumentException("Food item belongs to another restaurant");
			OrderItem i = new OrderItem();
			i.setFoodOrder(o);
			i.setFoodItem(f);
			i.setQuantity(x.quantity());
			i.setUnitPrice(f.getPrice());
			i.setSubtotal(f.getPrice().multiply(BigDecimal.valueOf(x.quantity())));
			total = total.add(i.getSubtotal());
			o.getItems().add(i);
		}
		o.setTotalAmount(total);
		return or.save(o);
	}

	public FoodOrder get(Long id) {
		return or.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
	}

	@Transactional
	public FoodOrder cancel(Long id) {
		FoodOrder o = get(id);
		if (o.getStatus() == OrderStatus.DELIVERED)
			throw new IllegalArgumentException("Delivered orders cannot be cancelled");
		o.setStatus(OrderStatus.CANCELLED);
		return o;
	}
}
