package com.bank.functional;

/**
 * Author 	:10879762
 * Date  	:23 Nov 2026
 * Time 	:1:10:22 pm
 * Project	:BankingApplication
 */

/** Java 8 single abstract method interface. */

@FunctionalInterface
public interface BankingOperation {

	double execute(double amount, double balance);
}
