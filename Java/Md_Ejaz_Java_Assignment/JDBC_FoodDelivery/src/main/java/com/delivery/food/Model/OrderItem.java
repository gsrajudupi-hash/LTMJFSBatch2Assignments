package com.delivery.food.Model;

import java.math.BigDecimal;

public class OrderItem {

    private int orderItemId;
    private int orderId;
    private int menuItemId;
    private String foodNameSnapshot;
    private int quantity;
    private BigDecimal priceAtOrder;
    private BigDecimal itemTotal;

    public OrderItem() {
    }

    public OrderItem(int menuItemId,
                     String foodNameSnapshot,
                     int quantity,
                     BigDecimal priceAtOrder,
                     BigDecimal itemTotal) {

        this.menuItemId = menuItemId;
        this.foodNameSnapshot = foodNameSnapshot;
        this.quantity = quantity;
        this.priceAtOrder = priceAtOrder;
        this.itemTotal = itemTotal;
    }

    public int getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(int orderItemId) {
        this.orderItemId = orderItemId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getMenuItemId() {
        return menuItemId;
    }

    public void setMenuItemId(int menuItemId) {
        this.menuItemId = menuItemId;
    }

    public String getFoodNameSnapshot() {
        return foodNameSnapshot;
    }

    public void setFoodNameSnapshot(String foodNameSnapshot) {
        this.foodNameSnapshot = foodNameSnapshot;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPriceAtOrder() {
        return priceAtOrder;
    }

    public void setPriceAtOrder(BigDecimal priceAtOrder) {
        this.priceAtOrder = priceAtOrder;
    }

    public BigDecimal getItemTotal() {
        return itemTotal;
    }

    public void setItemTotal(BigDecimal itemTotal) {
        this.itemTotal = itemTotal;
    }
}
