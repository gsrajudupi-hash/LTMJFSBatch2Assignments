package com.bank.model;

import java.time.LocalDateTime;

/**
 * Author 	:10879762
 * Date  	:23 Nov 2026
 * Time 	:1:08:50 pm
 * Project	:BankingApplication
 */

/** Immutable ledger entry; transfer creates debit and credit entries. */
public class Transaction {

	private final long transactionId, accountNumber;
	private final String transactionType, description;
	private final double amount;
	private final LocalDateTime transactionDate;

	public Transaction(long id, long account, String type, double amount, LocalDateTime date, String description) {
		this.transactionId = id;
		this.accountNumber = account;
		this.transactionType = type;
		this.amount = amount;
		this.transactionDate = date;
		this.description = description;
	}

	public long getTransactionId() {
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
		return transactionId + " | " + accountNumber + " | " + transactionType + " | INR "
				+ String.format("%.2f", amount) + " | " + transactionDate + " | " + description;
	}
}
