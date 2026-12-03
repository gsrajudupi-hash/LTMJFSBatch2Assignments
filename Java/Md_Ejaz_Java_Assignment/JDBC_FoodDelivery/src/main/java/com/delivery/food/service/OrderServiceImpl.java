package com.delivery.food.service;

import com.delivery.food.DAO.OrderDAO;
import com.delivery.food.DAO.OrderDAOImpl;
import com.delivery.food.Model.OrderDetails;
import com.delivery.food.Model.Order;
import com.delivery.food.Model.OrderItem;
import com.delivery.food.Model.RestaurantReport;

import java.sql.SQLException;
import java.util.List;

public class OrderServiceImpl
        implements OrderService {

    private final OrderDAO orderDAO;

    public OrderServiceImpl() {
        this.orderDAO = new OrderDAOImpl();
    }

    @Override
    public List<OrderDetails> getOrderDetails()
            throws SQLException {
        return orderDAO.getOrderDetails();
    }

    @Override
    public List<RestaurantReport> getRestaurantReport()
            throws SQLException {

        return orderDAO.getRestaurantReport();
    }

    @Override
    public List<OrderDetails> getCustomerOrders(int customerId)
            throws SQLException {

        if (customerId <= 0) {
            throw new IllegalArgumentException(
                    "Customer ID must be greater than 0"
            );
        }

        return orderDAO.getCustomerOrders(customerId);
    }

    @Override
    public RestaurantReport getRestaurantRevenue(int restaurantId)
            throws SQLException {

        if (restaurantId <= 0) {
            throw new IllegalArgumentException(
                    "Restaurant ID must be greater than 0"
            );
        }

        return orderDAO.getRestaurantRevenue(restaurantId);
    }

    @Override
    public boolean placeOrder(Order order,
                              List<OrderItem> orderItems)
            throws SQLException {

        if (order == null) {
            throw new IllegalArgumentException(
                    "Order cannot be null"
            );
        }

        if (order.getCustomerId() <= 0) {
            throw new IllegalArgumentException(
                    "Invalid customer ID"
            );
        }

        if (order.getRestaurantId() <= 0) {
            throw new IllegalArgumentException(
                    "Invalid restaurant ID"
            );
        }

        if (orderItems == null || orderItems.isEmpty()) {
            throw new IllegalArgumentException(
                    "Order must contain at least one item"
            );
        }

        return orderDAO.placeOrder(
                order,
                orderItems
        );
    }


}