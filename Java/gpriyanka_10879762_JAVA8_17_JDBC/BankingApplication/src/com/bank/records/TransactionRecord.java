package com.bank.records;

/**
 * Author :10879762 
 * Date :23 Nov 2026 
 * Time :1:09:24 pm 
 * Project:BankingApplication
 */

public record TransactionRecord(int transactionId, long accountNumber, String transactionType, double amount) {

	public TransactionRecord {

		if (transactionType == null || transactionType.isBlank() || !Double.isFinite(amount) || amount <= 0)
			throw new IllegalArgumentException("Invalid transaction record");
	}

}
