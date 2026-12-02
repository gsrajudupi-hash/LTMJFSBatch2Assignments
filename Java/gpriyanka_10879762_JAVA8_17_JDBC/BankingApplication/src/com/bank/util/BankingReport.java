package com.bank.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import com.bank.model.BankAccount;
import com.bank.model.CurrentAccount;
import com.bank.model.Customer;
import com.bank.model.LoanAccount;
import com.bank.model.SavingsAccount;
import com.bank.model.Transaction;
import com.bank.records.AccountSummary;
import com.bank.records.CustomerRecord;
import com.bank.records.TransactionRecord;
import com.bank.service.BankingService;

/**
 * Author :10879762 
 * Date :23 Nov 2026 
 * Time :1:12:05 pm 
 * Project:BankingApplication
 */

public final class BankingReport {

	private BankingReport() {

	}

	@FunctionalInterface
	private interface CustomerRecordFactory {
		CustomerRecord create(int id, String name, String city, String type);
	}

	public static String category(String type) {
		return switch (type) {
		case "DEPOSIT", "INTEREST" -> "CREDIT";

		case "WITHDRAW", "LOAN_PAYMENT" -> "DEBIT";

		case "TRANSFER", "TRANSFER_IN", "TRANSFER_OUT" -> "TRANSFER";

		default -> "UNKNOWN";
		};
	}

	public static void customerReport(BankingService s) {

		List<Customer> c = s.getCustomers();

		Predicate<Customer> premium = x -> "PREMIUM".equals(x.getCustomerType()),
				bangalore = x -> "Bangalore".equalsIgnoreCase(x.getCity()),
				mangalore = x -> "Mangalore".equalsIgnoreCase(x.getCity()), idAbove105 = x -> x.getCustomerId() > 105;

				Consumer<Customer> displayCustomer = System.out::println;

				Function<Customer, String> getCustomerName = Customer::getName;

				System.out.println("PREMIUM:");

				c.stream().filter(premium).forEach(displayCustomer);

				System.out.println("BANGALORE:");

				c.stream().filter(bangalore).forEach(displayCustomer);

				System.out.println("MANGALORE:");

				c.stream().filter(mangalore).forEach(displayCustomer);

				System.out.println("NAMES STARTING A:");

				c.stream().filter(x -> x.getName().startsWith("A")).forEach(displayCustomer);

				System.out.println("ID > 105:");

				c.stream().filter(idAbove105).forEach(displayCustomer);

				System.out.println("Names: " + c.stream().map(getCustomerName).collect(Collectors.joining(", ")));

				System.out.println("Names ASC: " + c.stream().sorted(Comparator.comparing(Customer::getName)).toList());

				System.out.println(
						"Names DESC: " + c.stream().sorted(Comparator.comparing(Customer::getName).reversed()).toList());

				System.out.println("By ID: " + c.stream().sorted(Comparator.comparingInt(Customer::getCustomerId)).toList());

				System.out.println("By type then name: " + c.stream()
				.sorted(Comparator.comparing(Customer::getCustomerType).thenComparing(Customer::getName)).toList());

				System.out.println(
						"By city: " + c.stream().collect(Collectors.groupingBy(Customer::getCity, Collectors.counting())));

				System.out.println("Premium count: " + c.stream().filter(premium).count());

				System.out.println("Premium partition: " + c.stream().collect(
						Collectors.partitioningBy(premium, Collectors.mapping(Customer::getName, Collectors.toList()))));

				System.out.println("Top 3 customers by combined balances: " + c.stream()
				.sorted(Comparator.comparingDouble((Customer x) -> s.getAccounts().stream()
						.filter(a -> a.getCustomerId() == x.getCustomerId()).mapToDouble(BankAccount::getBalance).sum())
						.reversed())
				.limit(3).map(Customer::getName).toList());

				System.out
				.println(
						"High value customers (> INR 100000): " + c.stream()
						.filter(x -> s.getAccounts().stream()
								.filter(a -> a.getCustomerId() == x.getCustomerId())
								.mapToDouble(BankAccount::getBalance).sum() > 100000)
						.map(Customer::getName).toList());

				System.out.println("Optional existing: ");
				s.optionalCustomer(101).ifPresent(displayCustomer);

				System.out.println("orElse: " + s.optionalCustomer(-1).map(Customer::getName).orElse("Unknown"));

				System.out.println(
						"orElseGet: " + s.optionalCustomer(-1).map(Customer::getName).orElseGet(() -> "Generated fallback"));

				try {
					s.optionalCustomer(-1).orElseThrow(() -> new IllegalArgumentException("Not found"));
				} catch (IllegalArgumentException e) {
					System.out.println("orElseThrow handled: " + e.getMessage());
				}

				CustomerRecord r = new CustomerRecord(c.get(0).getCustomerId(), c.get(0).getName(), c.get(0).getCity(),
						c.get(0).getCustomerType());

				CustomerRecordFactory constructorReference = CustomerRecord::new;
				System.out.println("Constructor reference: "
						+ constructorReference.create(r.customerId(), r.name(), r.city(), r.customerType()));

				System.out.println("Record: " + r + ", accessor: " + r.name() + ", equals: "
						+ r.equals(new CustomerRecord(r.customerId(), r.name(), r.city(), r.customerType())) + ", hashCode: "
						+ r.hashCode());
	}

	public static void accountReport(BankingService s) {
		List<BankAccount> a = s.getAccounts();
		System.out.println(
				"Highest: " + a.stream().max(Comparator.comparingDouble(BankAccount::getBalance)).orElse(null));

		System.out
		.println("Lowest: " + a.stream().min(Comparator.comparingDouble(BankAccount::getBalance)).orElse(null));
		System.out.println("Total via map reduce: " + a.stream().map(BankAccount::getBalance).reduce(0.0, Double::sum));

		System.out.println("Average: " + a.stream().collect(Collectors.averagingDouble(BankAccount::getBalance)));

		System.out.println("Count by type: "
				+ a.stream().collect(Collectors.groupingBy(BankAccount::getAccountType, Collectors.counting())));

		System.out.println("Balance by type: " + a.stream().collect(
				Collectors.groupingBy(BankAccount::getAccountType, Collectors.summingDouble(BankAccount::getBalance))));

		System.out.println("Distinct types: " + a.stream().map(BankAccount::getAccountType).distinct().toList());

		System.out.println("Page 2 (skip 5 limit 5): " + a.stream().skip(5).limit(5).toList());

		System.out.println("Customer accounts flatMap: " + s.getCustomers().stream()
				.flatMap(c -> a.stream().filter(x -> x.getCustomerId() == c.getCustomerId())).count());

		a.stream().limit(3).forEach(x -> {
			if (x instanceof SavingsAccount savings)
				System.out.println("Savings min " + savings.getMinimumBalance());
			else if (x instanceof CurrentAccount current)
				System.out.println("Current min " + current.getMinimumBalance());
			else if (x instanceof LoanAccount loan)
				System.out.println("Loan min " + loan.getMinimumBalance());
		});

		System.out.println("Record snapshot: " + a.stream().limit(1)
				.map(x -> new AccountSummary(x.getAccountNumber(), x.getAccountType(), x.getBalance(), x.getStatus()))
				.toList());
	}

	public static void transactionReport(BankingService s) {

		List<Transaction> t = s.getTransactions();

		System.out.println("Transaction count: " + t.size());

		System.out.println("Deposits total: " + t.stream().filter(x -> x.getTransactionType().equals("DEPOSIT"))
				.mapToDouble(Transaction::getAmount).sum());

		System.out.println("Withdrawals total: " + t.stream().filter(x -> x.getTransactionType().equals("WITHDRAW"))
				.mapToDouble(Transaction::getAmount).sum());

		System.out
		.println("Highest: " + t.stream().max(Comparator.comparingDouble(Transaction::getAmount)).orElse(null));

		System.out
		.println("Lowest: " + t.stream().min(Comparator.comparingDouble(Transaction::getAmount)).orElse(null));

		System.out.println("Average: " + t.stream().collect(Collectors.averagingDouble(Transaction::getAmount)));

		System.out.println("Counts by type: "
				+ t.stream().collect(Collectors.groupingBy(Transaction::getTransactionType, Collectors.counting())));

		System.out.println("Type summary (count, total, average): " + t.stream().collect(Collectors
				.groupingBy(Transaction::getTransactionType, Collectors.summarizingDouble(Transaction::getAmount))));

		System.out.println("Above 50000: " + t.stream().filter(x -> x.getAmount() > 50000).toList());

		System.out.println(
				"Transfers: " + t.stream().filter(x -> x.getTransactionType().startsWith("TRANSFER")).toList());

		System.out.println("Sorted: " + t.stream().sorted(
				Comparator.comparing(Transaction::getTransactionDate).thenComparingLong(Transaction::getTransactionId))
				.toList());

		System.out
		.println(
				"Latest five: " + t.stream()
				.sorted(Comparator.comparing(Transaction::getTransactionDate)
						.thenComparingLong(Transaction::getTransactionId).reversed())
				.limit(5).toList());

		System.out.println("Categories: " + t.stream().map(x -> category(x.getTransactionType())).distinct().toList());

		if (!t.isEmpty()) {
			Transaction x = t.get(0);

			if (x.getTransactionId() <= Integer.MAX_VALUE)

				System.out.println("Transaction record: " + new TransactionRecord((int) x.getTransactionId(),
						x.getAccountNumber(), x.getTransactionType(), x.getAmount()));
		}
	}

	public static String statement(BankingService s, long number) {

		BankAccount a = s.account(number);
		Customer c = s.findCustomer(a.getCustomerId());
		return """
				================================
				BANK ACCOUNT STATEMENT
				================================
				Account Number : %d
				Customer       : %s
				Account Type   : %s
				Balance        : INR %.2f
				Status         : %s
				Generated      : %s
				================================
				""".formatted(number, c.getName(), a.getAccountType(), a.getBalance(), a.getStatus(),
						LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));
	}

	private static String escape(String s) {
		return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
	}

	public static void jsonExamples(BankingService s) {

		Customer c = s.getCustomers().get(0);
		BankAccount a = s.getAccounts().get(0);
		Transaction t = s.getTransactions().get(0);

		System.out.println("""
				{"customerId":%d,"name":"%s","city":"%s","customerType":"%s"}
				""".formatted(c.getCustomerId(), escape(c.getName()), escape(c.getCity()),
						escape(c.getCustomerType())));

		System.out.println("""
				{"accountNumber":%d,"customerId":%d,"accountType":"%s","balance":%.2f,"status":"%s"}
				""".formatted(a.getAccountNumber(), a.getCustomerId(), a.getAccountType(), a.getBalance(),
						a.getStatus()));

		System.out.println(
				"""
				{"transactionId":%d,"accountNumber":%d,"transactionType":"%s","amount":%.2f,"transactionDate":"%s","description":"%s"}
				"""
				.formatted(t.getTransactionId(), t.getAccountNumber(), t.getTransactionType(), t.getAmount(),
						t.getTransactionDate(), escape(t.getDescription())));

	}

	public static void generateBankingDashboard(BankingService s) {

		List<Customer> c = s.getCustomers();
		List<BankAccount> a = s.getAccounts();
		List<Transaction> t = s.getTransactions();
		double total = a.stream().map(BankAccount::getBalance).reduce(0.0, Double::sum);

		System.out.println("""
				=========== BANKING ANALYTICS DASHBOARD ===========
				Customers          : %d
				Premium customers  : %d
				Accounts           : %d
				Total balance      : INR %.2f
				Average balance    : INR %.2f
				Highest balance    : INR %.2f
				Transactions       : %d
				Total deposits     : INR %.2f
				Total withdrawals  : INR %.2f
				===================================================
				""".formatted(c.size(), c.stream().filter(x -> "PREMIUM".equals(x.getCustomerType())).count(), a.size(),
						total, a.stream().collect(Collectors.averagingDouble(BankAccount::getBalance)),
						a.stream().map(BankAccount::getBalance).max(Double::compareTo).orElse(0.0), t.size(),
						t.stream().filter(x -> x.getTransactionType().equals("DEPOSIT")).mapToDouble(Transaction::getAmount)
						.sum(),
						t.stream().filter(x -> x.getTransactionType().equals("WITHDRAW")).mapToDouble(Transaction::getAmount)
						.sum()));

		System.out.println("Accounts by type: "
				+ a.stream().collect(Collectors.groupingBy(BankAccount::getAccountType, Collectors.counting())));

		System.out.println("Customers by city: "
				+ c.stream().collect(Collectors.groupingBy(Customer::getCity, Collectors.counting())));

		System.out.println("Customer record: " + c.stream().findFirst()
				.map(x -> new CustomerRecord(x.getCustomerId(), x.getName(), x.getCity(), x.getCustomerType()))
				.orElse(null));
	}

	public static void featureDemo(BankingService s) {

		System.out.println(
				"Date: " + LocalDate.now() + ", Time: " + LocalTime.now() + ", DateTime: " + LocalDateTime.now());

		System.out.println("Formatted: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
		jsonExamples(s);
	}
}
