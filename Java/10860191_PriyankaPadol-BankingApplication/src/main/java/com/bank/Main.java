package com.bank;

import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

import com.bank.model.Customer;
import com.bank.exception.CustomerNotFoundException;
import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAccountException;
import com.bank.exception.InvalidTransactionException;
import com.bank.model.BankAccount;
import com.bank.model.SavingsAccount;
import com.bank.model.CurrentAccount;
import com.bank.model.LoanAccount;
import com.bank.model.Transaction;

import com.bank.service.BankingService;
import com.bank.util.BankingReport;

public class Main {

	private static Scanner scanner = new Scanner(System.in);

	private static List<Customer> customers = new ArrayList<>();

	private static List<BankAccount> accounts = new ArrayList<>();

	private static BankingService bankingService = new BankingService();

	private static BankingReport bankingReport = new BankingReport();

	private static long accountCounter = 1001;

	public static void main(String[] args) {

		System.out.println("====================================");
		System.out.println("       WELCOME TO BANKING SYSTEM");
		System.out.println("====================================");

		showMenu();
	}

	private static void showMenu() {

		int choice;

		do {

			System.out.println("\n========== BANKING MENU ==========");
			System.out.println("1. Add Customer");
			System.out.println("2. Display All Customers");
			System.out.println("3. Search Customer");
			System.out.println("4. Add Bank Account");
			System.out.println("5. Display All Accounts");
			System.out.println("6. Deposit");
			System.out.println("7. Withdraw");
			System.out.println("8. Transfer");
			System.out.println("9. Check Balance");
			System.out.println("10. Transaction History");
			System.out.println("11. Banking Analytics");
			System.out.println("12. Customer Report");
			System.out.println("13. Account Type Report");
			System.out.println("14. Transaction Report");
			System.out.println("15. Generate Account Statement");
			System.out.println("16. Exit");

			System.out.print("Enter your choice: ");

			choice = scanner.nextInt();

			switch (choice) {

			case 1 -> addCustomer();

			case 2 -> displayCustomers();

			case 3 -> searchCustomer();

			case 4 -> addBankAccount();

			case 5 -> displayAccounts();

			case 6 -> deposit();

			case 7 -> withdraw();

			case 8 -> transfer();

			case 9 -> checkBalance();

			case 10 -> transactionHistory();

			case 11 -> bankingAnalytics();

			case 12 -> customerReport();

			case 13 -> accountTypeReport();

			case 14 -> transactionReport();

			case 15 -> generateAccountStatement();

			case 16 -> System.out.println("Thank you for banking with us!");

			default -> System.out.println("Invalid choice! Try again.");
			}

		} while (choice != 16);
	}

	// Remaining menu methods will be added step by step.

	private static void addCustomer() {

		System.out.println("\n===== ADD NEW CUSTOMER =====");

		System.out.print("Enter Customer ID: ");
		int customerId = scanner.nextInt();
		scanner.nextLine();

		// Check duplicate customer ID
		boolean exists = customers.stream().anyMatch(c -> c.getCustomerId() == customerId);

		if (exists) {
			System.out.println("Customer ID already exists!");
			return;
		}

		System.out.print("Enter Customer Name: ");
		String name = scanner.nextLine();

		System.out.print("Enter Email: ");
		String email = scanner.nextLine();

		System.out.print("Enter City: ");
		String city = scanner.nextLine();

		System.out.print("Enter Phone: ");
		String phone = scanner.nextLine();

		System.out.print("Enter Customer Type (PREMIUM/REGULAR): ");
		String customerType = scanner.nextLine();

		Customer customer = new Customer(customerId, name, email, city, phone, customerType);

		customers.add(customer);

		System.out.println("Customer added successfully!");
		System.out.println(customer);
	}

	private static void displayCustomers() {

		System.out.println("\n===== ALL CUSTOMERS =====");

		if (customers.isEmpty()) {
			System.out.println("No customers available.");
			return;
		}

		customers.stream().forEach(System.out::println);

		System.out.println("Total Customers: " + customers.size());
	}

	private static void searchCustomer() {

		System.out.println("\n===== SEARCH CUSTOMER =====");

		System.out.print("Enter Customer ID: ");
		int customerId = scanner.nextInt();

		try {
			Customer customer = bankingService.findCustomerById(customers, customerId);

			System.out.println("Customer Found!");
			System.out.println(customer);

		} catch (CustomerNotFoundException e) {
			System.out.println(e.getMessage());
		}
	}

	private static void addBankAccount() {

		System.out.println("\n===== ADD BANK ACCOUNT =====");

		System.out.print("Enter Customer ID: ");
		int customerId = scanner.nextInt();

		boolean customerExists = customers.stream().anyMatch(c -> c.getCustomerId() == customerId);

		if (!customerExists) {
			System.out.println("Customer not found!");
			return;
		}

		System.out.println("1. Savings Account");
		System.out.println("2. Current Account");
		System.out.println("3. Loan Account");

		System.out.print("Select Account Type: ");
		int type = scanner.nextInt();

		System.out.print("Enter Opening Balance: ");
		double balance = scanner.nextDouble();

		long accountNumber = accountCounter++;

		BankAccount account;

		switch (type) {

		case 1:
			account = new SavingsAccount(accountNumber, customerId, balance);
			break;

		case 2:
			account = new CurrentAccount(accountNumber, customerId, balance);
			break;

		case 3:
			account = new LoanAccount(accountNumber, customerId, balance);
			break;

		default:
			System.out.println("Invalid account type!");
			return;
		}

		accounts.add(account);

		System.out.println("Account created successfully!");
		System.out.println(account);
	}

	private static void displayAccounts() {

		System.out.println("\n===== ALL BANK ACCOUNTS =====");

		if (accounts.isEmpty()) {
			System.out.println("No accounts available.");
			return;
		}

		accounts.stream().forEach(System.out::println);

		System.out.println("Total Accounts: " + accounts.size());
	}

	private static void deposit() {

		System.out.println("\n===== DEPOSIT MONEY =====");

		System.out.print("Enter Account Number: ");
		long accountNumber = scanner.nextLong();

		System.out.print("Enter Deposit Amount: ");
		double amount = scanner.nextDouble();

		try {
			BankAccount account = bankingService.findAccountByNumber(accounts, accountNumber);

			bankingService.deposit(account, amount);

			System.out.println("Deposit successful!");
			System.out.println("Updated Balance: " + account.getBalance());

		} catch (InvalidAccountException | InvalidTransactionException e) {

			System.out.println("Error: " + e.getMessage());
		}
	}

	private static void withdraw() {

		System.out.println("\n===== WITHDRAW MONEY =====");

		System.out.print("Enter Account Number: ");
		long accountNumber = scanner.nextLong();

		System.out.print("Enter Withdrawal Amount: ");
		double amount = scanner.nextDouble();

		try {
			BankAccount account = bankingService.findAccountByNumber(accounts, accountNumber);

			bankingService.withdraw(account, amount);

			System.out.println("Withdrawal successful!");
			System.out.println("Updated Balance: " + account.getBalance());

		} catch (InvalidAccountException | InsufficientBalanceException | InvalidTransactionException e) {

			System.out.println("Error: " + e.getMessage());
		}
	}

	private static void transfer() {

		System.out.println("\n===== MONEY TRANSFER =====");

		System.out.print("Enter Source Account Number: ");
		long sourceNumber = scanner.nextLong();

		System.out.print("Enter Destination Account Number: ");
		long destinationNumber = scanner.nextLong();

		System.out.print("Enter Transfer Amount: ");
		double amount = scanner.nextDouble();

		try {
			BankAccount source = bankingService.findAccountByNumber(accounts, sourceNumber);

			BankAccount destination = bankingService.findAccountByNumber(accounts, destinationNumber);

			bankingService.transfer(source, destination, amount);

			System.out.println("Transfer successful!");

			System.out.println("Source Balance: " + source.getBalance());

			System.out.println("Destination Balance: " + destination.getBalance());

		} catch (InvalidAccountException | InsufficientBalanceException | InvalidTransactionException e) {

			System.out.println("Transfer failed: " + e.getMessage());
		}
	}

	private static void checkBalance() {

		System.out.println("\n===== CHECK ACCOUNT BALANCE =====");

		System.out.print("Enter Account Number: ");
		long accountNumber = scanner.nextLong();

		try {
			BankAccount account = bankingService.findAccountByNumber(accounts, accountNumber);

			double balance = bankingService.checkBalance(account);

			System.out.println("Account Number: " + accountNumber);
			System.out.println("Account Type: " + account.getAccountType());

			System.out.println("Available Balance: Rs. " + balance);

		} catch (InvalidAccountException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	private static void transactionHistory() {

		System.out.println("\n===== TRANSACTION HISTORY =====");

		System.out.println("1. All Transactions");
		System.out.println("2. Deposits");
		System.out.println("3. Withdrawals");
		System.out.println("4. Transfers");
		System.out.println("5. Transactions Above Rs. 50000");
		System.out.println("6. Latest Five Transactions");

		System.out.print("Enter your choice: ");
		int choice = scanner.nextInt();

		switch (choice) {

		case 1:
			bankingService.displayTransactionHistory();
			break;

		case 2:
			bankingService.getDeposits().forEach(System.out::println);
			break;

		case 3:
			bankingService.getWithdrawals().forEach(System.out::println);
			break;

		case 4:
			bankingService.getTransfers().forEach(System.out::println);
			break;

		case 5:
			bankingService.getTransactionsAboveAmount(50000).forEach(System.out::println);
			break;

		case 6:
			bankingService.getLatestFiveTransactions().forEach(System.out::println);
			break;

		default:
			System.out.println("Invalid choice!");
		}
	}

	private static void bankingAnalytics() {

		System.out.println("\n===== BANKING ANALYTICS =====");

		bankingReport.generateBankingDashboard(customers, accounts, bankingService.getTransactionHistory());

		bankingReport.generateAdvancedAnalytics(customers, bankingService.getTransactionHistory());

		bankingReport.displayTopThreeCustomers(customers, accounts);
	}

	private static void customerReport() {

		System.out.println("\n===== CUSTOMER REPORT =====");

		if (customers.isEmpty()) {
			System.out.println("No customers available.");
			return;
		}

		Map<Boolean, List<Customer>> customerGroups = customers.stream()
				.collect(Collectors.partitioningBy(c -> "PREMIUM".equalsIgnoreCase(c.getCustomerType())));

		System.out.println("\nPREMIUM CUSTOMERS:");

		customerGroups.get(true).forEach(System.out::println);

		System.out.println("\nREGULAR CUSTOMERS:");

		customerGroups.get(false).forEach(System.out::println);

		System.out.println("\nTotal Customers: " + customers.size());

		System.out.println("\n===== HIGH VALUE CUSTOMER REPORT =====");

		bankingReport.displayHighValueCustomers(customers, accounts);

		System.out.println("\n===== JAVA 8 CUSTOMER FILTERING =====");

		bankingReport.demonstrateCustomerFiltering(customers);

		System.out.println("\n===== JAVA 8 CUSTOMER SORTING =====");

		bankingReport.demonstrateCustomerSorting(customers);
		
		System.out.println("\n===== OPTIONAL DEMONSTRATION =====");
		 
		bankingReport.demonstrateOptionalOperations(customers);

	}

	private static void accountTypeReport() {

		System.out.println("\n===== ACCOUNT TYPE REPORT =====");

		if (accounts.isEmpty()) {
			System.out.println("No accounts available.");
			return;
		}

		Map<String, List<BankAccount>> accountGroups = accounts.stream()
				.collect(Collectors.groupingBy(BankAccount::getAccountType));

		accountGroups.forEach((type, accountList) -> {

			double totalBalance = accountList.stream().mapToDouble(BankAccount::getBalance).sum();

			System.out.println("\nAccount Type: " + type);
			System.out.println("Number of Accounts: " + accountList.size());

			System.out.println("Total Balance: Rs. " + totalBalance);

			accountList.forEach(System.out::println);
		});
	}

	private static void transactionReport() {

		System.out.println("\n===== TRANSACTION REPORT =====");

		List<Transaction> transactionList = bankingService.getTransactionHistory();

		if (transactionList.isEmpty()) {
			System.out.println("No transactions available.");
			return;
		}

		Map<String, DoubleSummaryStatistics> summary = transactionList.stream().collect(Collectors
				.groupingBy(Transaction::getTransactionType, Collectors.summarizingDouble(Transaction::getAmount)));

		summary.forEach((type, stats) -> {

			System.out.println("\nTransaction Type: " + type);
			System.out.println("Count: " + stats.getCount());
			System.out.println("Total Amount: Rs. " + stats.getSum());
			System.out.println("Average Amount: Rs. " + stats.getAverage());
			System.out.println("Maximum Amount: Rs. " + stats.getMax());
		});

		System.out.println("\nTotal Transactions: " + transactionList.size());

		System.out.println("\n===== TRANSACTION CLASSIFICATION =====");

		System.out.println("DEPOSIT: " + bankingReport.classifyTransaction("DEPOSIT"));

		System.out.println("WITHDRAW: " + bankingReport.classifyTransaction("WITHDRAW"));

		System.out.println("TRANSFER: " + bankingReport.classifyTransaction("TRANSFER"));

		System.out.println("INTEREST: " + bankingReport.classifyTransaction("INTEREST"));

		System.out.println("UNKNOWN: " + bankingReport.classifyTransaction("OTHER"));

		if (!bankingService.getLatestFiveTransactions().isEmpty()) {

			Transaction transaction = bankingService.getLatestFiveTransactions().get(0);

			System.out.println("\n===== TRANSACTION JSON =====");

			System.out.println(bankingReport.generateTransactionJson(transaction));
		}
	}

	private static void generateAccountStatement() {

		System.out.println("\n===== GENERATE ACCOUNT STATEMENT =====");

		System.out.print("Enter Account Number: ");
		long accountNumber = scanner.nextLong();

		try {

			// Find bank account
			BankAccount account = bankingService.findAccountByNumber(accounts, accountNumber);

			// Find account holder
			Customer customer = bankingService.findCustomerById(customers, account.getCustomerId());

			// Generate statement
			bankingReport.generateAccountStatement(customer, account);

		} catch (InvalidAccountException | CustomerNotFoundException e) {

			System.out.println("Error: " + e.getMessage());
		}
	}
	
	private static void loadSampleData() {
		 
	    // ===== 5 CUSTOMERS =====
	 
	    customers.add(new Customer(101, "Rahul Sharma",
	            "rahul@gmail.com", "Bangalore", "9876543210", "PREMIUM"));
	 
	    customers.add(new Customer(102, "Priya Patil",
	            "priya@gmail.com", "Mangalore", "9876543211", "REGULAR"));
	 
	    customers.add(new Customer(103, "Amit Verma",
	            "amit@gmail.com", "Mumbai", "9876543212", "PREMIUM"));
	 
	    customers.add(new Customer(104, "Sneha Kulkarni",
	            "sneha@gmail.com", "Pune", "9876543213", "REGULAR"));
	 
	    customers.add(new Customer(105, "Anjali Desai",
	            "anjali@gmail.com", "Bangalore", "9876543214", "PREMIUM"));
	 
	    System.out.println("5 sample customers added.");
	}

}
