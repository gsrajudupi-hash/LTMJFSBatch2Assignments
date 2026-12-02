package com.bank.model;

/**
 * Author 	:10879762
 * Date  	:23 Nov 2026
 * Time 	:1:08:28 pm
 * Project	:BankingApplication
*/

/** Savings banking account. */
public final class SavingsAccount extends BankAccount {

	public SavingsAccount(long number, int customerId, double balance) {
		super(number, customerId, balance);
	}

	@Override
	public String getAccountType() {
		return "SAVINGS";
	}

	@Override
	public double getMinimumBalance() {
		return 1000;
	}
}