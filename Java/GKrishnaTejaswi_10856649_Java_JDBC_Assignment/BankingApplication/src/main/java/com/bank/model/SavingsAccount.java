package com.bank.model;

public final class SavingsAccount extends BankAccount {
	public SavingsAccount(long number, int customerId, double balance) {
		super(number, customerId, "SAVINGS", balance);
	}

	@Override
	public double minimumBalance() {
		return 1000.0;
	}

	@Override
	public String accountInformation() {
		return "Savings account; minimum balance: " + minimumBalance();
	}
}
