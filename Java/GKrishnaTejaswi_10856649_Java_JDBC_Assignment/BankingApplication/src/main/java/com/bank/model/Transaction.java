package com.bank.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Transaction {
	private final int transactionId;
	private final long accountNumber;
	private final String transactionType;
	private final double amount;
	private final LocalDateTime transactionDate;
	private final String description;

	public Transaction(int id, long accountNumber, String type, double amount, LocalDateTime date, String description) {
		if (id <= 0 || accountNumber <= 0 || amount <= 0)
			throw new IllegalArgumentException("Invalid transaction");
		this.transactionId = id;
		this.accountNumber = accountNumber;
		this.transactionType = Objects.requireNonNull(type).toUpperCase();
		this.amount = amount;
		this.transactionDate = Objects.requireNonNull(date);
		this.description = Objects.requireNonNull(description);
	}

	public int getTransactionId() {
		return transactionId;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public double getAmount() {
		return amount;
	}

	public LocalDateTime getTransactionDate() {
		return transactionDate;
	}

	public String getDescription() {
		return description;
	}

	@Override
	public String toString() {
		return "Transaction{id=" + transactionId + ", account=" + accountNumber + ", type=" + transactionType
				+ ", amount=" + amount + ", date=" + transactionDate + ", description='" + description + "'}";
	}
}
