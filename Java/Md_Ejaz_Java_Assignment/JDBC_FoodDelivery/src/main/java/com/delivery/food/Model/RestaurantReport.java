package com.delivery.food.Model;

import java.math.BigDecimal;

public class RestaurantReport {

    private int restaurantId;
    private String restaurantName;
    private int totalOrders;
    private BigDecimal totalRevenue;

    public RestaurantReport() {
    }

    public RestaurantReport(int restaurantId,
                            String restaurantName,
                            int totalOrders,
                            BigDecimal totalRevenue) {

        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.totalOrders = totalOrders;
        this.totalRevenue = totalRevenue;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public int getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(int totalOrders) {
        this.totalOrders = totalOrders;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    @Override
    public String toString() {
        return "RestaurantReport{" +
                "restaurantId=" + restaurantId +
                ", restaurantName='" + restaurantName + '\'' +
                ", totalOrders=" + totalOrders +
                ", totalRevenue=" + totalRevenue +
                '}';
    }
}
