package model;

import java.time.LocalDateTime;

/**
 * Author  : Pawan Kumar
 * Date    : 05-12-2026
 * Time    : 18:03
 * Project : FoodDeliveryJDBC
 *
 */
public record OrderDetails (
        int orderId,
    String customerName,
    String restaurantName,
    LocalDateTime orderTime,
    double finalAmount
){}
