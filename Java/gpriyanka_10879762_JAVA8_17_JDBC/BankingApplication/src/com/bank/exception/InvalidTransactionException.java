package com.bank.exception;

/**
 * Author 	:10879762
 * Date  	:23 Nov 2026
 * Time 	:1:11:24 pm
 * Project	:BankingApplication
*/

/** Domain-specific banking failure. */
public class InvalidTransactionException extends RuntimeException {

	public InvalidTransactionException(String message) {
		super(message);
	}
}
