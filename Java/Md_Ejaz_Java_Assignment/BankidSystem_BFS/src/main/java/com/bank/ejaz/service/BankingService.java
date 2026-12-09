package com.bank.ejaz.service;

import com.bank.ejaz.exception.InsufficientBalanceException;
import com.bank.ejaz.exception.InvalidAmountException;
import com.bank.ejaz.model.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class BankingService {

    // =========================================================
    // CUSTOMER STREAM OPERATIONS
    // =========================================================

    public List<Customer> getPremiumCustomers(
            List<Customer> customers) {

        return customers.stream()
                .filter(customer ->
                        customer.getCustomerType()
                                .equalsIgnoreCase("PREMIUM"))
                .collect(Collectors.toList());
    }

    public List<String> getCustomerNames(
            List<Customer> customers) {

        return customers.stream()
                .map(Customer::getName)
                .collect(Collectors.toList());
    }

    public List<Customer> sortCustomersByName(
            List<Customer> customers) {

        return customers.stream()
                .sorted(
                        Comparator.comparing(
                                Customer::getName,
                                String.CASE_INSENSITIVE_ORDER
                        )
                )
                .collect(Collectors.toList());
    }

    public List<String> getUniqueCities(
            List<Customer> customers) {

        return customers.stream()
                .map(Customer::getCity)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<Customer> getFirstFiveCustomers(
            List<Customer> customers) {

        return customers.stream()
                .limit(5)
                .collect(Collectors.toList());
    }

    public List<Customer> skipFirstFiveCustomers(
            List<Customer> customers) {

        return customers.stream()
                .skip(5)
                .collect(Collectors.toList());
    }

    public Optional<Customer> findFirstPremiumCustomer(
            List<Customer> customers) {

        return customers.stream()
                .filter(customer ->
                        customer.getCustomerType()
                                .equalsIgnoreCase("PREMIUM"))
                .findFirst();
    }

    public boolean hasPremiumCustomer(
            List<Customer> customers) {

        return customers.stream()
                .anyMatch(customer ->
                        customer.getCustomerType()
                                .equalsIgnoreCase("PREMIUM"));
    }

    public boolean areAllCustomersPremium(
            List<Customer> customers) {

        return customers.stream()
                .allMatch(customer ->
                        customer.getCustomerType()
                                .equalsIgnoreCase("PREMIUM"));
    }

    // =========================================================
    // ACCOUNT STREAM OPERATIONS
    // =========================================================

    public long getTotalAccounts(
            List<BankAccount> accounts) {

        return accounts.stream()
                .count();
    }

    public BankAccount getHighestBalanceAccount(
            List<BankAccount> accounts) {

        return accounts.stream()
                .max(
                        Comparator.comparingDouble(
                                BankAccount::getBalance
                        )
                )
                .orElse(null);
    }

    public BankAccount getLowestBalanceAccount(
            List<BankAccount> accounts) {

        return accounts.stream()
                .min(
                        Comparator.comparingDouble(
                                BankAccount::getBalance
                        )
                )
                .orElse(null);
    }

    /*
     * Demonstrates reduce()
     */
    public double getTotalBalance(
            List<BankAccount> accounts) {

        return accounts.stream()
                .map(BankAccount::getBalance)
                .reduce(0.0, Double::sum);
    }

    /*
     * Demonstrates mapToDouble() + sum()
     */
    public double calculateTotalAccountBalance(
            List<BankAccount> accounts) {

        return accounts.stream()
                .mapToDouble(BankAccount::getBalance)
                .sum();
    }

    public double calculateAverageAccountBalance(
            List<BankAccount> accounts) {

        return accounts.stream()
                .mapToDouble(BankAccount::getBalance)
                .average()
                .orElse(0.0);
    }

    public Optional<BankAccount> findAccountByNumber(
            List<BankAccount> accounts,
            long accountNumber) {

        return accounts.stream()
                .filter(account ->
                        account.getAccountNumber()
                                == accountNumber)
                .findFirst();
    }

    // =========================================================
    // COLLECTORS
    // =========================================================

    public Map<String, List<Customer>> groupCustomersByCity(
            List<Customer> customers) {

        return customers.stream()
                .collect(
                        Collectors.groupingBy(
                                Customer::getCity
                        )
                );
    }

    public Map<Boolean, List<Customer>>
    partitionCustomersByPremiumStatus(
            List<Customer> customers) {

        return customers.stream()
                .collect(
                        Collectors.partitioningBy(
                                customer ->
                                        customer.getCustomerType()
                                                .equalsIgnoreCase(
                                                        "PREMIUM"
                                                )
                        )
                );
    }

    public String getCustomerNamesJoined(
            List<Customer> customers) {

        return customers.stream()
                .map(Customer::getName)
                .collect(
                        Collectors.joining(", ")
                );
    }

    // =========================================================
    // TRANSACTION STREAM OPERATIONS
    // =========================================================

    public List<Transaction> getDepositTransactions(
            List<Transaction> transactions) {

        return transactions.stream()
                .filter(transaction ->
                        transaction.getTransactionType()
                                .equalsIgnoreCase("DEPOSIT"))
                .collect(Collectors.toList());
    }

    public double getTotalTransactionAmount(
            List<Transaction> transactions) {

        return transactions.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public List<Transaction> getTransactionsByAccount(
            List<Transaction> transactions,
            long accountNumber) {

        return transactions.stream()
                .filter(transaction ->
                        transaction.getAccountNumber()
                                == accountNumber)
                .collect(Collectors.toList());
    }

    public List<Transaction> getTransactionsByDate(
            List<Transaction> transactions,
            LocalDate date) {

        return transactions.stream()
                .filter(transaction ->
                        transaction.getTransactionDate()
                                .toLocalDate()
                                .equals(date))
                .collect(Collectors.toList());
    }

    // =========================================================
    // DATE AND TIME API
    // =========================================================

    public String formatTransactionDate(
            Transaction transaction) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "dd-MM-yyyy HH:mm:ss"
                );

        return transaction
                .getTransactionDate()
                .format(formatter);
    }

    // =========================================================
    // JAVA 17 PATTERN MATCHING
    // =========================================================

    public String getAccountDetails(
            BankAccount account) {

        if (account instanceof SavingsAccount savings) {

            return "Savings Account | Interest Rate: "
                    + savings.getInterestRate();
        }

        if (account instanceof CurrentAccount current) {

            return "Current Account | Overdraft Limit: "
                    + current.getOverdraftLimit();
        }

        if (account instanceof LoanAccount loan) {

            return "Loan Account | Loan Amount: "
                    + loan.getLoanAmount()
                    + " | Interest Rate: "
                    + loan.getInterestRate();
        }

        return "Unknown Account Type";
    }

    // =========================================================
    // JAVA 17 SWITCH EXPRESSION
    // =========================================================

    public String getTransactionMessage(
            Transaction transaction) {

        return switch (
                transaction.getTransactionType()
                        .toUpperCase()
                ) {

            case "DEPOSIT" ->
                    "Money deposited successfully";

            case "WITHDRAWAL" ->
                    "Money withdrawn successfully";

            case "TRANSFER" ->
                    "Money transferred successfully";

            default ->
                    "Unknown transaction type";
        };
    }

    // =========================================================
    // JAVA TEXT BLOCK
    // =========================================================

    public String getBankingReport() {

        return """
                ==================================
                        BANKING REPORT
                ==================================
                Services Available:
                1. Savings Account
                2. Current Account
                3. Loan Account
                4. Deposits
                5. Withdrawals
                6. Fund Transfers
                ==================================
                """;
    }

    // =========================================================
    // BANKING ANALYTICS DASHBOARD
    // =========================================================

    public void displayBankingDashboard(
            List<Customer> customers,
            List<BankAccount> accounts,
            List<Transaction> transactions) {

        long totalCustomers =
                customers.stream().count();

        long totalAccounts =
                accounts.stream().count();

        double totalBalance =
                accounts.stream()
                        .mapToDouble(
                                BankAccount::getBalance
                        )
                        .sum();

        double averageBalance =
                accounts.stream()
                        .mapToDouble(
                                BankAccount::getBalance
                        )
                        .average()
                        .orElse(0.0);

        long totalTransactions =
                transactions.stream().count();

        double totalTransactionAmount =
                transactions.stream()
                        .mapToDouble(
                                Transaction::getAmount
                        )
                        .sum();

        System.out.println("""
                
                ========================================
                     BANKING ANALYTICS DASHBOARD
                ========================================
                """);

        System.out.println(
                "Total Customers          : "
                        + totalCustomers
        );

        System.out.println(
                "Total Accounts           : "
                        + totalAccounts
        );

        System.out.println(
                "Total Bank Balance       : "
                        + totalBalance
        );

        System.out.println(
                "Average Account Balance  : "
                        + averageBalance
        );

        System.out.println(
                "Total Transactions       : "
                        + totalTransactions
        );

        System.out.println(
                "Transaction Amount       : "
                        + totalTransactionAmount
        );

        System.out.println("""
                ========================================
                """);
    }

    // =========================================================
    // DEPOSIT
    // =========================================================

    public void deposit(
            BankAccount account,
            double amount,
            List<Transaction> transactions)
            throws InvalidAmountException {

        if (amount <= 0) {

            throw new InvalidAmountException(
                    "Deposit amount must be greater than zero."
            );
        }

        account.setBalance(
                account.getBalance() + amount
        );

        Transaction transaction =
                new Transaction(
                        getNextTransactionId(transactions),
                        account.getAccountNumber(),
                        "DEPOSIT",
                        amount,
                        LocalDateTime.now(),
                        "Amount deposited"
                );

        transactions.add(transaction);
    }

    // =========================================================
    // WITHDRAW
    // =========================================================

    public void withdraw(
            BankAccount account,
            double amount,
            List<Transaction> transactions)
            throws InvalidAmountException,
            InsufficientBalanceException {

        if (amount <= 0) {

            throw new InvalidAmountException(
                    "Withdrawal amount must be greater than zero."
            );
        }

        double availableAmount =
                account.getBalance();

        /*
         * Current accounts are allowed to use
         * their overdraft facility.
         */
        if (account instanceof CurrentAccount currentAccount) {

            availableAmount +=
                    currentAccount.getOverdraftLimit();
        }

        if (amount > availableAmount) {

            throw new InsufficientBalanceException(
                    "Insufficient available balance. "
                            + "Available amount: "
                            + availableAmount
            );
        }

        account.setBalance(
                account.getBalance() - amount
        );

        Transaction transaction =
                new Transaction(
                        getNextTransactionId(transactions),
                        account.getAccountNumber(),
                        "WITHDRAWAL",
                        amount,
                        LocalDateTime.now(),
                        "Amount withdrawn"
                );

        transactions.add(transaction);
    }

    // =========================================================
    // TRANSFER
    // =========================================================

    public void transfer(
            BankAccount fromAccount,
            BankAccount toAccount,
            double amount,
            List<Transaction> transactions)
            throws InvalidAmountException,
            InsufficientBalanceException {

        if (amount <= 0) {

            throw new InvalidAmountException(
                    "Transfer amount must be greater than zero."
            );
        }

        if (fromAccount.getAccountNumber()
                == toAccount.getAccountNumber()) {

            throw new InvalidAmountException(
                    "Source and destination accounts "
                            + "cannot be the same."
            );
        }

        /*
         * Calculate the amount available for transfer.
         */
        double availableAmount =
                fromAccount.getBalance();

        /*
         * Current account can use overdraft.
         */
        if (fromAccount
                instanceof CurrentAccount currentAccount) {

            availableAmount +=
                    currentAccount.getOverdraftLimit();
        }

        if (amount > availableAmount) {

            throw new InsufficientBalanceException(
                    "Insufficient available balance. "
                            + "Available amount: "
                            + availableAmount
            );
        }

        /*
         * Debit source account.
         */
        fromAccount.setBalance(
                fromAccount.getBalance() - amount
        );

        /*
         * Credit destination account.
         */
        toAccount.setBalance(
                toAccount.getBalance() + amount
        );

        LocalDateTime transactionTime =
                LocalDateTime.now();

        /*
         * Source account transaction.
         */
        Transaction debitTransaction =
                new Transaction(
                        getNextTransactionId(transactions),
                        fromAccount.getAccountNumber(),
                        "TRANSFER",
                        amount,
                        transactionTime,
                        "Transfer to account "
                                + toAccount.getAccountNumber()
                );

        transactions.add(debitTransaction);

        /*
         * Destination account transaction.
         */
        Transaction creditTransaction =
                new Transaction(
                        getNextTransactionId(transactions),
                        toAccount.getAccountNumber(),
                        "TRANSFER",
                        amount,
                        transactionTime,
                        "Transfer from account "
                                + fromAccount.getAccountNumber()
                );

        transactions.add(creditTransaction);
    }

    // =========================================================
    // TRANSACTION HISTORY
    // =========================================================

    public void displayTransactionHistory(
            List<Transaction> transactions,
            long accountNumber) {

        transactions.stream()
                .filter(transaction ->
                        transaction.getAccountNumber()
                                == accountNumber)
                .sorted(
                        Comparator.comparing(
                                Transaction::getTransactionDate
                        )
                )
                .forEach(transaction -> {

                    System.out.println(
                            "Transaction ID   : "
                                    + transaction
                                    .getTransactionId()
                    );

                    System.out.println(
                            "Type             : "
                                    + transaction
                                    .getTransactionType()
                    );

                    System.out.println(
                            "Amount           : "
                                    + transaction
                                    .getAmount()
                    );

                    System.out.println(
                            "Date             : "
                                    + formatTransactionDate(
                                    transaction
                            )
                    );

                    System.out.println(
                            "Description      : "
                                    + transaction
                                    .getDescription()
                    );

                    System.out.println(
                            "-----------------------------"
                    );
                });
    }

    // =========================================================
    // TRANSACTION ID GENERATOR
    // =========================================================

    private int getNextTransactionId(
            List<Transaction> transactions) {

        return transactions.stream()
                .mapToInt(
                        Transaction::getTransactionId
                )
                .max()
                .orElse(0)
                + 1;
    }
}