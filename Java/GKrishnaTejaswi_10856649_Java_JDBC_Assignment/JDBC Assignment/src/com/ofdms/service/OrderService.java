package com.ofdms.service;

import com.ofdms.dao.OrderDAO;

import java.math.BigDecimal;

public class OrderService {

    private final OrderDAO orderDAO = new OrderDAO();

    // Place Order using Transaction

    public boolean placeOrder(int customerId, int restaurantId, int addressId, BigDecimal amount) {

        return orderDAO.placeOrder(customerId, restaurantId, addressId, amount);

    }

    // Call Stored Procedure - Get Customer Orders

    public void getCustomerOrders(int customerId) {

        orderDAO.callGetCustomerOrders(customerId);

    }

    // Call Stored Procedure - Update Order Status

    public void updateOrderStatus(int orderId, String newStatus) {

        orderDAO.callUpdateOrderStatus(orderId, newStatus);

    }

}
 