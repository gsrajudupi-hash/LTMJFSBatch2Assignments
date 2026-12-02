package com.bank.model;

/**
 * Author 	:10879762
 * Date  	:23 Nov 2026
 * Time 	:1:08:41 pm
 * Project	:BankingApplication
*/

/** Loan banking account. */
public non-sealed class LoanAccount extends BankAccount {

	public LoanAccount(long number, int customerId, double balance) {
		super(number, customerId, balance);
	}

	@Override
	public String getAccountType() {
		return "LOAN";
	}

	@Override
	public double getMinimumBalance() {
		return 0;
	}
}