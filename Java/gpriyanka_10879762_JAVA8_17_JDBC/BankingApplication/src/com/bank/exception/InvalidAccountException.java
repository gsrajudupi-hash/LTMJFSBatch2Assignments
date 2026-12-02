package com.bank.exception;

/**
 * Author 	:10879762
 * Date  	:23 Nov 2026
 * Time 	:1:10:52 pm
 * Project	:BankingApplication
*/

/** Domain-specific banking failure. */
public class InvalidAccountException extends RuntimeException {

	public InvalidAccountException(String message) {
		super(message);
	}
}
