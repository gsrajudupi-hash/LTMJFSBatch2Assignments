package com.example.service;

import com.example.exception.CustomerNotFoundException;
import com.example.exception.InsufficientBalanceException;
import com.example.exception.InvalidAccountException;
import com.example.exception.InvalidTransactionException;
import com.example.model.*;
import com.example.record.CustomerRecord;
import com.example.record.Transaction;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class BankingService {

    private final List<Customer> customers = new ArrayList<>();
    private final List<BankAccount> accounts = new ArrayList<>();
    private final List<Transaction> transactions = new ArrayList<>();

    private long nextAccountNumber = 100001;
    private int nextTransactionId = 1;

    public synchronized void addCustomer(Customer customer){
        if(customers.contains(customer)){
            throw new IllegalArgumentException("Customer already exists");
        }
        customers.add(customer);
    }

    public List<Customer> getAllCustomers(){
        return new ArrayList<>(customers);
    }

    public Customer findCustomer(int customerId){
        return customers.stream()
                .filter(c -> c.getCustomerId() == customerId)
                .findFirst()
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found: " + customerId));
    }

    public synchronized long createAccount(int customerId, String type, double openingBalance){
        findCustomer(customerId);
        validateAmountOrZero(openingBalance);
        long accountNumber = nextAccountNumber++;
        BankAccount account = switch(type.toUpperCase()){
            case "SAVINGS" -> new SavingsAccount(accountNumber, customerId,  openingBalance);
            case "CURRENT" -> new CurrentAccount(accountNumber, customerId, openingBalance);
            case "LOAN" -> new LoanAccount(accountNumber, customerId, openingBalance);
            default -> throw new InvalidTransactionException("Invalid account type");
        };
        if(!"LOAN".equalsIgnoreCase(type) && openingBalance < account.getMinimumBalance()){
            throw new InsufficientBalanceException("Minimum opening balance required: " + account.getMinimumBalance());
        }
        accounts.add(account);
        if(openingBalance > 0){
            addTransaction(accountNumber, "DEPOSIT", openingBalance, "Opening balance");
        }
        return accountNumber;
    }

    public List<BankAccount> getAllAccount(){
        return new ArrayList<>(accounts);
    }

    public BankAccount findAccount(long accountNumber){
        return accounts.stream()
                .filter(a -> a.getAccountNumber() == accountNumber)
                .findFirst()
                .orElseThrow(() -> new InvalidAccountException("Account not found: " + accountNumber));
    }

    public synchronized void deposit(long accountNumber, double amount){
        validateAmount(amount);
        BankAccount account = findAccount(accountNumber);
        validateActiveAccount(account);
        account.credit(amount);
        addTransaction(accountNumber, "DEPOSIT", amount, "Money deposited");
    }

    public synchronized void withdraw(long accountNumber, double amount){
        validateAmount(amount);
        BankAccount account = findAccount(accountNumber);
        validateActiveAccount(account);
        double remainingBalance = account.getBalance() - amount;
        if(remainingBalance < account.getMinimumBalance()){
            throw new InsufficientBalanceException("Insufficient balance. Minimum balance required: " + account.getMinimumBalance());
        }
        account.debit(amount);
        addTransaction(accountNumber, "WITHDRAW", amount, "Money withdraw");
    }

    public synchronized void transfer(long sourceAccount, long targetAccount, double amount){
        validateAmount(amount);
        if(sourceAccount == targetAccount){
            throw new InvalidTransactionException("Source and target accounts cannot be same");
        }
        BankAccount source = findAccount(sourceAccount);
        BankAccount target = findAccount(targetAccount);
        validateActiveAccount(target);
        double remainingBalance = source.getBalance() - amount;
        if(remainingBalance < source.getMinimumBalance()){
            throw new InsufficientBalanceException("Insufficient balance for transfer");
        }
        source.debit(amount);
        target.credit(amount);
        addTransaction(sourceAccount, "TRANSFER", amount, "Transferred to " + targetAccount);
        addTransaction(targetAccount, "TRANSFER", amount, "Received from " + sourceAccount);
    }

    public synchronized void calculateInterest(long accountNumber, double rate){
        if(!Double.isFinite(rate) || rate < 0){
            throw new InvalidTransactionException("Invalid interest rate");
        }
        BankAccount account = findAccount(accountNumber);
        double interest = account.getBalance() * rate / 100;
        if(interest > 0){
            account.credit(interest);
            addTransaction(accountNumber, "INTEREST", interest, "Interest credited");
        }
    }

    public double checkBalance(long accountNumber){
        return findAccount(accountNumber).getBalance();
    }

    private void addTransaction(long accountNumber, String type, double amount, String description){
        transactions.add(new Transaction(nextTransactionId++, accountNumber, type, amount, LocalDateTime.now(), description));
    }

    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }

    public List<Transaction> getDeposits(){
        return transactions.stream()
                .filter(t -> t.transactionType().equals("DEPOSIT"))
                .collect(Collectors.toList());
    }

    public List<Transaction> getWithdrawals() {
        return transactions.stream()
                .filter(t ->
                        t.transactionType().equals("WITHDRAW"))
                .collect(Collectors.toList());
    }

    public List<Transaction> getTransfers() {
        return transactions.stream()
                .filter(t -> t.transactionType().equals("TRANSFER"))
                .collect(Collectors.toList());
    }

    public List<Transaction> getTransactionsAbove50000() {
        return transactions.stream()
                .filter(t -> t.amount() > 50000)
                .collect(Collectors.toList());
    }

    public List<Transaction> getSortedTransactions() {
        return transactions.stream()
                .sorted(Comparator.comparing(Transaction::transactionDate))
                .collect(Collectors.toList());
    }

    public List<Transaction> getLatestFiveTransactions() {
        return transactions.stream()
                .sorted(Comparator.comparing(Transaction::transactionDate)
                        .reversed())
                .limit(5)
                .collect(Collectors.toList());
    }

    public double getTotalBalance() {
        return accounts.stream()
                .map(BankAccount::getBalance)
                .reduce(0.0, Double::sum);
    }

    public double getAverageBalance() {
        return accounts.stream()
                .collect(Collectors.averagingDouble(BankAccount::getBalance));
    }

    public Optional<BankAccount> getHighestBalanceAccount() {
        return accounts.stream()
                .max(Comparator.comparingDouble(BankAccount::getBalance));
    }

    public Optional<BankAccount> getLowestBalanceAccount() {
        return accounts.stream()
                .min(Comparator.comparingDouble(BankAccount::getBalance));
    }

    public long getPremiumCustomerCount() {
        return customers.stream()
                .filter(c -> c.getCustomerType().equalsIgnoreCase("PREMIUM"))
                .count();
    }

    public Map<String, Long> getCustomersByCity() {
        return customers.stream()
                .collect(Collectors.groupingBy(Customer::getCity, Collectors.counting()));
    }

    public Map<String, Long> getAccountsByType() {
        return accounts.stream()
                .collect(Collectors.groupingBy(BankAccount::getAccountType, Collectors.counting()));
    }

    public Map<String, Double> getBalanceByAccountType() {
        return accounts.stream()
                .collect(Collectors.groupingBy(BankAccount::getAccountType, Collectors.summingDouble(BankAccount::getBalance)));
    }

    public Map<String, Long> getCustomersByType() {
        return customers.stream()
                .collect(Collectors.groupingBy(Customer::getCustomerType, Collectors.counting()));
    }

    public double getTotalDeposits() {
        return transactions.stream()
                .filter(t -> t.transactionType().equals("DEPOSIT"))
                .mapToDouble(Transaction::amount)
                .sum();
    }

    public double getTotalWithdrawals() {
        return transactions.stream()
                .filter(t -> t.transactionType().equals("WITHDRAW"))
                .mapToDouble(Transaction::amount)
                .sum();
    }

    public Map<String, Long> getTransactionCountByType() {
        return transactions.stream()
                .collect(Collectors.groupingBy(Transaction::transactionType, Collectors.counting()));
    }

    public List<Customer> getHighValueCustomers() {
        return customers.stream()
                .filter(customer -> {
                    double total = accounts.stream()
                                    .filter(account -> account.getCustomerId() == customer.getCustomerId())
                                    .mapToDouble(BankAccount::getBalance)
                                    .sum();
                    return total > 100000;
                })
                .collect(Collectors.toList());
    }

    public List<CustomerRecord> getTopThreeCustomers() {
        return customers.stream()
                .map(c -> new CustomerRecord(
                        c.getCustomerId(),
                        c.getName(),
                        c.getCity(),
                        c.getCustomerType()))
                .sorted(Comparator.comparingDouble((CustomerRecord c) -> accounts.stream()
                                                        .filter(a -> a.getCustomerId() == c.customerId())
                                                        .mapToDouble(BankAccount::getBalance)
                                                        .sum())
                                                        .reversed())

                .limit(3)
                .collect(Collectors.toList());
    }

    public List<BankAccount> searchAccounts(
            String type,
            Double minBalance,
            Double maxBalance,
            String status) {

        Predicate<BankAccount> predicate = a -> true;
        if (type != null && !type.isBlank()) {
            predicate = predicate.and(a -> a.getAccountType().equalsIgnoreCase(type));
        }

        if (minBalance != null) {
            predicate = predicate.and(a -> a.getBalance() >= minBalance);
        }

        if (maxBalance != null) {
            predicate = predicate.and(a -> a.getBalance() <= maxBalance);
        }

        if (status != null && !status.isBlank()) {
            predicate = predicate.and(a -> a.getStatus().equalsIgnoreCase(status));
        }

        return accounts.stream()
                .filter(predicate)
                .sorted(Comparator.comparingDouble(BankAccount::getBalance).reversed())
                .collect(Collectors.toList());
    }

    public void loadSampleData() {
        addCustomer(new Customer(
                101, "Rahul", "rahul@gmail.com",
                "Bangalore", "9876543210", "PREMIUM"));
        addCustomer(new Customer(
                102, "Priya", "priya@gmail.com",
                "Mangalore", "9876543211", "REGULAR"));
        addCustomer(new Customer(
                103, "Arun", "arun@gmail.com",
                "Mysore", "9876543212", "PREMIUM"));
        addCustomer(new Customer(
                104, "Sneha", "sneha@gmail.com",
                "Udupi", "9876543213", "REGULAR"));
        addCustomer(new Customer(
                105, "Kiran", "kiran@gmail.com",
                "Bangalore", "9876543214", "PREMIUM"));
        addCustomer(new Customer(
                106, "Divya", "divya@gmail.com",
                "Chennai", "9876543215", "REGULAR"));
        addCustomer(new Customer(
                107, "Vikram", "vikram@gmail.com",
                "Hyderabad", "9876543216", "PREMIUM"));
        addCustomer(new Customer(
                108, "Meera", "meera@gmail.com",
                "Mangalore", "9876543217", "REGULAR"));
        addCustomer(new Customer(
                109, "Ajay", "ajay@gmail.com",
                "Bangalore", "9876543218", "PREMIUM"));
        addCustomer(new Customer(
                110, "Nisha", "nisha@gmail.com",
                "Mysore", "9876543219", "REGULAR"));

        createAccount(101, "SAVINGS", 85000);
        createAccount(101, "CURRENT", 120000);
        createAccount(102, "SAVINGS", 45000);
        createAccount(103, "SAVINGS", 175000);
        createAccount(104, "CURRENT", 65000);
        createAccount(105, "SAVINGS", 98000);
        createAccount(106, "SAVINGS", 30000);
        createAccount(107, "CURRENT", 210000);
        createAccount(108, "SAVINGS", 55000);
        createAccount(109, "SAVINGS", 135000);
        createAccount(110, "CURRENT", 75000);
        createAccount(102, "LOAN", 25000);
        createAccount(103, "CURRENT", 160000);
        createAccount(104, "SAVINGS", 40000);
        createAccount(105, "LOAN", 15000);

        for (int i = 0; i < 5; i++) {
            BankAccount account = accounts.get(i);
            addTransaction(
                    account.getAccountNumber(),
                    "DEPOSIT",
                    1000 + i * 500,
                    "Sample deposit");
            addTransaction(
                    account.getAccountNumber(),
                    "WITHDRAW",
                    500 + i * 100,
                    "Sample withdrawal");
            addTransaction(
                    account.getAccountNumber(),
                    "TRANSFER",
                    750 + i * 250,
                    "Sample transfer");
        }
    }

    private void validateAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new InvalidTransactionException("Amount must be positive");
        }
    }

    private void validateAmountOrZero(double amount) {
        if (!Double.isFinite(amount) || amount < 0) {
            throw new InvalidTransactionException("Invalid amount");
        }
    }

    private void validateActiveAccount(BankAccount account) {
        if (!"ACTIVE".equalsIgnoreCase(account.getStatus())) {
            throw new InvalidAccountException("Account is not active");
        }
    }
}