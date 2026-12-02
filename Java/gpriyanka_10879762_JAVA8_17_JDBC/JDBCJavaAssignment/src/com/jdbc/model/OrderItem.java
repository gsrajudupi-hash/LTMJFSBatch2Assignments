package com.jdbc.model;

import java.math.BigDecimal;


public record OrderItem(int itemId, String itemName, BigDecimal unitPrice, int quantity) {
}
