package service;

import exception.CustomerNotFoundException;
import exception.InsufficientBalanceException;
import exception.InvalidAccountException;
import exception.InvalidTransactionException;
import functional.BankingOperation;
import model.*;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * Author  : Pawan Kumar
 * Date    : 23-11-2026
 * Time    : 21:41
 * Project : BankingApplication
 *
 */
public class BankingService {


    private final BankingOperation deposit =(amount, balance) -> amount+balance;
    private final BankingOperation withdraw=(amount, balance) -> balance-amount;
    private final BankingOperation interest=(rate, balance) -> balance*(rate/100);


    // Task 3
    Predicate<Customer> checkPremiumCustomer =
            c->c.getCustomerType().equals("Premium");

    Predicate<Customer> checkBengaloreCustomer =
            c->c.getCity().equals("Bangalore");

    Predicate<Customer>  checkMangloreCustomer =
            c->c.getCity().equals("Mangalore");

    Predicate<Customer> getCustomers=
            c->c.getCustomerId()>105;

    boolean isPremiumCustomer(Customer c){
        return checkPremiumCustomer.test(c);
    }


    // Task 4
    Consumer<Customer> displayCustomer = customer -> System.out.println(customer);

    //Task 5
    Function<Customer,String> getCustomerName= customer -> customer.getName();

    //Task 6
    Supplier<Long> accountNumberGenerator=()-> System.currentTimeMillis();


    //Task 7
    public List<Customer> getPremiumCustomers(List<Customer> customers){
        return customers.stream()
                .filter(customer->customer.getCustomerType().equalsIgnoreCase("Premium"))
                .toList();
    }

    public List<Customer> getBengaloreCustomers(List<Customer> customers){
        return customers.stream()
                .filter(customer -> customer.getCity().equalsIgnoreCase("Bangalore"))
                .toList();
    }

    public List<Customer> getCustomerNameStartsWithA(List<Customer> customers){
        return customers.stream()
                .filter(customer->customer.getName().startsWith("A"))
                .toList();
    }

    public List<Customer> getCustomerById(List<Customer> customers){
        return customers.stream()
                .filter(customer->customer.getCustomerId()>105)
                .toList();
    }

    //Task 8
    public List<String> getCustomerNames(List<Customer> customers){
        return customers.stream()
                .map(customer -> customer.getName())
                .toList();
    }

    //Task 9
    public List<Customer> sortByCustomerName(List<Customer> customers){
        return customers.stream()
                .sorted(Comparator.comparing(Customer::getName))
                .toList();
    }

    public List<Customer> sortByCustomerId(List<Customer> customers){
        return customers.stream()
                .sorted(Comparator.comparing(Customer::getCustomerId))
                .toList();
    }

    public List<Customer> sortByCustomerType(List<Customer> customers){
            return customers.stream()
                    .sorted(Comparator.comparing(Customer::getCustomerType)
                            .thenComparing(Customer::getName)
                    )
                    .toList();
    }

    //Task 10
    public Optional<BankAccount> getHighestBalanceAccount(List<BankAccount> accounts){
        return accounts.stream()
                .max(Comparator.comparing(BankAccount::getBalance));
    }

    //Task 11
    public Optional<BankAccount> getLowestBalanceAccount(List<BankAccount> accounts){
        return accounts.stream()
                .min(Comparator.comparing(BankAccount::getBalance));
    }

    //Task 12
    public double getTotalBalance(List<BankAccount> accounts){
        return accounts.stream()
                .map(account->account.getBalance())
                .reduce(0.0,Double::sum);
    }

    //Task 13
    public double getAverageBalance(List<BankAccount> accounts){
        return accounts.stream()
                .mapToDouble(BankAccount::getBalance)
                .average()
                .orElse(0.0);
    }

    //Task 14
    public long getTotalPremiumCustomers(List<Customer> customers){
        return customers.stream()
                .filter(customer->customer.getCustomerType().equalsIgnoreCase("Premium"))
                .count();
    }

    //Task 15
    public Map<String,List<Customer>> getCustomersByCity(List<Customer> customers){
        return customers.stream()
                .collect(Collectors.groupingBy(Customer::getCity));
    }

    //Task 16
    public Map<String,Long> getAccountTypeWithCount(List<BankAccount> bankAccounts){
        return bankAccounts.stream()
                .collect(Collectors.groupingBy(
                        BankAccount::getAccountType,
                        Collectors.counting()
                ));
    }

    //Task 17
    public Map<String,Double> getAccountTypeWithBalance(List<BankAccount> bankAccounts){
        return bankAccounts.stream()
                .collect(Collectors.groupingBy(
                        BankAccount::getAccountType,
                        Collectors.summingDouble(BankAccount::getBalance)
                ));
    }

    // Task 18
    public List<Customer> getHighValueCustomers(
            List<Customer> customers,
            List<BankAccount> accounts) {

        Map<Integer, Double> totalBalanceByCustomer =
                accounts.stream()
                        .collect(Collectors.groupingBy(
                                BankAccount::getCustomerId,
                                Collectors.summingDouble(
                                        BankAccount::getBalance
                                )
                        ));

        return customers.stream()
                .filter(customer ->
                        totalBalanceByCustomer.getOrDefault(
                                customer.getCustomerId(), 0.0
                        ) > 100000.0
                )
                .toList();
    }

    //Task 19
    public double getTotalDeposits(List<Transaction> transactions) {
        return transactions.stream()
                .filter(transaction ->
                        transaction.getTransactionType()
                                .equalsIgnoreCase("DEPOSIT"))
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public Optional<Transaction> getHighestTransaction(
            List<Transaction> transactions) {

        return transactions.stream()
                .max(Comparator.comparingDouble(
                        Transaction::getAmount
                ));
    }

    public Map<String, Long> getTransactionCountByType(
            List<Transaction> transactions) {

        return transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getTransactionType,
                        Collectors.counting()
                ));
    }

    public double getAverageTransactionAmount(
            List<Transaction> transactions) {

        return transactions.stream()
                .mapToDouble(Transaction::getAmount)
                .average()
                .orElse(0.0);
    }

    public List<Transaction> getTransactionsAbove50000(
            List<Transaction> transactions) {

        return transactions.stream()
                .filter(transaction ->
                        transaction.getAmount() > 50000.0)
                .toList();
    }

    // Task 20 - Optional Class
    public Optional<Customer> getCustomerById(List<Customer> customers, int customerId){
        return customers.stream()
                .filter(customer -> customer.getCustomerId()==customerId)
                .findFirst();
    }



    //Task 26
    // Task 26 - Pattern Matching for instanceof
    public void displayAccountDetails(BankAccount account) {

        if (account instanceof SavingsAccount savings) {
            System.out.println("Savings Account");
            System.out.println("Account Number : " + savings.getAccountNumber());
            System.out.println("Balance        : " + savings.getBalance());
            System.out.println("Interest Rate  : " + savings.getInterestRate());

        } else if (account instanceof CurrentAccount current) {
            System.out.println("Current Account");
            System.out.println("Account Number  : " + current.getAccountNumber());
            System.out.println("Balance         : " + current.getBalance());
            System.out.println("Overdraft Limit : " + current.getOverdraftLimit());

        } else if (account instanceof LoanAccount loan) {
            System.out.println("Loan Account");
            System.out.println("Account Number : " + loan.getAccountNumber());
            System.out.println("Balance        : " + loan.getBalance());
            System.out.println("Loan Amount    : " + loan.getLoanAmount());
            System.out.println("Interest Rate  : " + loan.getInterestRate());
        }
    }

    public String getTransactionCategory(String transactionType) {
        return switch (transactionType){
            case "DEPOSIT","INTREST" ->"CREDIT";
            case "WITHDRAWAL","LOAN_PAYMENT"->"Debit";
            case "TRANSFER" -> "TRANSFER";
            default ->"UNKNOWN";
        };
    }

    // Task 31
    public void validateAmount(double amount){
        if(amount<0){
            throw new InvalidTransactionException("Transaction amount cannot be negative"); //Task 34
        }
    }

    public double getMinimumBalance(
            BankAccount account) {
        if(account instanceof SavingsAccount){
            return 1000.00;
        }
        if(account instanceof CurrentAccount){
            return 5000.00;
        }
        return 0.0;
    }
    //deposit
    public double depositAmount(BankAccount account,double amount){
        validateAmount(amount);
        validateAccount(account);
        //account.setBalance(account.getBalance()+amount);
        double updatedBalance=deposit.execute(amount,account.getBalance());
        account.setBalance(updatedBalance);
        return updatedBalance;
    }

    //withdraw
    public double withdrawAmount(BankAccount account,double amount){
        validateAmount(amount);
        validateAccount(account);
        double minimumbalance=getMinimumBalance(account);

        double updatedBalance=withdraw.execute(amount,account.getBalance());

        if(minimumbalance>updatedBalance){
            throw new InsufficientBalanceException("Withdraw Failed, Minimum Balance required: "+minimumbalance);
        }
        account.setBalance(updatedBalance);
        return updatedBalance;
    }

    //calculateInterest
    public double calculateInterest(SavingsAccount account){
        double interestAmount=interest.execute(account.getInterestRate(),account.getBalance());
        account.setBalance(interestAmount);
        return interestAmount;
    }

    //transfer
    public void transferAmount(BankAccount sourceAccount,BankAccount targetAccount,double amount,List<Transaction> transactions){
        validateAmount(amount);
        validateAccount(targetAccount);

        if(sourceAccount==targetAccount){
            throw new IllegalArgumentException("Source and destination cant be same");
        }

        withdrawAmount(sourceAccount,amount);
        try{
            depositAmount(targetAccount,amount);
        }catch (RuntimeException e){
            depositAmount(sourceAccount,amount);
            throw e;
        }
        long transactionId=System.currentTimeMillis();

        addTransaction(
                transactions,
                transactionId,
                sourceAccount.getAccountNumber(),
                "Transfer",
                amount,
                "Transfer to account: "+targetAccount.getAccountNumber());

        addTransaction(
                transactions,
                transactionId+1,
                targetAccount.getAccountNumber(),
                "Transfer",
                amount,
                "Transfer from account: "+sourceAccount.getAccountNumber()
        );
    }

    //Check Balance
    public double checkBalance(BankAccount account){
        return account.getBalance();
    }

    // Task 32
    //Add transaction

    public void addTransaction(
            List<Transaction> transactions,
            long transactionId,
            long accountNumber,
            String transactionType,
            double amount,
            String description
    ){
        transactions.add(
                new Transaction(transactionId,accountNumber,transactionType,amount, LocalDateTime.now(),description));
    }

    //Task 33
    //All Transactions
    public List<Transaction> getAllTransactions(
            List<Transaction> transactions) {

        return List.copyOf(transactions);
    }

    //Deposit Transactions
    public List<Transaction> getDepositTransactions(List<Transaction> transactions) {
        return transactions.stream()
                .filter(transaction->transaction.getTransactionType().equalsIgnoreCase("Deposit"))
                .toList();
    }

    //Withdraw Transactions
    public List<Transaction> getWithdrawalTransactions(List<Transaction> transactions) {
        return transactions.stream()
                .filter(transaction->transaction.getTransactionType().equalsIgnoreCase("Withdrawal"))
                .collect(Collectors.toList());

    }

    //Transfer Transactions
    public List<Transaction> getTransferTransactions(List<Transaction> transactions) {
        return transactions.stream()
                .filter(transaction->transaction.getTransactionType().equalsIgnoreCase("Transfer"))
                .collect(Collectors.toList());
    }

    //Transaction above 50000
    public List<Transaction> getTransactionAboveCertainAmount(List<Transaction> transactions){
        return transactions.stream()
                .filter(transaction -> transaction.getAmount()>50000)
                .collect(Collectors.toList());
    }

    //Last 5 transactions
    public List<Transaction> getLastFewTransactions(List<Transaction> transactions){
        return transactions.stream()
                .sorted(Comparator.comparing(
                        Transaction::getTransactionDate
                ).reversed())
                .limit(5)
                .collect(Collectors.toList());
    }

    //Task 34
    private void validateAccount(BankAccount account) {

        if (account == null) {
            throw new InvalidAccountException(
                    "Account cannot be null"
            );
        }

        if (!account.getStatus().equalsIgnoreCase("ACTIVE")) {
            throw new InvalidAccountException(
                    "Account " + account.getAccountNumber()
                            + " is not active"
            );
        }
    }

    //Task 35
    // Add Customer
    public void addCustomer(
            List<Customer> customers,
            int customerId,
            String name,
            String email,
            String city,
            String phone,
            String customerType

    ){
        customers.add(new Customer(customerId,name,email,city,phone,customerType));
    }

    //Display All Customers
    public List<Customer> getAllCustomers(List<Customer> customers) {
        return List.copyOf(customers);
    }

    //DisplayCustomerById
    public Customer getCustomer(List<Customer> customers,int customerId){
        return customers.stream()
                .filter(customer -> customer.getCustomerId()==customerId)
                .findFirst()
                .orElseThrow(()->new CustomerNotFoundException("Customer not found with Id: "+customerId));
    }

    //Add bankaccount
    public void addAccount(List<BankAccount> accounts,BankAccount account){
        accounts.add(account);
    }

    //All Accounts
    public List<BankAccount> getAllAccounts(List<BankAccount> accounts) {
        return List.copyOf(accounts);
    }

    //find Account
    public BankAccount getAccount(List<BankAccount> accounts,long accountId){
        return accounts.stream()
                .filter(account -> account.getAccountNumber()==accountId)
                .findFirst()
                .orElseThrow(()->new InvalidAccountException("Account not found with Id: "+accountId));
    }





















}
