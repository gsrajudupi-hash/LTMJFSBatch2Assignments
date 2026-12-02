package com.example.record;

public record CustomerRecord(
        int customerId,
        String name,
        String city,
        String customerType) {
}
