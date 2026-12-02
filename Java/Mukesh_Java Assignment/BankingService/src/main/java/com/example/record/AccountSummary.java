package com.example.record;

public record AccountSummary(
        long accountNumber,
        String accountType,
        double balance) {
}
