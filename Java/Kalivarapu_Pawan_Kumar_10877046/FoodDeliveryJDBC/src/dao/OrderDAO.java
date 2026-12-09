package dao;

/**
 * Author  : Pawan Kumar
 * Date    : 05-12-2026
 * Time    : 18:09
 * Project : FoodDeliveryJDBC
 *
 */

import model.OrderDetails;
import java.util.List;
import java.util.Map;

public interface OrderDAO {

    List<OrderDetails> getOrderDetails();
    Map<String, Double> getRestaurantRevenue();

    void getCustomerOrderHistory(int customerId);
    void getRestaurantRevenueProcedure();

    boolean placeOrder(
            int customerId,
            int restaurantId,
            int addressId,
            int foodItemId,
            int quantity
    );
}
