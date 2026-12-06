package service;

/**
 * Author  : Pawan Kumar
 * Date    : 05-12-2026
 * Time    : 18:12
 * Project : FoodDeliveryJDBC
 *
 */

import dao.OrderDAO;
import model.OrderDetails;

import java.util.List;
import java.util.Map;

public class OrderService {

    private final OrderDAO orderDAO;

    public OrderService(OrderDAO orderDAO) {
        this.orderDAO = orderDAO;
    }

    public List<OrderDetails> getOrderDetails() {
        return orderDAO.getOrderDetails();
    }

    public Map<String, Double> getRestaurantRevenue() {
        return orderDAO.getRestaurantRevenue();
    }

    public void getCustomerOrderHistory(int customerId) {

        if (customerId <= 0) {
            throw new IllegalArgumentException("Invalid customer ID");
        }

        orderDAO.getCustomerOrderHistory(customerId);
    }
    public void getRestaurantRevenueProcedure() {
        orderDAO.getRestaurantRevenueProcedure();
    }

    public boolean placeOrder(
            int customerId,
            int restaurantId,
            int addressId,
            int foodItemId,
            int quantity) {

        return orderDAO.placeOrder(
                customerId,
                restaurantId,
                addressId,
                foodItemId,
                quantity
        );
    }
}
