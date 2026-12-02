package com.bank.util;

import com.bank.model.BankAccount;
import com.bank.model.Customer;
import com.bank.service.BankingService;

/**
 * Author :10879762 
 * Date :23 Nov 2026 
 * Time :1:12:13 pm 
 * Project:BankingApplication
 */

public final class SampleData {

	private SampleData() {
	}

	public static void load(BankingService s) {

		String[][] people = { { "Rahul", "rahul@gmail.com", "Bangalore", "9876543210", "PREMIUM" },
				{ "Priya", "priya@gmail.com", "Mangalore", "9876543211", "REGULAR" },
				{ "Arun", "arun@gmail.com", "Mysore", "9876543212", "PREMIUM" },
				{ "Sneha", "sneha@gmail.com", "Udupi", "9876543213", "REGULAR" },
				{ "Kiran", "kiran@gmail.com", "Bangalore", "9876543214", "PREMIUM" },
				{ "Asha", "asha@gmail.com", "Bangalore", "9876543215", "REGULAR" },
				{ "Deepa", "deepa@gmail.com", "Mangalore", "9876543216", "PREMIUM" },
				{ "Vikram", "vikram@gmail.com", "Mysore", "9876543217", "REGULAR" },
				{ "Anil", "anil@gmail.com", "Udupi", "9876543218", "PREMIUM" },
				{ "Meera", "meera@gmail.com", "Bangalore", "9876543219", "REGULAR" } };

		for (int i = 0; i < people.length; i++) {
			String[] v = people[i];
			s.addCustomer(new Customer(101 + i, v[0], v[1], v[2], v[3], v[4]));
		}

		for (int i = 0; i < 15; i++) {

			String type = i % 3 == 0 ? "SAVINGS" : i % 3 == 1 ? "CURRENT" : "LOAN";
			s.addAccount(101 + i % 10, type, 20000 + i * 9000);
		}

		for (BankAccount a : s.getAccounts()) {
			s.deposit(a.getAccountNumber(), 1500);
			s.withdraw(a.getAccountNumber(), 500);
		}
		s.transfer(s.getAccounts().get(0).getAccountNumber(), s.getAccounts().get(1).getAccountNumber(), 2500);
	}
}