package com.bfs.utils;

import com.bfs.model.*;
import com.bfs.service.BankingService;
import com.bfs.functional.BankingOperation;
import java.math.BigDecimal;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

public final class BankingReport {
	private BankingReport() {
	}

	public static String classify(String type) {
		switch (type) {
		case "DEPOSIT":
		case "INTEREST":
		case "TRANSFER_IN":
			return "CREDIT";
		case "WITHDRAW":
		case "LOAN_PAYMENT":
		case "TRANSFER_OUT":
			return "DEBIT";
		case "TRANSFER":
			return "TRANSFER";
		default:
			return "UNKNOWN";
		}
	}

	public static String statement(BankingService service, long number) {
		BankAccount a = service.account(number);
		Customer c = service.customer(a.getCustomerId());
		StringBuilder result = new StringBuilder("===== BANK ACCOUNT STATEMENT =====\n");
		result.append("Account Number: ").append(a.getAccountNumber()).append("\nCustomer: ").append(c.getName())
				.append("\nAccount Type: ").append(a.getAccountType()).append("\nBalance: ").append(a.getBalance())
				.append("\nStatus: ").append(a.getStatus()).append("\n===== TRANSACTIONS =====\n");
		for (Transaction t : service.history(number))
			result.append(t).append("\n");
		return result.toString();
	}

	private static String escape(String s) {
		return s == null ? "" : s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r");
	}

	public static String jsonCustomer(Customer c) {
		return "{\"customerId\":" + c.getCustomerId() + ",\"name\":\"" + escape(c.getName()) + "\",\"city\":\""
				+ escape(c.getCity()) + "\",\"customerType\":\"" + escape(c.getCustomerType()) + "\"}";
	}

	public static String jsonAccount(BankAccount a) {
		return "{\"accountNumber\":" + a.getAccountNumber() + ",\"customerId\":" + a.getCustomerId()
				+ ",\"accountType\":\"" + escape(a.getAccountType()) + "\",\"balance\":" + a.getBalance()
				+ ",\"status\":\"" + escape(a.getStatus()) + "\"}";
	}

	public static String jsonTransaction(Transaction t) {
		return "{\"transactionId\":" + t.getTransactionId() + ",\"accountNumber\":" + t.getAccountNumber()
				+ ",\"transactionType\":\"" + escape(t.getTransactionType()) + "\",\"amount\":" + t.getAmount()
				+ ",\"transactionDate\":\"" + t.getTransactionDate() + "\"}";
	}

	public static String dashboard(BankingService s) {
		List<Customer> cs = s.customers();
		List<BankAccount> as = s.accounts();
		List<Transaction> ts = s.transactions();
		BigDecimal total = as.stream().map(BankAccount::getBalance).reduce(BigDecimal.ZERO, BigDecimal::add);
		double avg = as.stream().collect(Collectors.averagingDouble(a -> a.getBalance().doubleValue()));
		BigDecimal highest = as.stream().map(BankAccount::getBalance).max(BigDecimal::compareTo)
				.orElse(BigDecimal.ZERO);
		long premium = cs.stream().filter(c -> "PREMIUM".equalsIgnoreCase(c.getCustomerType())).count();
		Map<String, Long> types = as.stream()
				.collect(Collectors.groupingBy(BankAccount::getAccountType, TreeMap::new, Collectors.counting()));
		Map<String, Long> cities = cs.stream()
				.collect(Collectors.groupingBy(Customer::getCity, TreeMap::new, Collectors.counting()));
		BigDecimal credits = ts.stream().filter(t -> classify(t.getTransactionType()).equals("CREDIT"))
				.map(Transaction::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
		BigDecimal debits = ts.stream().filter(t -> classify(t.getTransactionType()).equals("DEBIT"))
				.map(Transaction::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
		return "===== BANKING ANALYTICS =====\nCustomers: " + cs.size() + "\nPremium Customers: " + premium
				+ "\nAccounts: " + as.size() + "\nTotal Balance: " + total + "\nAverage Balance: "
				+ String.format("%.2f", avg) + "\nHighest Balance: " + highest + "\nTransactions: " + ts.size()
				+ "\nCredits: " + credits + "\nDebits: " + debits + "\nAccounts by Type: " + types
				+ "\nCustomers by City: " + cities;
	}

	public static void customerReport(BankingService s) {
		List<Customer> cs = s.customers();
		Predicate<Customer> premium = c -> "PREMIUM".equalsIgnoreCase(c.getCustomerType());
		Consumer<Customer> show = System.out::println;
		Function<Customer, String> name = Customer::getName;
		Supplier<Long> generated = System::currentTimeMillis;
		System.out.println("===== CUSTOMER REPORT =====");
		System.out.println("Premium customers:");
		cs.stream().filter(premium).forEach(show);
		System.out.println("Bangalore: " + cs.stream().filter(c -> "Bangalore".equalsIgnoreCase(c.getCity())).count());
		System.out.println("Mangalore: " + cs.stream().filter(c -> "Mangalore".equalsIgnoreCase(c.getCity())).count());
		System.out.println("IDs > 105: "
				+ cs.stream().filter(c -> c.getCustomerId() > 105).map(name).collect(Collectors.toList()));
		System.out.println("Names starting A: "
				+ cs.stream().filter(c -> c.getName().startsWith("A")).map(name).collect(Collectors.toList()));
		System.out.println("All names: " + cs.stream().map(name).collect(Collectors.toList()));
		System.out.println("Ascending: "
				+ cs.stream().sorted(Comparator.comparing(Customer::getName)).map(name).collect(Collectors.toList()));
		System.out.println("Descending: " + cs.stream().sorted(Comparator.comparing(Customer::getName).reversed())
				.map(name).collect(Collectors.toList()));
		System.out.println("By ID: " + cs.stream().sorted(Comparator.comparingInt(Customer::getCustomerId)).map(name)
				.collect(Collectors.toList()));
		System.out.println("By type and name: "
				+ cs.stream().sorted(Comparator.comparing(Customer::getCustomerType).thenComparing(Customer::getName))
						.map(name).collect(Collectors.toList()));
		System.out.println(
				"City counts: " + cs.stream().collect(Collectors.groupingBy(Customer::getCity, Collectors.counting())));
		System.out.println(
				"Premium partition: " + cs.stream().collect(Collectors.partitioningBy(premium, Collectors.counting())));
		System.out.println("Distinct cities: "
				+ cs.stream().map(Customer::getCity).distinct().sorted().collect(Collectors.joining(", ")));
		System.out.println("Skip first two: " + cs.stream().skip(2).map(name).collect(Collectors.toList()));
		System.out.println("Generated ID example: " + generated.get());
		System.out.println("Top 3 balances: " + s.balanceByCustomer().entrySet().stream()
				.sorted(Map.Entry.<Integer, BigDecimal>comparingByValue().reversed()).limit(3)
				.collect(Collectors.toList()));
		System.out.println("High value customers: " + s.balanceByCustomer().entrySet().stream()
				.filter(e -> e.getValue().compareTo(new BigDecimal("100000")) > 0).collect(Collectors.toList()));
		Optional<Customer> first = cs.stream().findFirst();
		first.ifPresent(c -> System.out.println("First customer: " + c));
		System.out.println("Optional orElse: " + first.orElse(null));
		System.out.println("Optional orElseGet: " + first.orElseGet(() -> null));
		System.out.println(
				"Optional orElseThrow: " + first.orElseThrow(() -> new IllegalArgumentException("No customers")));
	}

	public static void accountReport(BankingService s) {
		List<BankAccount> as = s.accounts();
		System.out.println("===== ACCOUNT TYPE REPORT =====");
		System.out.println("Maximum: " + as.stream().max(Comparator.comparing(BankAccount::getBalance)).orElse(null));
		System.out.println("Minimum: " + as.stream().min(Comparator.comparing(BankAccount::getBalance)).orElse(null));
		System.out.println("Counts: "
				+ as.stream().collect(Collectors.groupingBy(BankAccount::getAccountType, Collectors.counting())));
		System.out.println("Balance by type: " + as.stream().collect(Collectors.groupingBy(BankAccount::getAccountType,
				Collectors.summingDouble(a -> a.getBalance().doubleValue()))));
		System.out.println(
				"Average: " + as.stream().collect(Collectors.averagingDouble(a -> a.getBalance().doubleValue())));
		System.out.println("First three accounts: " + as.stream().limit(3).collect(Collectors.toList()));
		System.out.println("Flattened account numbers: "
				+ s.customers().stream().flatMap(c -> as.stream().filter(a -> a.getCustomerId() == c.getCustomerId()))
						.map(BankAccount::getAccountNumber).limit(5).collect(Collectors.toList()));
		as.stream().limit(3).forEach(a -> {
			if (a instanceof SavingsAccount)
				System.out.println("Savings minimum: " + a.minimumBalance());
			else if (a instanceof CurrentAccount)
				System.out.println("Current minimum: " + a.minimumBalance());
			else if (a instanceof LoanAccount)
				System.out.println("Loan minimum: " + a.minimumBalance());
		});
	}

	public static void transactionReport(BankingService s) {
		List<Transaction> ts = s.transactions();
		System.out.println("===== TRANSACTION REPORT =====");
		Map<String, List<Transaction>> groups = ts.stream()
				.collect(Collectors.groupingBy(Transaction::getTransactionType, TreeMap::new, Collectors.toList()));
		groups.forEach((type, list) -> {
			BigDecimal total = list.stream().map(Transaction::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
			double avg = list.stream().collect(Collectors.averagingDouble(t -> t.getAmount().doubleValue()));
			System.out.println(type + " | Count: " + list.size() + " | Total: " + total + " | Average: "
					+ String.format("%.2f", avg));
		});
		System.out.println("Maximum: " + ts.stream().max(Comparator.comparing(Transaction::getAmount)).orElse(null));
		System.out.println("Minimum: " + ts.stream().min(Comparator.comparing(Transaction::getAmount)).orElse(null));
		System.out.println("Above 50000: " + ts.stream()
				.filter(t -> t.getAmount().compareTo(new BigDecimal("50000")) > 0).collect(Collectors.toList()));
		System.out.println(
				"Latest five: " + ts.stream().sorted(Comparator.comparing(Transaction::getTransactionDate).reversed())
						.limit(5).collect(Collectors.toList()));
	}

	public static void functionalDemo() {
		BankingOperation deposit = (amount, balance) -> balance + amount;
		BankingOperation withdraw = (amount, balance) -> balance - amount;
		BankingOperation interest = (rate, balance) -> balance * rate / 100;
		System.out.println("Lambda deposit/withdraw/interest: " + deposit.execute(100, 1000) + " / "
				+ withdraw.execute(100, 1000) + " / " + interest.execute(5, 1000));
	}
}
