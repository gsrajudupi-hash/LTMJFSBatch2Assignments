package com.bank.model;

public final class CurrentAccount extends BankAccount {
	public CurrentAccount(long number, int customerId, double balance) {
		super(number, customerId, "CURRENT", balance);
	}

	@Override
	public double minimumBalance() {
		return 5000.0;
	}

	@Override
	public String accountInformation() {
		return "Current account; minimum balance: " + minimumBalance();
	}
}
