package com.bank.model;

public sealed abstract class BankAccount permits SavingsAccount, CurrentAccount, LoanAccount {
	private final long accountNumber;
	private final int customerId;
	private final String accountType;
	private double balance;
	private String status;

	protected BankAccount(long accountNumber, int customerId, String accountType, double openingBalance) {
		if (accountNumber <= 0 || customerId <= 0 || openingBalance < 0)
			throw new IllegalArgumentException("Invalid account details");
		this.accountNumber = accountNumber;
		this.customerId = customerId;
		this.accountType = accountType;
		this.balance = openingBalance;
		this.status = "ACTIVE";
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public int getCustomerId() {
		return customerId;
	}

	public String getAccountType() {
		return accountType;
	}

	public double getBalance() {
		return balance;
	}

	public String getStatus() {
		return status;
	}

	public void credit(double amount) {
		balance += amount;
	}

	public void debit(double amount) {
		balance -= amount;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public abstract double minimumBalance();

	public abstract String accountInformation();

	@Override
	public String toString() {
		return "Account{number=" + accountNumber + ", customerId=" + customerId + ", type='" + accountType
				+ "', balance=" + balance + ", status='" + status + "'}";
	}
}
