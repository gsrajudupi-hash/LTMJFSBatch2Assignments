package assignmentJava17;

import java.util.Objects;

/**
*Author  : 10878315
*Date    : 28 Nov 2026
*Time 	 : 9:19:03 pm
*Project : Java17_Assignment
*/

public record CustomerRecord(int customerId, String name, String city, String customerType) {

}

record TransactionRecord(int transactionId, long accountNumber, String transactionType, double amount) {
	TransactionRecord {
		if (amount <= 0)
			throw new IllegalArgumentException("Amount must be positive");
		Objects.requireNonNull(transactionType, "transactionType");
	}
}

record AccountSummary(long accountNumber, String type, double balance) {
}

record TransactionSummary(long count, double total, double average) {
}