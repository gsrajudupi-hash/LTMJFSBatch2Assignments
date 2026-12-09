package com.bank;

import com.bank.model.*;
import com.bank.service.BankingService;
import com.bank.util.BankingReport;
import java.util.Scanner;

public class Main {
    private static final Scanner SC = new Scanner(System.in);
    private static final BankingService SERVICE = new BankingService();

    public static void main(String[] args) {
        SERVICE.loadSampleData();
        BankingReport report = new BankingReport(SERVICE);
        System.out.println("BFS Banking Application started. Sample data loaded.");
        boolean running = true;
        while (running) {
            printMenu();
            try {
                int choice = readInt("Enter choice: ");
                switch (choice) {
                    case 1 -> addCustomer();
                    case 2 -> SERVICE.getCustomers().forEach(System.out::println);
                    case 3 -> System.out.println(SERVICE.findCustomer(readInt("Customer ID: ")));
                    case 4 -> addAccount();
                    case 5 -> SERVICE.getAccounts().forEach(System.out::println);
                    case 6 -> SERVICE.deposit(readLong("Account number: "), readDouble("Amount: "));
                    case 7 -> SERVICE.withdraw(readLong("Account number: "), readDouble("Amount: "));
                    case 8 -> SERVICE.transfer(readLong("Source account: "), readLong("Target account: "), readDouble("Amount: "));
                    case 9 -> System.out.println("Balance: " + SERVICE.checkBalance(readLong("Account number: ")));
                    case 10 -> SERVICE.getTransactions().forEach(System.out::println);
                    case 11 -> System.out.println(SERVICE.generateBankingDashboard());
                    case 12 -> SERVICE.getCustomers().forEach(c -> System.out.println(SERVICE.customerJson(c)));
                    case 13 -> {
                        System.out.println("Accounts by type: " + SERVICE.accountsByType());
                        System.out.println("Balance by type: " + SERVICE.balanceByAccountType());
                    }
                    case 14 -> {
                        System.out.println("Counts: " + SERVICE.transactionCountsByType());
                        System.out.println("Transactions above 50000: " + SERVICE.transactionsAbove(50000));
                        System.out.println("Average transaction: " + SERVICE.averageTransaction());
                    }
                    case 15 -> System.out.println(SERVICE.accountStatement(readLong("Account number: ")));
                    case 16 -> running = false;
                    case 17 -> report.demonstrateJava8Features();
                    default -> System.out.println("Invalid menu choice.");
                }
                if (choice >= 6 && choice <= 8) System.out.println("Operation completed successfully.");
            } catch (RuntimeException ex) {
                System.out.println("Operation failed: " + ex.getMessage());
            }
        }
        System.out.println("Thank you for using BFS Banking Application.");
    }

    private static void printMenu() {
        System.out.println("""
                \n========== BFS BANKING MENU ==========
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
                12. Customer Report (JSON)
                13. Account Type Report
                14. Transaction Report
                15. Generate Account Statement
                16. Exit
                17. Demonstrate Java 8 and Java 17 Features
                =====================================
                """);
    }
    private static void addCustomer() {
        int id = readInt("Customer ID: ");
        System.out.print("Name: "); String name = SC.nextLine();
        System.out.print("Email: "); String email = SC.nextLine();
        System.out.print("City: "); String city = SC.nextLine();
        System.out.print("Phone: "); String phone = SC.nextLine();
        System.out.print("Type (PREMIUM/REGULAR): "); String type = SC.nextLine();
        SERVICE.addCustomer(new Customer(id, name, email, city, phone, type));
        System.out.println("Customer added.");
    }
    private static void addAccount() {
        long number = readLong("Account number: ");
        int customerId = readInt("Customer ID: ");
        System.out.print("Type (SAVINGS/CURRENT/LOAN): ");
        String type = SC.nextLine().trim().toUpperCase();
        double balance = readDouble("Opening balance: ");
        BankAccount account = switch (type) {
            case "SAVINGS" -> new SavingsAccount(number, customerId, balance);
            case "CURRENT" -> new CurrentAccount(number, customerId, balance);
            case "LOAN" -> new LoanAccount(number, customerId, balance);
            default -> throw new IllegalArgumentException("Unknown account type");
        };
        SERVICE.addAccount(account);
        System.out.println("Account added.");
    }
    private static int readInt(String prompt) {
        System.out.print(prompt); return Integer.parseInt(SC.nextLine().trim());
    }
    private static long readLong(String prompt) {
        System.out.print(prompt); return Long.parseLong(SC.nextLine().trim());
    }
    private static double readDouble(String prompt) {
        System.out.print(prompt); return Double.parseDouble(SC.nextLine().trim());
    }
}
