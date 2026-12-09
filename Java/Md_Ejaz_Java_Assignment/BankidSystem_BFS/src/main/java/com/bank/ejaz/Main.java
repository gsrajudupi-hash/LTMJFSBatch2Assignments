package com.bank.ejaz;


import com.bank.ejaz.exception.*;
import com.bank.ejaz.functional.BankingOperation;
import com.bank.ejaz.model.*;
import com.bank.ejaz.service.BankingService;
import com.bank.ejaz.util.BankDataUtil;
import com.bank.ejaz.record.CustomerSummary;
import com.bank.ejaz.record.TransactionSummary;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final BankingService bankingService =
            new BankingService();

    private static List<Customer> customers;

    private static List<BankAccount> accounts;

    private static List<Transaction> transactions;

    public static void main(String[] args) {

        // 1. Load customers, accounts and transactions
        initializeData();

        // 2. Demonstrate Java 8 functional interfaces
        demonstrateFunctionalInterfaces();

        // 3. Demonstrate Java 17 records
        demonstrateRecords();

        boolean running = true;

        while (running) {

            displayMenu();

            int choice = readInteger("Enter your choice: ");

            try {

                switch (choice) {

                    case 1 -> displayAllCustomers();

                    case 2 -> displayAllAccounts();

                    case 3 -> displayPremiumCustomers();

                    case 4 -> depositMoney();

                    case 5 -> withdrawMoney();

                    case 6 -> transferMoney();

                    case 7 -> displayAccountBalance();

                    case 8 -> displayTransactionHistory();

                    case 9 -> bankingService.displayBankingDashboard(
                            customers,
                            accounts,
                            transactions
                    );

                    case 10 -> displayStreamAnalytics();

                    case 11 -> displayAccountTypeDetails();

                    case 0 -> {
                        running = false;
                        System.out.println(
                                "Thank you for using the Banking Application."
                        );
                    }

                    default -> System.out.println(
                            "Invalid choice. Please try again."
                    );
                }

            } catch (AccountNotFoundException |
                     InvalidAmountException |
                     InsufficientBalanceException e) {

                System.out.println("Operation failed: " + e.getMessage());

            } catch (Exception e) {

                System.out.println(
                        "Unexpected error: " + e.getMessage()
                );
            }
        }

        scanner.close();
    }

    private static void initializeData() {

        customers = BankDataUtil.createCustomers();

        accounts = BankDataUtil.createAccounts(customers);

        transactions = BankDataUtil.createTransactions();

        System.out.println("""
                
                =========================================
                    BANKING APPLICATION INITIALIZED
                =========================================
                Sample customers, accounts and
                transactions loaded successfully.
                =========================================
                """);
    }

    private static void displayMenu() {

        System.out.println("""
                
                =========================================
                       BANKING APPLICATION MENU
                =========================================
                1.  Display all customers
                2.  Display all accounts
                3.  Display premium customers
                4.  Deposit money
                5.  Withdraw money
                6.  Transfer money
                7.  Check account balance
                8.  Display transaction history
                9.  Display analytics dashboard
                10. Display Stream API analytics
                11. Display account-type details
                0.  Exit
                =========================================
                """);
    }

    private static void displayAllCustomers() {

        System.out.println("\nCUSTOMER LIST");
        System.out.println("=========================================");

        Consumer<Customer> displayCustomer =
                System.out::println;

        customers.forEach(displayCustomer);
    }

    private static void displayAllAccounts() {

        System.out.println("\nACCOUNT LIST");
        System.out.println("=========================================");

        accounts.forEach(System.out::println);
    }

    private static void displayPremiumCustomers() {

        Predicate<Customer> isPremium =
                customer -> customer.getCustomerType()
                        .equalsIgnoreCase("PREMIUM");

        System.out.println("\nPREMIUM CUSTOMERS");
        System.out.println("=========================================");

        customers.stream()
                .filter(isPremium)
                .forEach(System.out::println);
    }

    private static void depositMoney()
            throws AccountNotFoundException,
            InvalidAmountException {

        long accountNumber =
                readLong("Enter account number: ");

        double amount =
                readDouble("Enter deposit amount: ");

        BankAccount account =
                findRequiredAccount(accountNumber);

        BankingOperation depositOperation =
                value -> value;

        double depositAmount =
                depositOperation.operate(amount);

        bankingService.deposit(
                account,
                depositAmount,
                transactions
        );

        System.out.println("Deposit completed successfully.");
        System.out.println(
                "Updated balance: " + account.getBalance()
        );
    }

    private static void withdrawMoney()
            throws AccountNotFoundException,
            InvalidAmountException,
            InsufficientBalanceException {

        long accountNumber =
                readLong("Enter account number: ");

        double amount =
                readDouble("Enter withdrawal amount: ");

        BankAccount account =
                findRequiredAccount(accountNumber);

        BankingOperation withdrawalOperation =
                value -> value;

        double withdrawalAmount =
                withdrawalOperation.operate(amount);

        bankingService.withdraw(
                account,
                withdrawalAmount,
                transactions
        );

        System.out.println("Withdrawal completed successfully.");
        System.out.println(
                "Updated balance: " + account.getBalance()
        );
    }

    private static void transferMoney()
            throws AccountNotFoundException,
            InvalidAmountException,
            InsufficientBalanceException {

        long sourceAccountNumber =
                readLong("Enter source account number: ");

        long destinationAccountNumber =
                readLong("Enter destination account number: ");

        if (sourceAccountNumber == destinationAccountNumber) {

            throw new InvalidAmountException(
                    "Source and destination accounts cannot be the same."
            );
        }

        double amount =
                readDouble("Enter transfer amount: ");

        BankAccount sourceAccount =
                findRequiredAccount(sourceAccountNumber);

        BankAccount destinationAccount =
                findRequiredAccount(destinationAccountNumber);

        bankingService.transfer(
                sourceAccount,
                destinationAccount,
                amount,
                transactions
        );

        System.out.println("Transfer completed successfully.");

        System.out.println(
                "Source account balance: "
                        + sourceAccount.getBalance()
        );

        System.out.println(
                "Destination account balance: "
                        + destinationAccount.getBalance()
        );
    }

    private static void displayAccountBalance()
            throws AccountNotFoundException {

        long accountNumber =
                readLong("Enter account number: ");

        BankAccount account =
                findRequiredAccount(accountNumber);

        System.out.println(
                "Account holder: "
                        + account.getCustomer().getName()
        );

        System.out.println(
                "Account type: "
                        + account.getAccountType()
        );

        System.out.println(
                "Current balance: "
                        + account.getBalance()
        );
    }

    private static void displayTransactionHistory()
            throws AccountNotFoundException {

        long accountNumber =
                readLong("Enter account number: ");

        findRequiredAccount(accountNumber);

        List<Transaction> accountTransactions =
                bankingService.getTransactionsByAccount(
                        transactions,
                        accountNumber
                );

        if (accountTransactions.isEmpty()) {

            System.out.println(
                    "No transactions found for account "
                            + accountNumber
            );

            return;
        }

        System.out.println(
                "\nTRANSACTION HISTORY FOR ACCOUNT "
                        + accountNumber
        );

        System.out.println(
                "========================================="
        );

        bankingService.displayTransactionHistory(
                transactions,
                accountNumber
        );
    }

    private static void displayStreamAnalytics() {

        System.out.println("""
                
                =========================================
                         STREAM API ANALYTICS
                =========================================
                """);

        System.out.println("Customer names:");

        bankingService.getCustomerNames(customers)
                .forEach(System.out::println);

        System.out.println("\nCustomers sorted by name:");

        bankingService.sortCustomersByName(customers)
                .forEach(System.out::println);

        System.out.println(
                "\nUnique cities: "
                        + bankingService.getUniqueCities(customers)
        );

        System.out.println(
                "\nFirst five customers:"
        );

        bankingService.getFirstFiveCustomers(customers)
                .forEach(System.out::println);

        System.out.println(
                "\nCustomers after skipping first five:"
        );

        bankingService.skipFirstFiveCustomers(customers)
                .forEach(System.out::println);

        System.out.println(
                "\nHas premium customer: "
                        + bankingService.hasPremiumCustomer(customers)
        );

        System.out.println(
                "Are all customers premium: "
                        + bankingService.areAllCustomersPremium(customers)
        );

        System.out.println(
                "Total accounts: "
                        + bankingService.getTotalAccounts(accounts)
        );

        System.out.println(
                "Total balance using reduce: "
                        + bankingService.getTotalBalance(accounts)
        );

        System.out.println(
                "Total balance using mapToDouble: "
                        + bankingService
                        .calculateTotalAccountBalance(accounts)
        );

        System.out.println(
                "Average balance: "
                        + bankingService
                        .calculateAverageAccountBalance(accounts)
        );

        System.out.println(
                "Highest balance account: "
                        + bankingService
                        .getHighestBalanceAccount(accounts)
        );

        System.out.println(
                "Lowest balance account: "
                        + bankingService
                        .getLowestBalanceAccount(accounts)
        );

        System.out.println(
                "Joined customer names: "
                        + bankingService
                        .getCustomerNamesJoined(customers)
        );

        displayCustomersGroupedByCity();

        displayCustomersPartitionedByPremiumStatus();

        System.out.println(
                "========================================="
        );
    }

    private static void displayCustomersGroupedByCity() {

        Map<String, List<Customer>> customersByCity =
                bankingService.groupCustomersByCity(customers);

        System.out.println("\nCustomers grouped by city:");

        customersByCity.forEach((city, cityCustomers) -> {

            System.out.println("\nCity: " + city);

            cityCustomers.forEach(customer ->
                    System.out.println(
                            "  " + customer.getName()
                    )
            );
        });
    }

    private static void displayCustomersPartitionedByPremiumStatus() {

        Map<Boolean, List<Customer>> partitionedCustomers =
                bankingService
                        .partitionCustomersByPremiumStatus(customers);

        System.out.println(
                "\nPremium customers:"
        );

        partitionedCustomers.getOrDefault(
                        true,
                        List.of()
                )
                .forEach(customer ->
                        System.out.println(
                                "  " + customer.getName()
                        )
                );

        System.out.println(
                "\nRegular customers:"
        );

        partitionedCustomers.getOrDefault(
                        false,
                        List.of()
                )
                .forEach(customer ->
                        System.out.println(
                                "  " + customer.getName()
                        )
                );
    }

    private static void displayAccountTypeDetails()
            throws AccountNotFoundException {

        long accountNumber =
                readLong("Enter account number: ");

        BankAccount account =
                findRequiredAccount(accountNumber);

        String accountDetails =
                bankingService.getAccountDetails(account);

        System.out.println(accountDetails);
    }

    private static BankAccount findRequiredAccount(
            long accountNumber)
            throws AccountNotFoundException {

        Optional<BankAccount> optionalAccount =
                bankingService.findAccountByNumber(
                        accounts,
                        accountNumber
                );

        return optionalAccount.orElseThrow(
                () -> new AccountNotFoundException(
                        "Account not found: " + accountNumber
                )
        );
    }

    private static void demonstrateFunctionalInterfaces() {

        Predicate<Customer> isPremium =
                customer -> customer.getCustomerType()
                        .equalsIgnoreCase("PREMIUM");

        Consumer<Customer> customerConsumer =
                customer -> System.out.println(
                        "Customer loaded: " + customer.getName()
                );

        Function<Customer, String> customerSummary =
                customer -> customer.getCustomerId()
                        + " - "
                        + customer.getName()
                        + " - "
                        + customer.getCity();

        Supplier<Integer> transactionIdSupplier =
                () -> transactions.stream()
                        .mapToInt(Transaction::getTransactionId)
                        .max()
                        .orElse(0) + 1;

        BankingOperation interestOperation =
                amount -> amount * 0.04;

        if (!customers.isEmpty()) {

            Customer firstCustomer = customers.get(0);

            System.out.println(
                    "Premium customer check: "
                            + isPremium.test(firstCustomer)
            );

            customerConsumer.accept(firstCustomer);

            System.out.println(
                    "Customer summary: "
                            + customerSummary.apply(firstCustomer)
            );

            System.out.println(
                    "Next transaction ID: "
                            + transactionIdSupplier.get()
            );

            System.out.println(
                    "Interest on 10,000 at 4%: "
                            + interestOperation.operate(10000)
            );
        }
    }

    private static int readInteger(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(
                        "Please enter a valid integer."
                );
            }
        }
    }

    private static long readLong(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine();

            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println(
                        "Please enter a valid account number."
                );
            }
        }
    }

    private static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine();

            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println(
                        "Please enter a valid amount."
                );
            }
        }
    }

    private static void demonstrateRecords() {

        Customer firstCustomer = customers.get(0);

        CustomerSummary customerSummary = new CustomerSummary(
                firstCustomer.getCustomerId(),
                firstCustomer.getName(),
                firstCustomer.getCity(),
                firstCustomer.getCustomerType()
        );

        long accountNumber = accounts.get(0).getAccountNumber();

        List<Transaction> accountTransactions =
                bankingService.getTransactionsByAccount(
                        transactions,
                        accountNumber
                );

        double totalAmount = accountTransactions.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();

        TransactionSummary transactionSummary =
                new TransactionSummary(
                        accountNumber,
                        accountTransactions.size(),
                        totalAmount
                );

        System.out.println("\nRECORD DEMONSTRATION");
        System.out.println("=========================================");
        System.out.println(customerSummary);
        System.out.println(transactionSummary);
    }
}