package com.bank;

import java.util.Scanner;

import com.bank.model.Customer;
import com.bank.service.BankingService;
import com.bank.util.BankingReport;
import com.bank.util.SampleData;

/**
 * Author 	:10879762
 * Date  	:23 Nov 2026
 * Time 	:1:05:30 pm
 * Project	:BankingApplication
*/

/** Entry point for the Java 17 BFS console application. */
public class Main {

	private static final Scanner in = new Scanner(System.in);
	private static final BankingService bank = new BankingService();

	private static String line(String prompt) {
		System.out.print(prompt);
		return in.nextLine().trim();
	}

	private static int integer(String prompt) {
		return Integer.parseInt(line(prompt));
	}

	private static long number(String prompt) {
		return Long.parseLong(line(prompt));
	}

	private static double amount(String prompt) {
		return Double.parseDouble(line(prompt));
	}

	public static void main(String[] args) {
		SampleData.load(bank);
		System.out.println("Loaded 10 customers, 15 accounts and " + bank.getTransactions().size() + " transactions.");
		while (true) {
			System.out.println("""
					=== BANKING MENU ===
					1. Add Customer
					2. Display All Customers
					3. Search Customer
					4. Add Bank Account
					5. Display All Accounts
					6. Deposit Money
					7. Withdraw Money
					8. Transfer Money
					9. Check Account Balance
					10. Display Transaction History
					11. Banking Analytics
					12. Customer Report
					13. Account Type Report
					14. Transaction Report
					15. Generate Account Statement
					16. Exit
					""");

			try {
				int choice = integer("Enter choice: ");
				switch (choice) {

				case 1 -> addCustomer();

				case 2 -> bank.getCustomers().forEach(System.out::println);

				case 3 -> System.out.println(bank.findCustomer(integer("Customer ID: ")));

				case 4 -> System.out.println("Created: " + bank.addAccount(integer("Customer ID: "),
						line("Type (SAVINGS/CURRENT/LOAN): "), amount("Opening balance: ")));

				case 5 -> bank.getAccounts().forEach(System.out::println);

				case 6 -> System.out.println("New balance: " + bank.deposit(number("Account: "), amount("Amount: ")));

				case 7 -> System.out.println("New balance: " + bank.withdraw(number("Account: "), amount("Amount: ")));

				case 8 -> {
					long source = number("Source account: "), target = number("Target account: ");
					double sum = amount("Amount: ");
					bank.transfer(source, target, sum);
					System.out.println("Transfer successful");
				}

				case 9 -> System.out.println("Balance: INR " + bank.checkBalance(number("Account: ")));

				case 10 -> bank.history(number("Account: ")).forEach(System.out::println);

				case 11 -> BankingReport.generateBankingDashboard(bank);

				case 12 -> BankingReport.customerReport(bank);

				case 13 -> BankingReport.accountReport(bank);

				case 14 -> BankingReport.transactionReport(bank);

				case 15 -> System.out.println(BankingReport.statement(bank, number("Account: ")));

				case 16 -> {
					System.out.println("Goodbye!");
					return;
				}
				default -> System.out.println("Choose 1 to 16");
				}
			} catch (RuntimeException ex) {
				System.out.println("Error: " + ex.getMessage());
			}
		}
	}

	private static void addCustomer() {
		int id = integer("Customer ID: ");
		String name = line("Name: "), email = line("Email: "), city = line("City: "), phone = line("10-digit phone: "),
				type = line("Type (PREMIUM/REGULAR): ");
		bank.addCustomer(new Customer(id, name, email, city, phone, type));
		System.out.println("Customer added");
	}
}
