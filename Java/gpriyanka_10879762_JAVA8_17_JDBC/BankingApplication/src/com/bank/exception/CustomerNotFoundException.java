package com.bank.exception;

/**
 * Author 	:10879762
 * Date  	:23 Nov 2026
 * Time 	:1:11:35 pm
 * Project	:BankingApplication
*/

/** Domain-specific banking failure. */
public class CustomerNotFoundException extends RuntimeException {

	public CustomerNotFoundException(String message) {
		super(message);
	}
}
