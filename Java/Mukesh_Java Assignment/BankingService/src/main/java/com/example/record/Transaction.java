package com.example.record;

import java.time.LocalDateTime;

public record Transaction(
        int transactionId,
        long accountNumber,
        String transactionType,
        double amount,
        LocalDateTime transactionDate,
        String description){
}
