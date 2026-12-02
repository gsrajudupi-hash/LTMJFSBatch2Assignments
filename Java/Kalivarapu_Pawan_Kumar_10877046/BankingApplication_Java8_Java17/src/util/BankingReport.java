package util;

import model.BankAccount;
import model.Customer;
import model.Transaction;
import record.CustomerRecord;
import service.BankingService;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Author  : Pawan Kumar
 * Date    : 24-11-2026
 * Time    : 23:17
 * Project : BankingApplication
 *
 */


public class BankingReport {

    //Task 28
    public String generateAccountStatement(BankAccount bankAccount, String customerName) {
        return """
                ================================
                BANK ACCOUNT STATEMENT
                ================================
                Account Number  :%d
                Customer        :%s
                Account Type    :%s
                Balance         :%.2f
                Status          :%s
                ================================
                """.formatted(
                        bankAccount.getAccountNumber(),
                        customerName,
                        bankAccount.getAccountType(),
                        bankAccount.getBalance(),
                        bankAccount.getStatus()
        );
    }

    //Task 29
    public String generateCustomerJson(Customer customer) {

        return """
            {
              "customerId": %d,
              "name": "%s",
              "city": "%s",
              "customerType": "%s"
            }
            """.formatted(
                customer.getCustomerId(),
                customer.getName(),
                customer.getCity(),
                customer.getCustomerType()
        );
    }

    //Task 30
    public String generateBankingReport(
            List<BankAccount> bankAccounts,
            List<Customer> customers,
            List<Transaction> transactions,
            BankingService bankingService
    ){

        long totalCustomers=customers.size();

        long totalAccounts=bankAccounts.size();

        List<Customer> premiumCustomer=customers.stream()
                .filter(customer->customer.getCustomerType().equalsIgnoreCase("Premium"))
                .toList();

        long premiumCustomers=premiumCustomer.size();

        double totalBalance=bankAccounts.stream()
                .mapToDouble(BankAccount::getBalance)
                .sum();

        // Optional
        Optional<BankAccount> highestBalanceAccount =
                bankAccounts.stream()
                        .max(Comparator.comparingDouble(
                                BankAccount::getBalance
                        ));

        long transaction=transactions.size();

        double totalDeposits = transactions.stream()
                .filter(transaction1 ->
                        transaction1.getTransactionType()
                                .equalsIgnoreCase("DEPOSIT"))
                .mapToDouble(Transaction::getAmount)
                .sum();


        double totalWithdrawals = transactions.stream()
                .filter(transaction1 ->
                        transaction1.getTransactionType()
                                .equalsIgnoreCase("WITHDRAWAL"))
                .mapToDouble(Transaction::getAmount)
                .sum();

        // Collectors: groupingBy + counting
        Map<String, Long> accountsByType =
                bankAccounts.stream()
                        .collect(Collectors.groupingBy(
                                BankAccount::getAccountType,
                                Collectors.counting()
                        ));

        // Collectors: groupingBy
        Map<String, List<Customer>> customersByCity =
                customers.stream()
                        .collect(Collectors.groupingBy(
                                Customer::getCity
                        ));

        // Record demonstration
        List<CustomerRecord> customerRecords =
                customers.stream()
                        .map(customer ->
                                new CustomerRecord(
                                        customer.getCustomerId(),
                                        customer.getName(),
                                        customer.getCity(),
                                        customer.getCustomerType()
                                )
                        )
                        .toList();

        // Switch expression demonstration
        Map<String, Long> transactionsByCategory =
                transactions.stream()
                        .collect(Collectors.groupingBy(
                                transaction1 ->
                                        bankingService
                                                .getTransactionCategory(
                                                        transaction1
                                                                .getTransactionType()
                                                ),
                                Collectors.counting()
                        ));

        String highestAccountNumber = highestBalanceAccount
                .map(account ->
                        String.valueOf(account.getAccountNumber()))
                .orElse("Not available");


        // Text block
        return """
                ==================================================
                       BANKING ANALYTICS DASHBOARD
                ==================================================
                Total Customers             : %d
                Premium Customers           : %d
                Total Accounts              : %d
                Total Account Balance       : %.2f
                Highest Balance Account No. : %s

                Total Transactions          : %d
                Total Deposits              : %.2f
                Total Withdrawals           : %.2f

                Accounts By Type            : %s
                Customers By City           : %s
                Transactions By Category    : %s
                Customer Records Created    : %d
                ==================================================
                """.formatted(
                totalCustomers,
                premiumCustomers,
                totalAccounts,
                totalBalance,
                highestAccountNumber,
                transaction,
                totalDeposits,
                totalWithdrawals,
                accountsByType,
                customersByCity.keySet(),
                transactionsByCategory,
                customerRecords.size());
    }
}
