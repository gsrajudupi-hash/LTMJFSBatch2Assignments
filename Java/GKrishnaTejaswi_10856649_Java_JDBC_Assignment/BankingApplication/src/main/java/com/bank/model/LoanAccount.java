package com.bank.model;

public non-sealed class LoanAccount extends BankAccount {
	public LoanAccount(long number, int customerId, double balance) {
		super(number, customerId, "LOAN", balance);
	}

	@Override
	public double minimumBalance() {
		return 0.0;
	}

	@Override
	public String accountInformation() {
		return "Loan account; outstanding amount: " + getBalance();
	}
}
