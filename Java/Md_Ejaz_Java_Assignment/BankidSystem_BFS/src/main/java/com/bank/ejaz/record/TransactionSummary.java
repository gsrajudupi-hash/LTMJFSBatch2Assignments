package com.bank.ejaz.record;

public record TransactionSummary(
        long accountNumber,
        long totalTransactions,
        double totalAmount
) {
}
