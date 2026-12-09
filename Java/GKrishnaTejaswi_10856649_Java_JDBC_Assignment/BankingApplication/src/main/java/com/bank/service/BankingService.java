package com.bank.service;

import com.bank.model.*;
import com.bank.record.*;
import com.bank.exception.*;
import com.bank.functional.BankingOperation;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

public class BankingService {
	private final List<Customer> customers = new ArrayList<>();
	private final List<BankAccount> accounts = new ArrayList<>();
	private final List<Transaction> transactions = new ArrayList<>();
	private int transactionSequence = 1;

	public List<Customer> getCustomers() {
		return Collections.unmodifiableList(customers);
	}

	public List<BankAccount> getAccounts() {
		return Collections.unmodifiableList(accounts);
	}

	public List<Transaction> getTransactions() {
		return Collections.unmodifiableList(transactions);
	}

	public void addCustomer(Customer c) {
		if (customers.contains(c))
			throw new IllegalArgumentException("Customer ID already exists");
		customers.add(c);
	}

	public Customer findCustomer(int id) {
		return customers.stream().filter(c -> c.getCustomerId() == id).findFirst()
				.orElseThrow(() -> new CustomerNotFoundException("Customer not found: " + id));
	}

	public BankAccount findAccount(long number) {
		return accounts.stream().filter(a -> a.getAccountNumber() == number).findFirst()
				.orElseThrow(() -> new InvalidAccountException("Account not found: " + number));
	}

	public void addAccount(BankAccount account) {
		findCustomer(account.getCustomerId());
		if (accounts.stream().anyMatch(a -> a.getAccountNumber() == account.getAccountNumber()))
			throw new InvalidAccountException("Account number already exists");
		accounts.add(account);
	}

	private void validateAmount(double amount) {
		if (!Double.isFinite(amount) || amount <= 0)
			throw new InvalidTransactionException("Amount must be greater than zero");
	}

	private void record(BankAccount account, String type, double amount, String description) {
		transactions.add(new Transaction(transactionSequence++, account.getAccountNumber(), type, amount,
				LocalDateTime.now(), description));
	}

	public void deposit(long accountNo, double amount) {
		validateAmount(amount);
		BankAccount a = findAccount(accountNo);
		if (!"ACTIVE".equals(a.getStatus()))
			throw new InvalidAccountException("Account is not active");
		a.credit(amount);
		record(a, "DEPOSIT", amount, "Cash deposit");
	}

	public void withdraw(long accountNo, double amount) {
		validateAmount(amount);
		BankAccount a = findAccount(accountNo);
		if (!"ACTIVE".equals(a.getStatus()))
			throw new InvalidAccountException("Account is not active");
		if (a.getBalance() - amount < a.minimumBalance())
			throw new InsufficientBalanceException("Minimum balance requirement would be violated");
		a.debit(amount);
		record(a, "WITHDRAW", amount, "Cash withdrawal");
	}

	public void transfer(long sourceNo, long targetNo, double amount) {
		validateAmount(amount);
		if (sourceNo == targetNo)
			throw new InvalidTransactionException("Source and target must differ");
		BankAccount source = findAccount(sourceNo), target = findAccount(targetNo);
		if (!"ACTIVE".equals(source.getStatus()) || !"ACTIVE".equals(target.getStatus()))
			throw new InvalidAccountException("Both accounts must be active");
		if (source.getBalance() - amount < source.minimumBalance())
			throw new InsufficientBalanceException("Insufficient balance for transfer");
		// Validation completes before either balance changes.
		source.debit(amount);
		target.credit(amount);
		record(source, "TRANSFER", amount, "Transfer to " + targetNo);
		record(target, "TRANSFER", amount, "Transfer from " + sourceNo);
	}

	public void calculateInterest(long accountNo, double annualRatePercent) {
		if (annualRatePercent < 0)
			throw new InvalidTransactionException("Rate cannot be negative");
		BankAccount a = findAccount(accountNo);
		double interest = a.getBalance() * annualRatePercent / 100.0;
		if (interest > 0) {
			a.credit(interest);
			record(a, "INTEREST", interest, "Interest credited");
		}
	}

	public double checkBalance(long accountNo) {
		return findAccount(accountNo).getBalance();
	}

	public Optional<Customer> optionalCustomer(int id) {
		return customers.stream().filter(c -> c.getCustomerId() == id).findFirst();
	}

	public List<Transaction> transactionsFor(long accountNo) {
		return transactions.stream().filter(t -> t.getAccountNumber() == accountNo).toList();
	}

	public Map<String, List<Customer>> customersByCity() {
		return customers.stream().collect(Collectors.groupingBy(Customer::getCity));
	}

	public Map<String, Long> accountsByType() {
		return accounts.stream().collect(Collectors.groupingBy(BankAccount::getAccountType, Collectors.counting()));
	}

	public Map<String, Double> balanceByAccountType() {
		return accounts.stream().collect(
				Collectors.groupingBy(BankAccount::getAccountType, Collectors.summingDouble(BankAccount::getBalance)));
	}

	public Map<String, Long> transactionCountsByType() {
		return transactions.stream()
				.collect(Collectors.groupingBy(Transaction::getTransactionType, Collectors.counting()));
	}

	public double totalDeposits() {
		return transactions.stream()
				.filter(t -> t.getTransactionType().equals("DEPOSIT") || t.getTransactionType().equals("INTEREST"))
				.mapToDouble(Transaction::getAmount).sum();
	}

	public double totalWithdrawals() {
		return transactions.stream().filter(t -> t.getTransactionType().equals("WITHDRAW"))
				.mapToDouble(Transaction::getAmount).sum();
	}

	public Optional<Transaction> highestTransaction() {
		return transactions.stream().max(Comparator.comparingDouble(Transaction::getAmount));
	}

	public Optional<Transaction> lowestTransaction() {
		return transactions.stream().min(Comparator.comparingDouble(Transaction::getAmount));
	}

	public double averageTransaction() {
		return transactions.stream().mapToDouble(Transaction::getAmount).average().orElse(0);
	}

	public List<Transaction> transactionsAbove(double amount) {
		return transactions.stream().filter(t -> t.getAmount() > amount).toList();
	}

	public List<Transaction> latestFiveTransactions() {
		return transactions.stream().sorted(Comparator.comparing(Transaction::getTransactionDate).reversed()).limit(5)
				.toList();
	}

	public List<Customer> highValueCustomers(double threshold) {
		Map<Integer, Double> totals = accounts.stream().collect(
				Collectors.groupingBy(BankAccount::getCustomerId, Collectors.summingDouble(BankAccount::getBalance)));
		return customers.stream().filter(c -> totals.getOrDefault(c.getCustomerId(), 0.0) > threshold).toList();
	}

	public List<Customer> topThreeCustomers() {
		Map<Integer, Double> totals = accounts.stream().collect(
				Collectors.groupingBy(BankAccount::getCustomerId, Collectors.summingDouble(BankAccount::getBalance)));
		return customers.stream().sorted(
				Comparator.comparingDouble((Customer c) -> totals.getOrDefault(c.getCustomerId(), 0.0)).reversed())
				.limit(3).toList();
	}

	public String generateBankingDashboard() {
		long premium = customers.stream().filter(c -> c.getCustomerType().equalsIgnoreCase("PREMIUM")).count();
		double total = accounts.stream().map(BankAccount::getBalance).reduce(0.0, Double::sum);
		double average = accounts.stream().mapToDouble(BankAccount::getBalance).average().orElse(0);
		double highest = accounts.stream().mapToDouble(BankAccount::getBalance).max().orElse(0);
		String citySummary = customersByCity().entrySet().stream().map(e -> e.getKey() + "=" + e.getValue().size())
				.collect(Collectors.joining(", "));
		return """
				================= BANKING ANALYTICS DASHBOARD =================
				Total customers       : %d
				Premium customers     : %d
				Total accounts        : %d
				Total balance         : %.2f
				Average balance       : %.2f
				Highest balance       : %.2f
				Total transactions    : %d
				Deposits + interest   : %.2f
				Withdrawals           : %.2f
				Accounts by type      : %s
				Customers by city     : %s
				================================================================
				""".formatted(customers.size(), premium, accounts.size(), total, average, highest, transactions.size(),
				totalDeposits(), totalWithdrawals(), accountsByType(), citySummary);
	}

	public String accountStatement(long accountNo) {
		BankAccount a = findAccount(accountNo);
		Customer c = findCustomer(a.getCustomerId());
		return """
				================================
				       BANK ACCOUNT STATEMENT
				================================
				Account Number : %d
				Customer       : %s
				Account Type   : %s
				Balance        : %.2f
				Status         : %s
				Generated At   : %s
				================================
				""".formatted(a.getAccountNumber(), c.getName(), a.getAccountType(), a.getBalance(), a.getStatus(),
				LocalDateTime.now());
	}

	public String customerJson(Customer c) {
		return """
				{"customerId": %d, "name": "%s", "city": "%s", "customerType": "%s"}
				""".formatted(c.getCustomerId(), c.getName(), c.getCity(), c.getCustomerType());
	}

	public String accountJson(BankAccount a) {
		return """
				{"accountNumber": %d, "customerId": %d, "accountType": "%s", "balance": %.2f, "status": "%s"}
				""".formatted(a.getAccountNumber(), a.getCustomerId(), a.getAccountType(), a.getBalance(),
				a.getStatus());
	}

	public String transactionJson(Transaction t) {
		return """
				{"transactionId": %d, "accountNumber": %d, "transactionType": "%s", "amount": %.2f}
				""".formatted(t.getTransactionId(), t.getAccountNumber(), t.getTransactionType(), t.getAmount());
	}

	public void loadSampleData() {
		addCustomer(new Customer(101, "Rahul", "rahul@gmail.com", "Bangalore", "9876543210", "PREMIUM"));
		addCustomer(new Customer(102, "Priya", "priya@gmail.com", "Mangalore", "9876543211", "REGULAR"));
		addCustomer(new Customer(103, "Arun", "arun@gmail.com", "Mysore", "9876543212", "PREMIUM"));
		addCustomer(new Customer(104, "Sneha", "sneha@gmail.com", "Udupi", "9876543213", "REGULAR"));
		addCustomer(new Customer(105, "Kiran", "kiran@gmail.com", "Bangalore", "9876543214", "PREMIUM"));
		addCustomer(new Customer(106, "Ananya", "ananya@gmail.com", "Hyderabad", "9876543215", "REGULAR"));
		addCustomer(new Customer(107, "Vikram", "vikram@gmail.com", "Chennai", "9876543216", "PREMIUM"));
		addCustomer(new Customer(108, "Asha", "asha@gmail.com", "Mangalore", "9876543217", "REGULAR"));
		addCustomer(new Customer(109, "Rohan", "rohan@gmail.com", "Pune", "9876543218", "PREMIUM"));
		addCustomer(new Customer(110, "Meera", "meera@gmail.com", "Hyderabad", "9876543219", "REGULAR"));

		addAccount(new SavingsAccount(100001, 101, 85000));
		addAccount(new CurrentAccount(100002, 102, 125000));
		addAccount(new SavingsAccount(100003, 103, 65000));
		addAccount(new CurrentAccount(100004, 104, 210000));
		addAccount(new SavingsAccount(100005, 105, 99000));
		addAccount(new SavingsAccount(100006, 106, 45000));
		addAccount(new LoanAccount(100007, 107, 300000));
		addAccount(new CurrentAccount(100008, 108, 75000));
		addAccount(new SavingsAccount(100009, 109, 155000));
		addAccount(new SavingsAccount(100010, 110, 55000));
		addAccount(new CurrentAccount(100011, 101, 60000));
		addAccount(new SavingsAccount(100012, 102, 35000));
		addAccount(new SavingsAccount(100013, 103, 80000));
		addAccount(new CurrentAccount(100014, 104, 90000));
		addAccount(new SavingsAccount(100015, 105, 120000));

		deposit(100001, 5000);
		withdraw(100002, 10000);
		deposit(100003, 2500);
		deposit(100004, 12000);
		withdraw(100005, 4000);
		transfer(100006, 100008, 5000);
		deposit(100007, 15000);
		withdraw(100008, 3000);
		deposit(100009, 7500);
		withdraw(100010, 2000);
		calculateInterest(100001, 2.5);
		deposit(100011, 8000);
		withdraw(100012, 2500);
		deposit(100013, 9000);
		transfer(100014, 100015, 6000);
		// Additional sample activity so the seed data contains at least 30 transaction
		// records.
		deposit(100001, 1200);
		withdraw(100003, 1500);
		deposit(100004, 2200);
		deposit(100005, 3100);
		withdraw(100006, 1000);
		deposit(100008, 1800);
		withdraw(100009, 2500);
		deposit(100010, 4000);
		deposit(100011, 2700);
		withdraw(100013, 2000);
		deposit(100014, 3500);
		withdraw(100015, 1200);
	}
}
