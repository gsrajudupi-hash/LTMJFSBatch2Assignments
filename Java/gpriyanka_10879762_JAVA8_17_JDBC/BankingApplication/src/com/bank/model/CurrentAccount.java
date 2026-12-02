package com.bank.model;

/**
 * Author 	:10879762
 * Date  	:23 Nov 2026
 * Time 	:1:08:34 pm
 * Project	:BankingApplication
 */

/** Current banking account. */
public final class CurrentAccount extends BankAccount {

	public CurrentAccount(long number, int customerId, double balance) {
		super(number, customerId, balance);
	}

	@Override
	public String getAccountType() {
		return "CURRENT";
	}

	@Override
	public double getMinimumBalance() {
		return 5000;
	}
}
