package com.example.util;

import com.example.model.BankAccount;
import com.example.model.Customer;
import com.example.service.BankingService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class BankingReport {

    private final BankingService service;

    public BankingReport(BankingService service) {
        this.service = service;
    }

    public void generateBankingDashboard() {
        System.out.println("""
                =================================
                  BANKING ANALYTICS DASHBOARD
                =================================
                """);
        System.out.println("Total Customers: " + service.getAllCustomers().size());
        System.out.println("Premium Customers: " + service.getPremiumCustomerCount());
        System.out.println("Total Accounts: " + service.getAllAccount().size());
        System.out.printf(Locale.US, "Total Balance: ₹%,.2f%n", service.getTotalBalance());
        System.out.printf(Locale.US, "Average Balance: ₹%,.2f%n", service.getAverageBalance());

        service.getHighestBalanceAccount().ifPresent(a -> System.out.println("Highest Balance Account: " + a));
        System.out.println("Total Transactions: " + service.getAllTransactions().size());
        System.out.println("Total Deposits: " + service.getTotalDeposits());
        System.out.println("Total Withdrawals: " + service.getTotalWithdrawals());
        System.out.println("Accounts By Type: " + service.getAccountsByType());
        System.out.println("Customers By City: " + service.getCustomersByCity());
        System.out.println("Transactions By Type: " + service.getTransactionCountByType());
    }

    public void generateAccountStatement(long accountNumber) {
        BankAccount account = service.findAccount(accountNumber);
        Customer customer = service.findCustomer(account.getCustomerId());

        String statement = """
                =================================
                       BANK ACCOUNT STATEMENT
                =================================
                Account Number : %d
                Customer : %s
                Account Type : %s
                Balance : ₹%,.2f
                Status : %s
                Generated At : %s
                =================================
                """.formatted(
                account.getAccountNumber(),
                customer.getName(),
                account.getAccountType(),
                account.getBalance(),
                account.getStatus(),
                LocalDateTime.now().format(
                        DateTimeFormatter.ofPattern(
                                "dd-MM-yyyy HH:mm:ss"))
        );
        System.out.println(statement);
    }

    public void generateCustomerReport() {
        service.getAllCustomers().stream()
                .sorted(java.util.Comparator.comparing(Customer::getName))
                .forEach(System.out::println);
        System.out.println("High Value Customers:");
        service.getHighValueCustomers().forEach(System.out::println);
        System.out.println("Top Three Customers:");
        service.getTopThreeCustomers().forEach(System.out::println);
    }

    public void generateAccountReport() {
        System.out.println("Accounts by Type: " + service.getAccountsByType());
        System.out.println("Balance by Account Type: " + service.getBalanceByAccountType());
        service.getHighestBalanceAccount().ifPresent(a -> System.out.println("Highest: " + a));
        service.getLowestBalanceAccount().ifPresent(a -> System.out.println("Lowest: " + a));
    }

    public void generateTransactionReport() {
        System.out.println("Transaction Counts: " + service.getTransactionCountByType());
        System.out.println("Deposits: " + service.getTotalDeposits());
        System.out.println("Withdrawals: " + service.getTotalWithdrawals());
        System.out.println("Transactions above ₹50,000:");
        service.getTransactionsAbove50000().forEach(System.out::println);
        System.out.println("Latest Five Transactions:");
        service.getLatestFiveTransactions().forEach(System.out::println);
    }
}
