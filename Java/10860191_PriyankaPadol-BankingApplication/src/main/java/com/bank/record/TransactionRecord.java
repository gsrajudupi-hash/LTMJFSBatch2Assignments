package com.bank.record;

import java.time.LocalDateTime;

public record TransactionRecord(int TransactionId, long accountNumber, String transactionType, double amount,
		LocalDateTime transactionDate) {

	public TransactionRecord {

		if (TransactionId <= 0) {
			throw new IllegalArgumentException("Transaction ID must be positive");
		}

		if (transactionType == null || transactionType.isBlank()) {
			throw new IllegalArgumentException("Transaction type cannot be empty");
		}

		if (amount <= 0) {
			throw new IllegalArgumentException("Transaction amount must be positive");
		}
	}

}
