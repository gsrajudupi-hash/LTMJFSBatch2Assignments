package com.bank.util;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

import com.bank.model.Customer;
import com.bank.model.BankAccount;
import com.bank.model.Transaction;

public class BankingReport {

	public String generateBankingDashboard(List<Customer> customers, List<BankAccount> accounts,
			List<Transaction> transactions) {

		// 1. Total customers
		long totalCustomers = customers.stream().count();

		// 2. Premium customers
		long premiumCustomers = customers.stream().filter(c -> c.getCustomerType().equalsIgnoreCase("PREMIUM")).count();

		// 3. Total accounts
		long totalAccounts = accounts.stream().count();

		// 4. Total balance using reduce()
		double totalBalance = accounts.stream().map(BankAccount::getBalance).reduce(0.0, Double::sum);

		// 5. Average balance
		double averageBalance = accounts.stream().collect(Collectors.averagingDouble(BankAccount::getBalance));

		// 6. Highest account balance using Optional
		Optional<Double> highestBalance = accounts.stream().map(BankAccount::getBalance).max(Double::compareTo);

		// 7. Accounts grouped by type and total balance
		Map<String, Double> balanceByAccountType = accounts.stream().collect(
				Collectors.groupingBy(BankAccount::getAccountType, Collectors.summingDouble(BankAccount::getBalance)));

		// 8. Customers grouped by city
		Map<String, Long> customersByCity = customers.stream()
				.collect(Collectors.groupingBy(Customer::getCity, Collectors.counting()));

		// 9. Total deposits
		double totalDeposits = transactions.stream().filter(t -> t.getTransactionType().equalsIgnoreCase("DEPOSIT"))
				.mapToDouble(Transaction::getAmount).sum();

		// 10. Total withdrawals
		double totalWithdrawals = transactions.stream().filter(t -> t.getTransactionType().equalsIgnoreCase("WITHDRAW"))
				.mapToDouble(Transaction::getAmount).sum();

		// 11. Transaction counts by type
		Map<String, Long> transactionCounts = transactions.stream()
				.collect(Collectors.groupingBy(Transaction::getTransactionType, Collectors.counting()));

		// 12. Average transaction amount
		double averageTransaction = transactions.stream().collect(Collectors.averagingDouble(Transaction::getAmount));

		// 13. Banking dashboard using Java 17 Text Block
		return String.format("""

				==========================================
				         BFS BANKING ANALYTICS
				==========================================

				CUSTOMER STATISTICS
				Total Customers       : %d
				Premium Customers     : %d

				ACCOUNT STATISTICS
				Total Accounts        : %d
				Total Balance         : Rs. %.2f
				Average Balance       : Rs. %.2f
				Highest Balance       : Rs. %.2f

				BALANCE BY ACCOUNT TYPE
				%s

				CUSTOMERS BY CITY
				%s

				TRANSACTION STATISTICS
				Total Transactions    : %d
				Total Deposits        : Rs. %.2f
				Total Withdrawals     : Rs. %.2f
				Average Transaction   : Rs. %.2f

				TRANSACTION COUNTS
				%s

				==========================================
				        END OF DASHBOARD
				==========================================
				""", totalCustomers, premiumCustomers, totalAccounts, totalBalance, averageBalance,
				highestBalance.orElse(0.0), balanceByAccountType, customersByCity, transactions.size(), totalDeposits,
				totalWithdrawals, averageTransaction, transactionCounts);
	}

	public void generateAdvancedAnalytics(List<Customer> customers, List<Transaction> transactions) {

		// 1. Separate Premium and Non-Premium Customers
		Map<Boolean, List<Customer>> customerGroups = customers.stream()
				.collect(Collectors.partitioningBy(c -> "PREMIUM".equalsIgnoreCase(c.getCustomerType())));

		System.out.println("\n===== CUSTOMER PARTITION REPORT =====");

		System.out.println("Premium Customers: " + customerGroups.get(true).size());

		System.out.println("Non-Premium Customers: " + customerGroups.get(false).size());

		// 2. Group Transactions by Transaction Type
		Map<String, DoubleSummaryStatistics> transactionSummary = transactions.stream().collect(Collectors
				.groupingBy(Transaction::getTransactionType, Collectors.summarizingDouble(Transaction::getAmount)));

		System.out.println("\n===== TRANSACTION SUMMARY =====");

		transactionSummary.forEach((type, stats) -> {
			System.out.println("\nTransaction Type: " + type);
			System.out.println("Count: " + stats.getCount());
			System.out.println("Total Amount: " + stats.getSum());
			System.out.println("Average Amount: " + stats.getAverage());
			System.out.println("Minimum Amount: " + stats.getMin());
			System.out.println("Maximum Amount: " + stats.getMax());
		});
	}

	public void displayTopThreeCustomers(List<Customer> customers, List<BankAccount> accounts) {

		System.out.println("\n===== TOP 3 CUSTOMERS BY BALANCE =====");

		customers.stream()

				// Sort customers by their total account balance
				.sorted(Comparator.comparingDouble((Customer customer) -> accounts.stream()
						.filter(account -> Objects.equals(account.getCustomerId(), customer.getCustomerId()))
						.mapToDouble(BankAccount::getBalance).sum()).reversed())

				// Select only the top 3
				.limit(3)

				// Display customer details and total balance
				.forEach(customer -> {

					double totalBalance = accounts.stream()
							.filter(account -> Objects.equals(account.getCustomerId(), customer.getCustomerId()))
							.mapToDouble(BankAccount::getBalance).sum();

					System.out.println("Customer: " + customer.getName() + " | Customer ID: " + customer.getCustomerId()
							+ " | Total Balance: ₹" + totalBalance);
				});
	}

	public void generateAccountStatement(Customer customer, BankAccount account) {

		String statement = """
				=========================================
				        BANK ACCOUNT STATEMENT
				=========================================
				Customer ID   : %d
				Customer Name : %s
				City          : %s
				Account Number: %d
				Account Type  : %s
				Account Status: %s
				Available Balance: Rs. %.2f
				=========================================
				Thank you for banking with us!
				=========================================
				""".formatted(customer.getCustomerId(), customer.getName(), customer.getCity(),
				account.getAccountNumber(), account.getAccountType(), account.getStatus(), account.getBalance());

		System.out.println(statement);
	}

	public void generateCustomerJson(Customer customer) {

		String json = """
				{
				    "customerId": %d,
				    "name": "%s",
				    "email": "%s",
				    "city": "%s",
				    "phone": "%s",
				    "customerType": "%s"
				}
				""".formatted(customer.getCustomerId(), customer.getName(), customer.getEmail(), customer.getCity(),
				customer.getPhone(), customer.getCustomerType());

		System.out.println("\n===== CUSTOMER JSON =====");
		System.out.println(json);
	}

	public void generateAccountJson(BankAccount account) {

		String json = """
				{
				    "accountNumber": %d,
				    "customerId": %d,
				    "accountType": "%s",
				    "balance": %.2f,
				    "status": "%s"
				}
				""".formatted(account.getAccountNumber(), account.getCustomerId(), account.getAccountType(),
				account.getBalance(), account.getStatus());

		System.out.println("\n===== ACCOUNT JSON =====");
		System.out.println(json);
	}

	public void demonstrateStreamOperations(List<Customer> customers, List<BankAccount> accounts,
			List<Transaction> transactions) {

		System.out.println("\n===== ADVANCED STREAM OPERATIONS =====");

		// 1. flatMap() - Get all customer account details
		List<String> customerAccounts = customers.stream()
				.flatMap(customer -> accounts.stream()
						.filter(account -> Objects.equals(account.getCustomerId(), customer.getCustomerId()))
						.map(account -> customer.getName() + " - " + account.getAccountNumber()))
				.collect(Collectors.toList());

		System.out.println("\nCustomer Accounts:");
		customerAccounts.forEach(System.out::println);

		// 2. distinct() - Get unique account types
		List<String> uniqueAccountTypes = accounts.stream().map(BankAccount::getAccountType).distinct()
				.collect(Collectors.toList());

		System.out.println("\nUnique Account Types: " + uniqueAccountTypes);

		// 3. skip() and limit() - Pagination
		List<Customer> nextCustomers = customers.stream().skip(1).limit(2).collect(Collectors.toList());

		System.out.println("\nCustomers after skipping first:");
		nextCustomers.forEach(System.out::println);

		// 4. min() - Find minimum account balance
		OptionalDouble minimumBalance = accounts.stream().mapToDouble(BankAccount::getBalance).min();

		System.out.println("\nMinimum Balance: " + minimumBalance.orElse(0));

		// 5. max() - Find maximum account balance
		OptionalDouble maximumBalance = accounts.stream().mapToDouble(BankAccount::getBalance).max();

		System.out.println("Maximum Balance: " + maximumBalance.orElse(0));

		// 6. reduce() - Calculate total account balance
		double totalBalance = accounts.stream().map(BankAccount::getBalance).reduce(0.0, Double::sum);

		System.out.println("Total Balance using reduce(): " + totalBalance);

		// 7. joining() - Join customer names
		String customerNames = customers.stream().map(Customer::getName).collect(Collectors.joining(", "));

		System.out.println("\nCustomer Names: " + customerNames);

		// 8. count() - Count transactions
		long transactionCount = transactions.stream().count();

		System.out.println("Total Transactions: " + transactionCount);

		// 9. collect() - Collect account balances
		List<Double> balances = accounts.stream().map(BankAccount::getBalance).collect(Collectors.toList());

		System.out.println("Collected Balances: " + balances);
	}

	public List<BankAccount> searchAccounts(List<BankAccount> accounts, String accountType, double minBalance,
			double maxBalance, String status) {

		return accounts.stream()

				.filter(account -> accountType == null || accountType.isBlank()
						|| account.getAccountType().equalsIgnoreCase(accountType))

				.filter(account -> account.getBalance() >= minBalance)

				.filter(account -> account.getBalance() <= maxBalance)

				.filter(account -> status == null || status.isBlank() || account.getStatus().equalsIgnoreCase(status))

				.collect(Collectors.toList());
	}

	public String classifyTransaction(String transactionType) {

		return switch (transactionType == null ? "" : transactionType.toUpperCase()) {

		case "DEPOSIT", "INTEREST" -> "CREDIT";

		case "WITHDRAW", "LOAN_PAYMENT" -> "DEBIT";

		case "TRANSFER" -> "TRANSFER";

		default -> "UNKNOWN";
		};
	}

	public String generateTransactionJson(Transaction transaction) {

		return """
				{
				    "transactionId": %d,
				    "accountNumber": %d,
				    "transactionType": "%s",
				    "amount": %.2f,
				    "transactionDate": "%s",
				    "description": "%s"
				}
				""".formatted(transaction.getTransactionId(), transaction.getAccountNumber(),
				transaction.getTransactionType(), transaction.getAmount(), transaction.getTransactionDate(),
				transaction.getDescription());
	}

	public void displayHighValueCustomers(List<Customer> customers, List<BankAccount> accounts) {

		System.out.println("\n===== HIGH VALUE CUSTOMERS =====");

		Map<Integer, Double> customerBalances = accounts.stream().collect(
				Collectors.groupingBy(BankAccount::getCustomerId, Collectors.summingDouble(BankAccount::getBalance)));

		customers.stream().filter(customer -> customerBalances.getOrDefault(customer.getCustomerId(), 0.0) > 100000)
				.forEach(customer -> System.out.println(
						customer.getName() + " - Total Balance: ₹" + customerBalances.get(customer.getCustomerId())));
	}

	public void demonstrateCustomerFiltering(List<Customer> customers) {

		System.out.println("\n===== PREMIUM CUSTOMERS =====");
		customers.stream().filter(c -> "PREMIUM".equalsIgnoreCase(c.getCustomerType())).forEach(System.out::println);

		System.out.println("\n===== BANGALORE CUSTOMERS =====");
		customers.stream().filter(c -> "Bangalore".equalsIgnoreCase(c.getCity())).forEach(System.out::println);

		System.out.println("\n===== MANGALORE CUSTOMERS =====");
		customers.stream().filter(c -> "Mangalore".equalsIgnoreCase(c.getCity())).forEach(System.out::println);

		System.out.println("\n===== CUSTOMERS WITH ID GREATER THAN 105 =====");
		customers.stream().filter(c -> c.getCustomerId() > 105).forEach(System.out::println);
	}

	public void demonstrateCustomerSorting(List<Customer> customers) {

		System.out.println("\n===== SORT BY NAME ASCENDING =====");
		customers.stream().sorted(Comparator.comparing(Customer::getName)).forEach(System.out::println);

		System.out.println("\n===== SORT BY NAME DESCENDING =====");
		customers.stream().sorted(Comparator.comparing(Customer::getName).reversed()).forEach(System.out::println);

		System.out.println("\n===== SORT BY CUSTOMER ID =====");
		customers.stream().sorted(Comparator.comparingInt(Customer::getCustomerId)).forEach(System.out::println);

		System.out.println("\n===== SORT BY TYPE THEN NAME =====");
		customers.stream().sorted(Comparator.comparing(Customer::getCustomerType).thenComparing(Customer::getName))
				.forEach(System.out::println);
	}

	public void demonstrateOptionalOperations(List<Customer> customers) {

		System.out.println("\n===== OPTIONAL OPERATIONS =====");

		Optional<String> customerName = customers.stream().map(Customer::getName).findFirst();

		// 1. orElse()
		String name1 = customerName.orElse("Unknown Customer");
		System.out.println("orElse(): " + name1);

		// 2. orElseGet()
		String name2 = customerName.orElseGet(() -> "Default Customer");
		System.out.println("orElseGet(): " + name2);

		// 3. orElseThrow()
		String name3 = customerName.orElseThrow(() -> new RuntimeException("Customer not found"));
		System.out.println("orElseThrow(): " + name3);

		// 4. ifPresent()
		customerName.ifPresent(name -> System.out.println("ifPresent(): Customer found - " + name));
	}

}