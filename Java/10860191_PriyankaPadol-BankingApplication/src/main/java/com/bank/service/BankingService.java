package com.bank.service;

import com.bank.model.BankAccount;
import com.bank.model.Customer;
import com.bank.model.Transaction;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.bank.exception.CustomerNotFoundException;
import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAccountException;
import com.bank.exception.InvalidTransactionException;

public class BankingService {

	private final List<Transaction> transactions = new ArrayList<>();
	private int transactionCounter = 1;

	private void recordTransaction(long accountNumber, String type, double amount, String description) {

		Transaction transaction = new Transaction(transactionCounter++, accountNumber, type, amount,
				LocalDateTime.now(), description);

		transactions.add(transaction);
	}

	// Deposit money
	public void deposit(BankAccount account, double amount) {

		if (amount <= 0) {
			throw new InvalidTransactionException("Deposit amount must be greater than zero");
		}

		account.setBalance(account.getBalance() + amount);

		System.out.println("Deposit successful: " + amount);

		recordTransaction(account.getAccountNumber(), "DEPOSIT", amount, "Money deposited successfully");

	}

	// Withdraw money
	public void withdraw(BankAccount account, double amount) {

		if (amount <= 0) {
			throw new InvalidTransactionException("Withdrawal amount must be greater than zero");
		}

		double minimumBalance = 0;

		if (account.getAccountType().equalsIgnoreCase("SAVINGS")) {
			minimumBalance = 1000;
		} else if (account.getAccountType().equalsIgnoreCase("CURRENT")) {
			minimumBalance = 5000;
		}

		if (account.getBalance() - amount < minimumBalance) {
			throw new InsufficientBalanceException(
					"Minimum balance requirement violated. Minimum balance: " + minimumBalance);
		}

		recordTransaction(account.getAccountNumber(), "WITHDRAW", amount, "Money withdrawn successfully");

	}

	// Transfer money
	public void transfer(BankAccount fromAccount, BankAccount toAccount, double amount) {

		if (amount <= 0) {
			throw new InvalidTransactionException("Transfer amount must be greater than zero");
		}

		if (amount > fromAccount.getBalance()) {
			throw new InsufficientBalanceException("Insufficient balance for transfer");
		}

		fromAccount.setBalance(fromAccount.getBalance() - amount);

		toAccount.setBalance(toAccount.getBalance() + amount);

		System.out.println("Transfer successful: " + amount);
		recordTransaction(fromAccount.getAccountNumber(), "TRANSFER", amount,
				"Transferred to account " + toAccount.getAccountNumber());

		recordTransaction(toAccount.getAccountNumber(), "TRANSFER", amount,
				"Received from account " + fromAccount.getAccountNumber());

	}

	// Check account balance
	public double checkBalance(BankAccount account) {

		if (account == null) {
			throw new IllegalArgumentException("Account cannot be null");
		}

		return account.getBalance();
	}

	// Calculate savings account interest (4% example)
	public double calculateInterest(BankAccount account) {

		if (account == null) {
			throw new IllegalArgumentException("Account cannot be null");
		}

		if (!account.getAccountType().equalsIgnoreCase("SAVINGS")) {
			throw new IllegalArgumentException("Interest calculation is available for savings accounts only");
		}

		double interest = account.getBalance() * 4 / 100;

		account.setBalance(account.getBalance() + interest);

		return interest;
	}

	public List<Transaction> getTransactionHistory() {
		return new ArrayList<>(transactions);
	}

	public void displayTransactionHistory() {

		System.out.println("\n===== TRANSACTION HISTORY =====");

		transactions.forEach(System.out::println);
	}
	
	 
	// 1. Get all deposits
	public List<Transaction> getDeposits() {
	    return transactions.stream()
	            .filter(t -> "DEPOSIT".equalsIgnoreCase(
	                    t.getTransactionType()))
	            .collect(Collectors.toList());
	}
	 
	// 2. Get all withdrawals
	public List<Transaction> getWithdrawals() {
	    return transactions.stream()
	            .filter(t -> "WITHDRAW".equalsIgnoreCase(
	                    t.getTransactionType()))
	            .collect(Collectors.toList());
	}
	 
	// 3. Get transfers
	public List<Transaction> getTransfers() {
	    return transactions.stream()
	            .filter(t -> "TRANSFER".equalsIgnoreCase(
	                    t.getTransactionType()))
	            .collect(Collectors.toList());
	}
	 
	// 4. Get transactions above a specified amount
	public List<Transaction> getTransactionsAboveAmount(double amount) {
	    return transactions.stream()
	            .filter(t -> t.getAmount() > amount)
	            .collect(Collectors.toList());
	}
	 
	// 5. Get latest five transactions
	public List<Transaction> getLatestFiveTransactions() {
	    return transactions.stream()
	            .sorted(Comparator.comparing(
	                    Transaction::getTransactionDate).reversed())
	            .limit(5)
	            .collect(Collectors.toList());
	}
	 
	// 6. Get transactions sorted by date
	public List<Transaction> getSortedTransactions() {
	    return transactions.stream()
	            .sorted(Comparator.comparing(
	                    Transaction::getTransactionDate))
	            .collect(Collectors.toList());
	}
	
	public Customer findCustomerById(
	        List<Customer> customers,
	        int customerId) {
	 
	    return customers.stream()
	            .filter(customer ->
	                    customer.getCustomerId() == customerId)
	            .findFirst()
	            .orElseThrow(() ->
	                    new CustomerNotFoundException(
	                            "Customer not found: " + customerId));
	}
	
	public BankAccount findAccountByNumber(
	        List<BankAccount> accounts,
	        long accountNumber) {
	 
	    return accounts.stream()
	            .filter(account ->
	                    account.getAccountNumber() == accountNumber)
	            .findFirst()
	            .orElseThrow(() ->
	                    new InvalidAccountException(
	                            "Account not found: " + accountNumber));
	}
	
	
	 
}