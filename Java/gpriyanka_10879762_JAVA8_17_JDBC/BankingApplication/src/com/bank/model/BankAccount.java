package com.bank.model;

/**
 * Author :10879762 
 * Date :23 Nov 2026 
 * Time :1:08:17 pm 
 * Project :BankingApplication
 */

public sealed abstract class BankAccount permits SavingsAccount, CurrentAccount, LoanAccount {

	private final long accountNumber;
	private final int customerId;
	private double balance;
	private String status;

	protected BankAccount(long number, int customerId, double balance) {
		if (number <= 0 || customerId <= 0 || !Double.isFinite(balance) || balance < 0)
			throw new IllegalArgumentException("Invalid account");
		this.accountNumber = number;
		this.customerId = customerId;
		this.balance = balance;
		this.status = "ACTIVE";

	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public int getCustomerId() {
		return customerId;
	}

	public synchronized double getBalance() {
		return balance;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String s) {
		if (!"ACTIVE".equals(s) && !"INACTIVE".equals(s))
			throw new IllegalArgumentException("Status");
		status = s;
	}

	public abstract String getAccountType();

	public abstract double getMinimumBalance();

	public synchronized void setBalance(double v) {
		if (!Double.isFinite(v) || v < 0)
			throw new IllegalArgumentException("Balance");
		balance = v;
	}

	@Override
	public String toString() {
		return getAccountType() + " Account{" + accountNumber + ", customer=" + customerId + ", balance="
				+ String.format("%.2f", getBalance()) + ", " + status + "}";
	}
}
