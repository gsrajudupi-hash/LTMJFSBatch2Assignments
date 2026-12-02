package com.bank.exception;

/**
 * Author 	:10879762
 * Date  	:23 Nov 2026
 * Time 	:1:11:11 pm
 * Project	:BankingApplication
*/
/** Domain-specific banking failure. */
public class InsufficientBalanceException extends RuntimeException {

	public InsufficientBalanceException(String message) {
		super(message);
	}
}
