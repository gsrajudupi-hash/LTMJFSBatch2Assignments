package com.bfs.service;

import com.bfs.model.*;
import com.bfs.exception.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

public class BankingService {
	private final List<Customer> customerList = new ArrayList<>();
	private final List<BankAccount> accountList = new ArrayList<>();
	private final List<Transaction> transactionList = new ArrayList<>();
	private long nextTransactionId = 1;

	public List<Customer> customers() {
		return Collections.unmodifiableList(customerList);
	}

	public List<BankAccount> accounts() {
		return Collections.unmodifiableList(accountList);
	}

	public List<Transaction> transactions() {
		return Collections.unmodifiableList(transactionList);
	}

	public Customer customer(int id) {
		return customerList.stream().filter(c -> c.getCustomerId() == id).findFirst()
				.orElseThrow(() -> new CustomerNotFoundException("Customer not found: " + id));
	}

	public BankAccount account(long number) {
		return accountList.stream().filter(a -> a.getAccountNumber() == number).findFirst()
				.orElseThrow(() -> new InvalidAccountException("Account not found: " + number));
	}

	private void required(String value, String field) {
		if (value == null || value.trim().isEmpty())
			throw new IllegalArgumentException(field + " is required");
	}

	public void addCustomer(Customer c) {
		if (c.getCustomerId() <= 0)
			throw new IllegalArgumentException("Customer ID must be positive");
		required(c.getName(), "Name");
		required(c.getEmail(), "Email");
		required(c.getCity(), "City");
		required(c.getPhone(), "Phone");
		if (!c.getEmail().contains("@"))
			throw new IllegalArgumentException("Invalid email");
		if (!Arrays.asList("PREMIUM", "REGULAR").contains(c.getCustomerType().toUpperCase()))
			throw new IllegalArgumentException("Type must be PREMIUM or REGULAR");
		if (customerList.contains(c))
			throw new IllegalArgumentException("Duplicate customer ID");
		customerList.add(c);
	}

	public void addAccount(long number, int customerId, String type, BigDecimal openingBalance) {
		customer(customerId);
		if (number <= 0 || openingBalance == null || openingBalance.signum() < 0)
			throw new IllegalArgumentException("Invalid account number or balance");
		if (accountList.stream().anyMatch(a -> a.getAccountNumber() == number))
			throw new IllegalArgumentException("Duplicate account number");
		BankAccount a;
		switch (type.toUpperCase()) {
		case "SAVINGS":
			a = new SavingsAccount(number, customerId, openingBalance);
			break;
		case "CURRENT":
			a = new CurrentAccount(number, customerId, openingBalance);
			break;
		case "LOAN":
			a = new LoanAccount(number, customerId, openingBalance);
			break;
		default:
			throw new IllegalArgumentException("Account type must be SAVINGS, CURRENT or LOAN");
		}
		if (openingBalance.compareTo(a.minimumBalance()) < 0)
			throw new InsufficientBalanceException("Opening balance must be at least " + a.minimumBalance());
		accountList.add(a);
	}

	private void validateAmount(BigDecimal amount) {
		if (amount == null || amount.signum() <= 0)
			throw new InvalidTransactionException("Amount must be greater than zero");
	}

	private void checkActive(BankAccount a) {
		if (!"ACTIVE".equals(a.getStatus()))
			throw new InvalidAccountException("Account is not active");
	}

	private void record(BankAccount a, String type, BigDecimal amount, String note) {
		transactionList.add(new Transaction(nextTransactionId++, a.getAccountNumber(), type, amount, note));
	}

	public void deposit(long number, BigDecimal amount) {
		validateAmount(amount);
		BankAccount a = account(number);
		checkActive(a);
		a.setBalance(a.getBalance().add(amount));
		record(a, "DEPOSIT", amount, "Cash deposit");
	}

	public void withdraw(long number, BigDecimal amount) {
		validateAmount(amount);
		BankAccount a = account(number);
		checkActive(a);
		if (a.getBalance().subtract(amount).compareTo(a.minimumBalance()) < 0)
			throw new InsufficientBalanceException("Minimum balance required: " + a.minimumBalance());
		a.setBalance(a.getBalance().subtract(amount));
		record(a, "WITHDRAW", amount, "Cash withdrawal");
	}

	public void transfer(long from, long to, BigDecimal amount) {
		validateAmount(amount);
		if (from == to)
			throw new InvalidTransactionException("Accounts must be different");
		BankAccount source = account(from), target = account(to);
		checkActive(source);
		checkActive(target);
		if (source.getBalance().subtract(amount).compareTo(source.minimumBalance()) < 0)
			throw new InsufficientBalanceException("Insufficient balance for transfer");
		source.setBalance(source.getBalance().subtract(amount));
		target.setBalance(target.getBalance().add(amount));
		record(source, "TRANSFER_OUT", amount, "To account " + to);
		record(target, "TRANSFER_IN", amount, "From account " + from);
	}

	public BigDecimal checkBalance(long number) {
		return account(number).getBalance();
	}

	public void calculateInterest(long number, BigDecimal rate) {
		validateAmount(rate);
		BankAccount a = account(number);
		checkActive(a);
		if (!(a instanceof SavingsAccount))
			throw new InvalidTransactionException("Interest applies only to savings accounts");
		BigDecimal interest = a.getBalance().multiply(rate).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
		a.setBalance(a.getBalance().add(interest));
		record(a, "INTEREST", interest, "Interest credited");
	}

	public List<Transaction> history(long number) {
		account(number);
		return transactionList.stream().filter(t -> t.getAccountNumber() == number).collect(Collectors.toList());
	}

	public Map<Integer, BigDecimal> balanceByCustomer() {
		return accountList.stream().collect(Collectors.groupingBy(BankAccount::getCustomerId,
				Collectors.reducing(BigDecimal.ZERO, BankAccount::getBalance, BigDecimal::add)));
	}

	
}
