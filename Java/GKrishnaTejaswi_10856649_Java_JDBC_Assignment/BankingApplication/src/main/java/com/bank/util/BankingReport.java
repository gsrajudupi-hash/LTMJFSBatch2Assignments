package com.bank.util;

import com.bank.model.*;
import com.bank.service.BankingService;
import com.bank.functional.BankingOperation;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

public class BankingReport {
	private final BankingService service;

	public BankingReport(BankingService service) {
		this.service = service;
	}

	public void demonstrateJava8Features() {
		List<Customer> customers = service.getCustomers();

		Predicate<Customer> premium = c -> c.getCustomerType().equalsIgnoreCase("PREMIUM");
		Predicate<Customer> bangalore = c -> c.getCity().equalsIgnoreCase("Bangalore");
		Predicate<Customer> mangalore = c -> c.getCity().equalsIgnoreCase("Mangalore");
		Predicate<Customer> idAbove105 = c -> c.getCustomerId() > 105;
		Consumer<Customer> displayCustomer = System.out::println;
		Function<Customer, String> getCustomerName = Customer::getName;
		Supplier<Long> accountNumberGenerator = () -> System.currentTimeMillis();

		System.out.println("\\n--- Predicates ---");
		customers.stream().filter(premium).forEach(displayCustomer);
		customers.stream().filter(bangalore).forEach(displayCustomer);
		customers.stream().filter(mangalore).forEach(displayCustomer);
		customers.stream().filter(idAbove105).forEach(displayCustomer);

		System.out.println("\\n--- Names using map ---");
		customers.stream().map(getCustomerName).forEach(System.out::println);

		System.out.println("\\n--- Sorting ---");
		customers.stream().sorted(Comparator.comparing(Customer::getName)).forEach(System.out::println);
		customers.stream().sorted(Comparator.comparing(Customer::getName).reversed()).forEach(System.out::println);
		customers.stream().sorted(Comparator.comparingInt(Customer::getCustomerId)).forEach(System.out::println);
		customers.stream().sorted(Comparator.comparing(Customer::getCustomerType).thenComparing(Customer::getName))
				.forEach(System.out::println);

		System.out.println("Generated account number: " + accountNumberGenerator.get());

		// Lambda implementations of the custom functional interface.
		BankingOperation deposit = (amount, balance) -> balance + amount;
		BankingOperation withdrawal = (amount, balance) -> balance - amount;
		BankingOperation interest = (amount, balance) -> balance + balance * amount / 100;
		System.out.println("Deposit result: " + deposit.execute(1000, 5000));
		System.out.println("Withdrawal result: " + withdrawal.execute(1000, 5000));
		System.out.println("Interest result: " + interest.execute(5, 5000));

		System.out.println("\\n--- Stream analytics ---");
		System.out.println("Premium count: " + customers.stream().filter(premium).count());
		System.out
				.println("Customers by city: " + customers.stream().collect(Collectors.groupingBy(Customer::getCity)));
		System.out.println(
				"Partition premium/non-premium: " + customers.stream().collect(Collectors.partitioningBy(premium)));
		System.out.println("Distinct cities: " + customers.stream().map(Customer::getCity).distinct().toList());
		System.out.println("First 3 customers: " + customers.stream().limit(3).toList());
		System.out.println("Skip first 2: " + customers.stream().skip(2).toList());
		System.out.println(
				"Names joined: " + customers.stream().map(Customer::getName).collect(Collectors.joining(", ")));

		var accounts = service.getAccounts();
		System.out.println(
				"Highest balance: " + accounts.stream().max(Comparator.comparingDouble(BankAccount::getBalance)));
		System.out.println(
				"Lowest balance: " + accounts.stream().min(Comparator.comparingDouble(BankAccount::getBalance)));
		System.out.println("Total balance: " + accounts.stream().map(BankAccount::getBalance).reduce(0.0, Double::sum));
		System.out.println(
				"Average balance: " + accounts.stream().mapToDouble(BankAccount::getBalance).average().orElse(0));
		System.out.println("Account count by type: " + service.accountsByType());
		System.out.println("Balance by type: " + service.balanceByAccountType());

		// flatMap: flatten each customer's list of accounts into one stream.
		System.out.println("Flattened account numbers: " + customers.stream()
				.map(c -> accounts.stream().filter(a -> a.getCustomerId() == c.getCustomerId()).toList())
				.flatMap(List::stream).map(BankAccount::getAccountNumber).toList());

		// Optional methods.
		Optional<Customer> found = service.optionalCustomer(101);
		System.out.println("orElse: " + found.orElse(new Customer(999, "Default", "-", "-", "-", "REGULAR")));
		System.out.println(
				"orElseGet: " + found.orElseGet(() -> new Customer(998, "Generated", "-", "-", "-", "REGULAR")));
		found.ifPresent(c -> System.out.println("ifPresent: " + c));
		System.out.println("orElseThrow: " + found.orElseThrow());

		// Method references: static, instance and constructor.
		customers.stream().map(Customer::getName).forEach(System.out::println);
		Consumer<Customer> instancePrinter = this::printCustomer;
		customers.stream().limit(1).forEach(instancePrinter);
		Supplier<ArrayList<Customer>> listFactory = ArrayList::new;
		System.out.println("Constructor reference created list size: " + listFactory.get().size());

		// Java 17 records.
		var customerRecord = new com.bank.record.CustomerRecord(101, "Rahul", "Bangalore", "PREMIUM");
		var transactionRecord = new com.bank.record.TransactionRecord(1, 100001, "DEPOSIT", 5000);
		System.out.println(customerRecord + " | name accessor=" + customerRecord.name());
		System.out.println(transactionRecord);
		System.out.println("Record equality: "
				+ customerRecord.equals(new com.bank.record.CustomerRecord(101, "Rahul", "Bangalore", "PREMIUM")));

		// Pattern matching for instanceof with sealed hierarchy.
		for (BankAccount account : accounts) {
			if (account instanceof SavingsAccount savings)
				System.out.println(savings.accountInformation());
			else if (account instanceof CurrentAccount current)
				System.out.println(current.accountInformation());
			else if (account instanceof LoanAccount loan)
				System.out.println(loan.accountInformation());
		}

		// Switch expression.
		for (String type : List.of("DEPOSIT", "INTEREST", "WITHDRAW", "LOAN_PAYMENT", "TRANSFER", "OTHER")) {
			String category = switch (type) {
			case "DEPOSIT", "INTEREST" -> "CREDIT";
			case "WITHDRAW", "LOAN_PAYMENT" -> "DEBIT";
			case "TRANSFER" -> "TRANSFER";
			default -> "UNKNOWN";
			};
			System.out.println(type + " => " + category);
		}

		// Date/time formatting.
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		service.getTransactions().stream().limit(3)
				.forEach(t -> System.out.println(t.getTransactionDate().format(formatter)));

		// Transaction statistics.
		System.out.println("Transaction counts: " + service.transactionCountsByType());
		System.out.println("Total deposits: " + service.totalDeposits());
		System.out.println("Total withdrawals: " + service.totalWithdrawals());
		System.out.println("Highest transaction: " + service.highestTransaction());
		System.out.println("Lowest transaction: " + service.lowestTransaction());
		System.out.println("Average transaction: " + service.averageTransaction());
		System.out.println("Transactions above 50000: " + service.transactionsAbove(50000));
		System.out.println("High-value customers: " + service.highValueCustomers(100000));
		System.out.println("Top 3 customers: " + service.topThreeCustomers());
	}

	private void printCustomer(Customer c) {
		System.out.println("Printed through instance method: " + c);
	}
}
