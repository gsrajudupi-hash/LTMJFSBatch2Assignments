package com.example;

import com.example.exception.CustomerNotFoundException;
import com.example.exception.InvalidTransactionException;
import com.example.functional.BankingOperation;
import com.example.model.*;
import com.example.record.CustomerRecord;
import com.example.record.TransactionRecord;
import com.example.service.BankingService;
import com.example.util.BankingReport;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final BankingService service = new BankingService();

    private static final BankingReport report = new BankingReport(service);

    public static void main(String[] args) {
        service.loadSampleData();
        demonstrateJava8Features();
        demonstrateJava17Features();
        runApplication();
    }

    private static void demonstrateJava8Features() {
        System.out.println("\nJAVA 8 FEATURES");

        Predicate<Customer> premium = c -> c.getCustomerType().equals("PREMIUM");
        Predicate<Customer> bangalore = c -> c.getCity().equalsIgnoreCase("Bangalore");
        Predicate<Customer> mangalore = c -> c.getCity().equalsIgnoreCase("Mangalore");
        Predicate<Customer> idAbove105 = c -> c.getCustomerId() > 105;

        Consumer<Customer> displayCustomer = System.out::println;
        Function<Customer, String> getCustomerName = Customer::getName;
        Supplier<Long> accountNumberGenerator = () -> System.currentTimeMillis();

        service.getAllCustomers().stream()
                .filter(premium)
                .forEach(displayCustomer);

        service.getAllCustomers().stream()
                .filter(bangalore)
                .forEach(displayCustomer);

        service.getAllCustomers().stream()
                .filter(mangalore)
                .forEach(displayCustomer);

        service.getAllCustomers().stream()
                .filter(idAbove105)
                .forEach(displayCustomer);

        List<String> names =
                service.getAllCustomers().stream()
                        .map(getCustomerName)
                        .toList();

        System.out.println("Customer Names: " + names);

        System.out.println("Generated Account Number: " + accountNumberGenerator.get());

        BankingOperation deposit = (amount, balance) -> balance + amount;

        BankingOperation withdraw = (amount, balance) -> balance - amount;

        BankingOperation interest = (rate, balance) -> balance + balance * rate / 100;

        System.out.println("Deposit: " + deposit.execute(1000, 5000));

        System.out.println("Withdrawal: " + withdraw.execute(500, 5000));

        System.out.println("Interest: " + interest.execute(5, 5000));

        Optional<Customer> customer =
                service.getAllCustomers().stream()
                        .filter(c -> c.getCustomerId() == 101)
                        .findFirst();

        customer.ifPresent(System.out::println);

        Customer defaultCustomer =
                service.getAllCustomers().stream()
                        .filter(c -> c.getCustomerId() == 999)
                        .findFirst()
                        .orElse(new Customer(
                                999,
                                "Unknown",
                                "unknown@gmail.com",
                                "Unknown",
                                "0000000000",
                                "REGULAR"));

        System.out.println(defaultCustomer);

        Customer generatedCustomer =
                service.getAllCustomers().stream()
                        .filter(c -> c.getCustomerId() == 998)
                        .findFirst()
                        .orElseGet(() -> new Customer(
                                998,
                                "Generated",
                                "generated@gmail.com",
                                "Unknown",
                                "0000000000",
                                "REGULAR"));

        System.out.println(generatedCustomer);

        try {

            service.getAllCustomers().stream()
                    .filter(c -> c.getCustomerId() == 997)
                    .findFirst()
                    .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));
        } catch (CustomerNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    private static void demonstrateJava17Features() {

        System.out.println("\nJAVA 17 FEATURES");

        CustomerRecord customer = new CustomerRecord(
                        101,
                        "Rahul",
                        "Bangalore",
                        "PREMIUM");

        System.out.println(customer);
        System.out.println(customer.name());
        System.out.println(customer.hashCode());

        TransactionRecord transaction = new TransactionRecord(
                        1,
                        100001,
                        "DEPOSIT",
                        5000);

        System.out.println(transaction);
        BankAccount account = service.getAllAccount().get(0);

        if (account instanceof SavingsAccount savings) {
            System.out.println("Savings Account: " + savings.getAccountNumber());
        } else if (account instanceof CurrentAccount current) {
            System.out.println("Current Account: " + current.getAccountNumber());
        } else if (account instanceof LoanAccount loan) {
            System.out.println("Loan Account: " + loan.getAccountNumber());
        }

        System.out.println(transactionCategory("DEPOSIT"));

        String message = """
                =================================
                       BFS BANKING SYSTEM
                =================================
                Welcome to Banking Application
                =================================
                """;

        System.out.println(message);
    }

    private static String transactionCategory(String transactionType) {
        return switch (transactionType.toUpperCase()) {
            case "DEPOSIT", "INTEREST" -> "CREDIT";
            case "WITHDRAW", "LOAN_PAYMENT" -> "DEBIT";
            case "TRANSFER" -> "TRANSFER";
            default -> "UNKNOWN";
        };
    }

    private static void runApplication() {
        while (true) {
            System.out.println("""
                    
                    ========== BFS BANKING SYSTEM ==========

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
                    ========================================
                    """);

            try {

                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                sc.nextLine();

                switch (choice) {

                    case 1 -> addCustomer();

                    case 2 -> displayCustomers();

                    case 3 -> searchCustomer();

                    case 4 -> addAccount();

                    case 5 -> displayAccounts();

                    case 6 -> deposit();

                    case 7 -> withdraw();

                    case 8 -> transfer();

                    case 9 -> checkBalance();

                    case 10 -> transactionHistory();

                    case 11 -> report.generateBankingDashboard();

                    case 12 -> report.generateCustomerReport();

                    case 13 -> report.generateAccountReport();

                    case 14 -> report.generateTransactionReport();

                    case 15 -> generateStatement();

                    case 16 -> {
                        System.out.println("Thank you!");
                        return;
                    }

                    default ->
                            System.out.println("Invalid choice");
                }

            } catch (InputMismatchException e) {

                System.out.println("Please enter a valid number.");

                sc.nextLine();

            } catch (InvalidTransactionException | IllegalArgumentException e) {
                System.out.println(
                        "Error: " + e.getMessage());
            }
        }
    }

    private static void addCustomer() {

        System.out.print("Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("City: ");
        String city = sc.nextLine();

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        System.out.print("Customer Type: ");
        String type = sc.nextLine();

        Customer customer =
                new Customer(
                        id, name, email,
                        city, phone, type);

        service.addCustomer(customer);

        System.out.println("Customer added successfully.");
    }

    private static void displayCustomers() {

        service.getAllCustomers()
                .forEach(System.out::println);
    }

    private static void searchCustomer() {

        System.out.print("Enter Customer ID: ");

        int id = sc.nextInt();

        System.out.println(service.findCustomer(id));
    }

    private static void addAccount() {

        System.out.print("Customer ID: ");

        int customerId = sc.nextInt();

        sc.nextLine();

        System.out.print("Account Type: ");

        String type = sc.nextLine();

        System.out.print("Opening Balance: ");

        double balance = sc.nextDouble();

        long accountNumber =
                service.createAccount(
                        customerId,
                        type,
                        balance);

        System.out.println(
                "Account Created: " + accountNumber);
    }

    private static void displayAccounts() {
        service.getAllAccount().forEach(System.out::println);
    }

    private static void deposit() {

        System.out.print("Account Number: ");

        long account = sc.nextLong();

        System.out.print("Amount: ");

        double amount = sc.nextDouble();

        service.deposit(account, amount);

        System.out.println("Deposit Successful");
    }

    private static void withdraw() {

        System.out.print("Account Number: ");

        long account = sc.nextLong();

        System.out.print("Amount: ");

        double amount = sc.nextDouble();

        service.withdraw(account, amount);

        System.out.println("Withdrawal Successful");
    }

    private static void transfer() {

        System.out.print("Source Account: ");

        long source = sc.nextLong();

        System.out.print("Target Account: ");

        long target = sc.nextLong();

        System.out.print("Amount: ");

        double amount = sc.nextDouble();

        service.transfer(source, target, amount);

        System.out.println("Transfer Successful");
    }

    private static void checkBalance() {

        System.out.print("Account Number: ");

        long account = sc.nextLong();

        System.out.println(
                "Balance: " + service.checkBalance(account));
    }

    private static void transactionHistory() {

        System.out.println("""
                1. All Transactions
                2. Deposits
                3. Withdrawals
                4. Transfers
                5. Above 50000
                6. Sorted Transactions
                7. Latest Five
                """);

        int choice = sc.nextInt();

        switch (choice) {

            case 1 ->
                    service.getAllTransactions()
                            .forEach(System.out::println);

            case 2 ->
                    service.getDeposits()
                            .forEach(System.out::println);

            case 3 ->
                    service.getWithdrawals()
                            .forEach(System.out::println);

            case 4 ->
                    service.getTransfers()
                            .forEach(System.out::println);

            case 5 ->
                    service.getTransactionsAbove50000()
                            .forEach(System.out::println);

            case 6 ->
                    service.getSortedTransactions()
                            .forEach(System.out::println);

            case 7 ->
                    service.getLatestFiveTransactions()
                            .forEach(System.out::println);

            default ->
                    System.out.println("Invalid choice");
        }
    }

    private static void generateStatement() {

        System.out.print("Account Number: ");

        long accountNumber = sc.nextLong();

        report.generateAccountStatement(accountNumber);
    }
}
