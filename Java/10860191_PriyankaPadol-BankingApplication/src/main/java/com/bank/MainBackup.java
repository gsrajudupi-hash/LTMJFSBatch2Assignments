package com.bank;

public class MainBackup {

	/* 
package com.bank;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.Comparator;
import java.util.Optional;
import com.bank.record.AccountSummary;
import com.bank.record.CustomerRecord;
import com.bank.record.TransactionRecord;
import com.bank.service.BankingService;
import com.bank.util.BankingReport;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import com.bank.model.BankAccount;
import com.bank.model.CurrentAccount;
import com.bank.model.Customer;
import com.bank.model.LoanAccount;
import com.bank.model.SavingsAccount;
import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidTransactionException;
import com.bank.functional.BankingOperation;

public class Main {

	public static void main(String[] args) {

		// PART 1: Lambda Expressions

		BankingOperation deposit = (amount, balance) -> amount + balance;

		BankingOperation withdrawal = (amount, balance) -> balance - amount;

		BankingOperation interest = (rate, balance) -> balance + (balance * rate / 100);

		double balance = 10000;

		System.out.println("===== BANKING OPERATIONS =====");

		System.out.println("Initial Balance: " + balance);

		double depositResult = deposit.execute(5000, balance);
		System.out.println("After Deposit: " + depositResult);

		double withdrawalResult = withdrawal.execute(2000, depositResult);

		System.out.println("After Withdrawal: " + withdrawalResult);

		double interestResult = interest.execute(10, withdrawalResult);

		System.out.println("After Interest: " + interestResult);

		// PART 2: Create Customer List

		List<Customer> customers = Arrays.asList(

				new Customer(101, "Rahul", "rahul@gmail.com", "Pune", "9876543210", "PREMIUM"),

				new Customer(102, "Priya", "priya@gmail.com", "Mumbai", "9876543211", "REGULAR"),

				new Customer(103, "Amit", "amit@gmail.com", "Nashik", "9876543212", "PREMIUM"),

				new Customer(104, "Sneha", "sneha@gmail.com", "Pune", "9876543213", "REGULAR"));

		// PART 3: Predicate - Filter Premium Customers

		Predicate<Customer> premiumPredicate = customer -> customer.getCustomerType().equalsIgnoreCase("PREMIUM");

		System.out.println("\n===== PREDICATE =====");

		for (Customer customer : customers) {
			if (premiumPredicate.test(customer)) {
				System.out.println(customer);
			}
		}

		// PART 4: Consumer - Print Customer Details

		Consumer<Customer> customerConsumer = customer -> System.out.println("Customer Name: " + customer.getName());

		System.out.println("\n===== CONSUMER =====");

		customers.forEach(customerConsumer);

		// PART 5: Function - Convert Customer to Email

		Function<Customer, String> customerFunction = customer -> customer.getEmail();

		System.out.println("\n===== FUNCTION =====");

		for (Customer customer : customers) {
			System.out.println(customerFunction.apply(customer));
		}

		// PART 6: Supplier - Supply a New Customer

		Supplier<Customer> customerSupplier = () -> new Customer(105, "Neha", "neha@gmail.com", "Bangalore",
				"9876543214", "PREMIUM");

		System.out.println("\n===== SUPPLIER =====");

		Customer newCustomer = customerSupplier.get();

		System.out.println(newCustomer);

		// PART 7: JAVA STREAM API

		System.out.println("\n===== STREAM API =====");

		// 1. Filter Premium Customers
		System.out.println("\n1. Premium Customers:");

		customers.stream().filter(c -> c.getCustomerType().equalsIgnoreCase("PREMIUM"))
				.forEach(c -> System.out.println(c.getName()));

		// 2. Sort Customers by Name
		System.out.println("\n2. Customers Sorted by Name:");

		customers.stream().sorted(Comparator.comparing(Customer::getName))
				.forEach(c -> System.out.println(c.getName()));

		// 3. Map - Extract Customer Names
		System.out.println("\n3. Customer Names:");

		List<String> customerNames = customers.stream().map(Customer::getName).collect(Collectors.toList());

		System.out.println(customerNames);

		// 4. Count Total Customers
		long totalCustomers = customers.stream().count();

		System.out.println("\n4. Total Customers: " + totalCustomers);

		// 5. Group Customers by Customer Type
		System.out.println("\n5. Group Customers:");

		Map<String, List<Customer>> groupedCustomers = customers.stream()
				.collect(Collectors.groupingBy(Customer::getCustomerType));

		groupedCustomers.forEach((type, list) -> {
			System.out.println(type + " : " + list.size());
		});

		// 6. Find First Customer from Pune
		System.out.println("\n6. First Customer from Pune:");

		Optional<Customer> puneCustomer = customers.stream().filter(c -> c.getCity().equalsIgnoreCase("Pune"))
				.findFirst();

		puneCustomer.ifPresent(System.out::println);

		// PART 8: OPTIONAL

		System.out.println("\n===== OPTIONAL =====");

		// 1. Optional with existing customer
		Optional<Customer> customerOptional = customers.stream().filter(c -> c.getCustomerId() == 101).findFirst();

		customerOptional.ifPresent(c -> System.out.println("Customer Found: " + c.getName()));

		// 2. Optional with missing customer
		Optional<Customer> missingCustomer = customers.stream().filter(c -> c.getCustomerId() == 999).findFirst();

		System.out.println("Missing Customer: " + missingCustomer.map(Customer::getName).orElse("Customer Not Found"));

		// 3. Optional.ofNullable()
		String email = null;

		Optional<String> optionalEmail = Optional.ofNullable(email);

		System.out.println("Email: " + optionalEmail.orElse("Email Not Available"));

		// PART 9: METHOD REFERENCES

		System.out.println("\n===== METHOD REFERENCES =====");

		// 1. Static method reference
		customers.stream().map(Customer::getName).forEach(System.out::println);

		// 2. Instance method reference
		Consumer<Customer> printCustomer = System.out::println;

		customers.forEach(printCustomer);

		// 3. Constructor reference
		Supplier<Customer> createCustomer = Customer::new;

		Customer emptyCustomer = createCustomer.get();

		System.out.println("Empty Customer: " + emptyCustomer);

		// PART 10: JAVA 17 RECORDS

		System.out.println("\n===== JAVA 17 RECORDS =====");

		// Create AccountSummary record
		AccountSummary summary = new AccountSummary(100001, "SAVINGS", 85000.00, "ACTIVE");

		System.out.println("Account Summary: " + summary);

		// Access record values
		System.out.println("Account Number: " + summary.accountNumber());
		System.out.println("Account Type: " + summary.accountType());
		System.out.println("Balance: " + summary.balance());

		// Create TransactionRecord
		TransactionRecord transaction = new TransactionRecord(501, 100001, "DEPOSIT", 5000.00, LocalDateTime.now());

		System.out.println("Transaction Details: " + transaction);

		// PART 11: PATTERN MATCHING

		System.out.println("\n===== PATTERN MATCHING =====");

		BankAccount account = new SavingsAccount(100001, 101, 85000);

		displayAccountDetails(account);

		// PART 12: SWITCH EXPRESSIONS

		System.out.println("\n===== SWITCH EXPRESSIONS =====");

		System.out.println(getAccountDescription("SAVINGS"));

		System.out.println(getAccountDescription("CURRENT"));

		System.out.println(getAccountDescription("LOAN"));

		System.out.println(getAccountDescription("FIXED"));

		// PART 13: BANKING SERVICE AND EXCEPTIONS

		System.out.println("\n===== BANKING SERVICE =====");

		BankingService service = new BankingService();

		BankAccount savings = new SavingsAccount(200001, 101, 10000);

		BankAccount current = new CurrentAccount(200002, 102, 5000);

		// Deposit
		service.deposit(savings, 3000);

		// Withdrawal
		service.withdraw(savings, 2000);

		// Transfer
		service.transfer(savings, current, 1000);

		System.out.println("Savings Balance: " + savings.getBalance());
		System.out.println("Current Balance: " + current.getBalance());

		// Test insufficient balance
		try {
			service.withdraw(savings, 50000);
		} catch (InsufficientBalanceException e) {
			System.out.println("Error: " + e.getMessage());
		}

		// Test invalid transaction
		try {
			service.deposit(savings, -500);
		} catch (InvalidTransactionException e) {
			System.out.println("Error: " + e.getMessage());
		}

		// PART 14: ADVANCED BANKING OPERATIONS

		System.out.println("\n===== ADVANCED BANKING =====");

		BankingService service1 = new BankingService();

		BankAccount savings1 = new SavingsAccount(300001, 101, 20000);

		service1.deposit(savings1, 5000);

		service1.withdraw(savings1, 2000);

		System.out.println("Current Balance: " + service1.checkBalance(savings1));

		double earnedInterest = service1.calculateInterest(savings1);

		System.out.println("Interest Earned: " + earnedInterest);

		System.out.println("Balance After Interest: " + service1.checkBalance(savings1));

		service1.displayTransactionHistory();

		// PART 15: BANKING ANALYTICS DASHBOARD

		System.out.println("\n===== BANKING ANALYTICS =====");

		List<BankAccount> reportAccounts = Arrays.asList(

				new SavingsAccount(400001, 101, 85000),

				new CurrentAccount(400002, 102, 120000),

				new SavingsAccount(400003, 103, 65000),

				new CurrentAccount(400004, 104, 45000));

		BankingService reportService = new BankingService();

		// Generate sample transactions
		reportService.deposit(reportAccounts.get(0), 5000);
		reportService.withdraw(reportAccounts.get(1), 10000);
		reportService.deposit(reportAccounts.get(2), 3000);

		// Generate dashboard
		BankingReport bankingReport = new BankingReport();

		String dashboard = bankingReport.generateBankingDashboard(customers, reportAccounts,
				reportService.getTransactionHistory());

		System.out.println(dashboard);

		System.out.println("\n\nADVANCED BANKING ANALYTICS");

		bankingReport.generateAdvancedAnalytics(customers, reportService.getTransactionHistory());

		System.out.println("\nTOP CUSTOMER ANALYSIS");

		bankingReport.displayTopThreeCustomers(customers, reportAccounts);

		System.out.println("\n===== TRANSACTION HISTORY TEST =====");

		System.out.println("Deposits: " + reportService.getDeposits().size());

		System.out.println("Withdrawals: " + reportService.getWithdrawals().size());

		System.out.println("Transfers: " + reportService.getTransfers().size());

		System.out.println("Transactions above ₹50,000: " + reportService.getTransactionsAboveAmount(50000).size());

		System.out.println("Latest five transactions:");

		reportService.getLatestFiveTransactions().forEach(System.out::println);

		System.out.println("Transactions sorted by date:");

		reportService.getSortedTransactions().forEach(System.out::println);

		System.out.println("\n===== JAVA 17 RECORD TEST =====");

		CustomerRecord customerRecord = new CustomerRecord(101, "Rahul", "Pune", "PREMIUM");

		System.out.println("Customer ID: " + customerRecord.customerId());
		System.out.println("Customer Name: " + customerRecord.name());
		System.out.println("City: " + customerRecord.city());

		TransactionRecord transactionRecord = new TransactionRecord(1, 1001, "DEPOSIT", 5000,
				java.time.LocalDateTime.now());

		System.out.println(transactionRecord);

		System.out.println("\n===== DATE AND TIME API =====");

		// Current date
		LocalDate today = LocalDate.now();

		// Current time
		LocalTime currentTime = LocalTime.now();

		// Current date and time
		LocalDateTime currentDateTime = LocalDateTime.now();

		// Custom date format
		DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

		// Custom time format
		DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm:ss a");

		// Custom date-time format
		DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a");

		System.out.println("Today: " + today.format(dateFormatter));

		System.out.println("Current Time: " + currentTime.format(timeFormatter));

		System.out.println("Current Date and Time: " + currentDateTime.format(dateTimeFormatter));

		// Date calculations
		System.out.println("Tomorrow: " + today.plusDays(1));
		System.out.println("Next Month: " + today.plusMonths(1));
		System.out.println("Previous Day: " + today.minusDays(1));

		System.out.println("\n===== ACCOUNT STATEMENT TEST =====");

		bankingReport.generateAccountStatement(customers.get(0), reportAccounts.get(0));

		System.out.println("\n===== JSON GENERATION TEST =====");

		bankingReport.generateCustomerJson(customers.get(0));

		bankingReport.generateAccountJson(reportAccounts.get(0));

		System.out.println("\n===== STREAM API TEST =====");

		bankingReport.demonstrateStreamOperations(customers, reportAccounts, reportService.getTransactionHistory());

		System.out.println("\n===== DYNAMIC ACCOUNT SEARCH =====");

		// Search savings accounts with balance between 50,000 and 1,00,000
		List<BankAccount> searchResults = bankingReport.searchAccounts(reportAccounts, "SAVINGS", 50000, 100000,
				"ACTIVE");

		searchResults.forEach(System.out::println);
		
		System.out.println("\n===== CUSTOM EXCEPTION TEST =====");
		 
		// Existing customer
		Customer foundCustomer =
		        reportService.findCustomerById(customers, 101);
		 
		System.out.println("Found Customer: " + foundCustomer);
		 
		// Existing account
		BankAccount foundAccount =
		        reportService.findAccountByNumber(
		                reportAccounts,
		                reportAccounts.get(0).getAccountNumber());
		 
		System.out.println("Found Account: " + foundAccount);

	}

	public static void displayAccountDetails(BankAccount account) {

		if (account instanceof SavingsAccount savings) {

			System.out.println("Savings Account");
			System.out.println("Account Number: " + savings.getAccountNumber());
			System.out.println("Balance: " + savings.getBalance());

		} else if (account instanceof CurrentAccount current) {

			System.out.println("Current Account");
			System.out.println("Account Number: " + current.getAccountNumber());
			System.out.println("Balance: " + current.getBalance());

		} else if (account instanceof LoanAccount loan) {

			System.out.println("Loan Account");
			System.out.println("Account Number: " + loan.getAccountNumber());
			System.out.println("Balance: " + loan.getBalance());
		}
	}

	public static String getAccountDescription(String accountType) {

		return switch (accountType.toUpperCase()) {

		case "SAVINGS" -> "Savings Account - Earns Interest";

		case "CURRENT" -> "Current Account - Business Transactions";

		case "LOAN" -> "Loan Account - Borrowed Funds";

		default -> "Invalid Account Type";
		};
	}

}
*/
}
