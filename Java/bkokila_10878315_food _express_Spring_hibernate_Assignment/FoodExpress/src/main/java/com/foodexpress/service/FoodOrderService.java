package com.foodexpress.service;

import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.*;
import java.util.*;
import java.math.*;
import com.foodexpress.entity.*;
import com.foodexpress.repository.*;
import com.foodexpress.dto.*;
import com.foodexpress.exception.*;
import lombok.*;

@Service
@RequiredArgsConstructor
public class FoodOrderService {
	private final FoodOrderRepository orders;
	private final CustomerRepository customers;
	private final RestaurantRepository restaurants;
	private final AddressRepository addresses;
	private final FoodItemRepository foods;

	public FoodOrder get(Long id) {
		return orders.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found: " + id));
	}

	public OrderResponse response(FoodOrder o) {
		return new OrderResponse(o.getOrderId(), o.getCustomer().getCustomerId(), o.getRestaurant().getRestaurantId(),
				o.getStatus().name(), o.getTotalAmount(), o
						.getItems().stream().map(i -> new OrderResponse.Line(i.getFoodItem().getFoodItemId(),
								i.getFoodItem().getName(), i.getQuantity(), i.getUnitPrice(), i.getSubtotal()))
						.toList());
	}

	@Transactional
	public OrderResponse place(CreateOrderRequest r) {
		Customer c = customers.findById(r.customerId())
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
		Restaurant restaurant = restaurants.findById(r.restaurantId())
				.orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));
		Address address = addresses.findById(r.addressId())
				.orElseThrow(() -> new ResourceNotFoundException("Address not found"));
		if (!address.getCustomer().getCustomerId().equals(c.getCustomerId()))
			throw new IllegalArgumentException("Address does not belong to customer");
		if (!restaurant.isActive())
			throw new IllegalStateException("Restaurant is inactive");
		FoodOrder order = new FoodOrder();
		order.setCustomer(c);
		order.setRestaurant(restaurant);
		order.setAddress(address);
		BigDecimal total = BigDecimal.ZERO;
		for (OrderItemRequest line : r.items()) {
			FoodItem food = foods.findById(line.foodItemId())
					.orElseThrow(() -> new ResourceNotFoundException("Food item not found"));
			if (!food.isAvailable() || !food.getRestaurant().getRestaurantId().equals(restaurant.getRestaurantId()))
				throw new IllegalArgumentException("Item unavailable or belongs to another restaurant");
			OrderItem item = new OrderItem();
			item.setFoodItem(food);
			item.setQuantity(line.quantity());
			item.setUnitPrice(food.getPrice());
			item.setSubtotal(food.getPrice().multiply(BigDecimal.valueOf(line.quantity())));
			order.addItem(item);
			total = total.add(item.getSubtotal());
		}
		order.setTotalAmount(total);
		return response(orders.saveAndFlush(order));
	}

	@Transactional
	public OrderResponse status(Long id, OrderStatus next) {
		FoodOrder o = get(id);
		List<OrderStatus> steps = List.of(OrderStatus.PLACED, OrderStatus.CONFIRMED, OrderStatus.PREPARING,
				OrderStatus.READY_FOR_PICKUP, OrderStatus.OUT_FOR_DELIVERY, OrderStatus.DELIVERED);
		int index = steps.indexOf(o.getStatus());
		if (index < 0 || index + 1 >= steps.size() || steps.get(index + 1) != next)
			throw new IllegalStateException("Invalid order status transition");
		o.setStatus(next);
		return response(o);
	}

	@Transactional
	public OrderResponse cancel(Long id) {
		FoodOrder o = get(id);
		if (!List.of(OrderStatus.PLACED, OrderStatus.CONFIRMED).contains(o.getStatus()))
			throw new IllegalStateException("Order can no longer be cancelled");
		o.setStatus(OrderStatus.CANCELLED);
		return response(o);
	}

	@Transactional(readOnly = true)
	public List<OrderResponse> byCustomer(Long id) {
		customers.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
		return orders.findByCustomerCustomerId(id).stream().map(this::response).toList();
	}

	@Transactional(readOnly = true)
	public List<OrderResponse> all() {
		return orders.findAll().stream().map(this::response).toList();
	}

	@Transactional(readOnly = true)
	public OrderResponse detail(Long id) {
		return response(get(id));
	}
}
