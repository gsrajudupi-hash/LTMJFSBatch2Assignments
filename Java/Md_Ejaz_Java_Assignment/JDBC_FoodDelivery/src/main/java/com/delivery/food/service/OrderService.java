package com.delivery.food.service;

import com.delivery.food.Model.Order;
import com.delivery.food.Model.OrderDetails;
import com.delivery.food.Model.OrderItem;
import com.delivery.food.Model.RestaurantReport;

import java.sql.SQLException;
import java.util.List;

public interface OrderService {

    List<OrderDetails> getOrderDetails()
            throws SQLException;

    List<RestaurantReport> getRestaurantReport()
            throws SQLException;

    List<OrderDetails> getCustomerOrders(int customerId)
            throws SQLException;

    RestaurantReport getRestaurantRevenue(int restaurantId)
            throws SQLException;

    boolean placeOrder(Order order,
                       List<OrderItem> orderItems)
            throws SQLException;
}