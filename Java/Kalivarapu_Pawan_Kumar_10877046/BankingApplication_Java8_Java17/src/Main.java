import model.*;
import record.CustomerRecord;
import record.TransactionRecord;
import service.BankingService;
import util.BankingReport;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

/**
 * Author  : Pawan Kumar
 * Date    : 23-11-2026
 * Time    : 21:25
 * Project : Default (Template) Project
 *
 */


public class Main {
    public static void main(String[] args) {

        Customer c1 = new Customer(
                101, "Rahul", "rahul@gmail.com",
                "Bangalore", "9876543210", "PREMIUM");

        Customer c2 = new Customer(
                102, "Priya", "priya@gmail.com",
                "Mangalore", "9876543211", "REGULAR");

        Customer c3 = new Customer(
                103, "Arun", "arun@gmail.com",
                "Mysore", "9876543212", "PREMIUM");

        Customer c4 = new Customer(
                104, "Sneha", "sneha@gmail.com",
                "Udupi", "9876543213", "REGULAR");

        Customer c5 = new Customer(
                105, "Kiran", "kiran@gmail.com",
                "Bangalore", "9876543214", "PREMIUM");

        Customer c6 = new Customer(
                106,
                "Anjali",
                "anjali@gmail.com",
                "Bangalore",
                "9876543215",
                "REGULAR"
        );

        Customer c7 = new Customer(
                107,
                "Vijay",
                "vijay@gmail.com",
                "Mangalore",
                "9876543216",
                "PREMIUM"
        );

        Customer c8 = new Customer(
                108,
                "Meena",
                "meena@gmail.com",
                "Mysore",
                "9876543217",
                "REGULAR"
        );

        Customer c9 = new Customer(
                109,
                "Rohit",
                "rohit@gmail.com",
                "Udupi",
                "9876543218",
                "PREMIUM"
        );

        Customer c10 = new Customer(
                110,
                "Kavya",
                "kavya@gmail.com",
                "Bangalore",
                "9876543219",
                "REGULAR"
        );

        List<Customer> customers= Arrays.asList(c1,c2,c3,c4,c5,c6,c7,c8,c9,c10);

        // --------------------- 15 Bank Accounts ---------------------

// Savings Accounts
        BankAccount a1 = new SavingsAccount(
                100001L, 101, "SAVINGS", 25000.00, "ACTIVE", 4.5);

        BankAccount a2 = new SavingsAccount(
                100002L, 102, "SAVINGS", 45000.00, "ACTIVE", 4.0);

        BankAccount a3 = new SavingsAccount(
                100003L, 103, "SAVINGS", 15000.00, "ACTIVE", 4.5);

        BankAccount a4 = new SavingsAccount(
                100004L, 104, "SAVINGS", 60000.00, "ACTIVE", 4.2);

        BankAccount a5 = new SavingsAccount(
                100005L, 105, "SAVINGS", 35000.00, "INACTIVE", 4.0);


// Current Accounts
        BankAccount a6 = new CurrentAccount(
                200001L, 106, "CURRENT", 80000.00, "ACTIVE", 20000.00);

        BankAccount a7 = new CurrentAccount(
                200002L, 107, "CURRENT", 120000.00, "ACTIVE", 50000.00);

        BankAccount a8 = new CurrentAccount(
                200003L, 108, "CURRENT", 55000.00, "ACTIVE", 15000.00);

        BankAccount a9 = new CurrentAccount(
                200004L, 109, "CURRENT", 95000.00, "ACTIVE", 30000.00);

        BankAccount a10 = new CurrentAccount(
                200005L, 110, "CURRENT", 70000.00, "INACTIVE", 25000.00);


// Loan Accounts
        BankAccount a11 = new LoanAccount(
                300001L, 101, "LOAN", 200000.00, "ACTIVE",
                500000.00, 8.5);

        BankAccount a12 = new LoanAccount(
                300002L, 103, "LOAN", 150000.00, "ACTIVE",
                300000.00, 9.0);

        BankAccount a13 = new LoanAccount(
                300003L, 105, "LOAN", 250000.00, "ACTIVE",
                600000.00, 8.0);

        BankAccount a14 = new LoanAccount(
                300004L, 107, "LOAN", 180000.00, "ACTIVE",
                400000.00, 8.75);

        BankAccount a15 = new LoanAccount(
                300005L, 109, "LOAN", 100000.00, "ACTIVE",
                250000.00, 9.5);

        List<BankAccount> bankAccounts=Arrays.asList(a1,a2,a3,a4,a5,a6,a7,a8,a9,a10,a11,a12,a13,a14,a15);

        // --------------------- 30 Transactions ---------------------

        Transaction t1 = new Transaction(1L, 100001L, "DEPOSIT", 10000,
                LocalDateTime.of(2026, 11, 1, 10, 30), "Salary deposit");

        Transaction t2 = new Transaction(2L, 100001L, "WITHDRAWAL", 2000,
                LocalDateTime.of(2026, 11, 2, 12, 15), "ATM withdrawal");

        Transaction t3 = new Transaction(3L, 100002L, "DEPOSIT", 15000,
                LocalDateTime.of(2026, 11, 3, 9, 45), "Cash deposit");

        Transaction t4 = new Transaction(4L, 100002L, "WITHDRAWAL", 5000,
                LocalDateTime.of(2026, 11, 4, 14, 20), "Personal expense");

        Transaction t5 = new Transaction(5L, 100003L, "DEPOSIT", 8000,
                LocalDateTime.of(2026, 11, 5, 11, 0), "Account deposit");

        Transaction t6 = new Transaction(6L, 100003L, "WITHDRAWAL", 1500,
                LocalDateTime.of(2026, 11, 6, 16, 30), "ATM withdrawal");

        Transaction t7 = new Transaction(7L, 100004L, "DEPOSIT", 20000,
                LocalDateTime.of(2026, 11, 7, 10, 10), "Salary deposit");

        Transaction t8 = new Transaction(8L, 100004L, "WITHDRAWAL", 4000,
                LocalDateTime.of(2026, 11, 8, 13, 45), "Shopping");

        Transaction t9 = new Transaction(9L, 100005L, "DEPOSIT", 12000,
                LocalDateTime.of(2026, 11, 9, 9, 30), "Cash deposit");

        Transaction t10 = new Transaction(10L, 100005L, "WITHDRAWAL", 3000,
                LocalDateTime.of(2026, 11, 10, 17, 0), "ATM withdrawal");

        Transaction t11 = new Transaction(11L, 200001L, "DEPOSIT", 30000,
                LocalDateTime.of(2026, 11, 11, 10, 0), "Business deposit");

        Transaction t12 = new Transaction(12L, 200001L, "WITHDRAWAL", 7500,
                LocalDateTime.of(2026, 11, 12, 15, 15), "Vendor payment");

        Transaction t13 = new Transaction(13L, 200002L, "DEPOSIT", 50000,
                LocalDateTime.of(2026, 11, 13, 11, 30), "Business income");

        Transaction t14 = new Transaction(14L, 200002L, "WITHDRAWAL", 10000,
                LocalDateTime.of(2026, 11, 14, 14, 0), "Office expense");

        Transaction t15 = new Transaction(15L, 200003L, "DEPOSIT", 25000,
                LocalDateTime.of(2026, 11, 15, 9, 0), "Client payment");

        Transaction t16 = new Transaction(16L, 200003L, "WITHDRAWAL", 6000,
                LocalDateTime.of(2026, 11, 16, 13, 30), "Supplier payment");

        Transaction t17 = new Transaction(17L, 200004L, "DEPOSIT", 40000,
                LocalDateTime.of(2026, 11, 17, 10, 45), "Business deposit");

        Transaction t18 = new Transaction(18L, 200004L, "WITHDRAWAL", 8500,
                LocalDateTime.of(2026, 11, 18, 16, 0), "Business expense");

        Transaction t19 = new Transaction(19L, 200005L, "DEPOSIT", 35000,
                LocalDateTime.of(2026, 11, 19, 11, 15), "Client transfer");

        Transaction t20 = new Transaction(20L, 200005L, "WITHDRAWAL", 5000,
                LocalDateTime.of(2026, 11, 20, 17, 30), "Utility payment");

        Transaction t21 = new Transaction(21L, 300001L, "LOAN_PAYMENT", 15000,
                LocalDateTime.of(2026, 11, 21, 10, 0), "Loan installment");

        Transaction t22 = new Transaction(22L, 300001L, "LOAN_PAYMENT", 15000,
                LocalDateTime.of(2026, 11, 22, 10, 30), "Loan installment");

        Transaction t23 = new Transaction(23L, 300002L, "LOAN_PAYMENT", 12000,
                LocalDateTime.of(2026, 11, 22, 12, 0), "Loan repayment");

        Transaction t24 = new Transaction(24L, 300002L, "LOAN_PAYMENT", 12000,
                LocalDateTime.of(2026, 11, 23, 9, 30), "Loan repayment");

        Transaction t25 = new Transaction(25L, 300003L, "LOAN_PAYMENT", 18000,
                LocalDateTime.of(2026, 11, 23, 11, 0), "Loan installment");

        Transaction t26 = new Transaction(26L, 300003L, "LOAN_PAYMENT", 18000,
                LocalDateTime.of(2026, 10, 25, 14, 30), "Previous month installment");

        Transaction t27 = new Transaction(27L, 300004L, "LOAN_PAYMENT", 14000,
                LocalDateTime.of(2026, 10, 28, 10, 15), "Previous month repayment");

        Transaction t28 = new Transaction(28L, 300004L, "LOAN_PAYMENT", 14000,
                LocalDateTime.of(2026, 9, 20, 16, 0), "Loan installment");

        Transaction t29 = new Transaction(29L, 300005L, "LOAN_PAYMENT", 10000,
                LocalDateTime.of(2026, 9, 25, 13, 0), "Loan repayment");

        Transaction t30 = new Transaction(30L, 300005L, "LOAN_PAYMENT", 10000,
                LocalDateTime.of(2026, 8, 15, 15, 45), "Loan installment");

        List<Transaction> transactions = new ArrayList<>(
                List.of(
                        t1, t2, t3, t4, t5,
                        t6, t7, t8, t9, t10,
                        t11, t12, t13, t14, t15,
                        t16, t17, t18, t19, t20,
                        t21, t22, t23, t24, t25,
                        t26, t27, t28, t29, t30
                )
        );


        BankingService bankingService = new BankingService();

        List<Customer> premiumCustomers =
                bankingService.getPremiumCustomers(customers);

        System.out.println("------------------------ TASK 7 ----------------------------");

        System.out.println("------------------------------------------------------");
        System.out.println("Premium customers list:");
        premiumCustomers.forEach(System.out::println);

        System.out.println("------------------------------------------------------");

        System.out.println("Bangalore list:");
        List<Customer> banagloreCustomers =
                bankingService.getBengaloreCustomers(customers);
        banagloreCustomers.forEach(System.out::println);

        System.out.println("------------------------------------------------------");

        System.out.println("Customers, whose name starts with A:");

        List<Customer> getCustomers =
                bankingService.getCustomerNameStartsWithA(customers);
        getCustomers.forEach(System.out::println);

        System.out.println("------------------------------------------------------");
        System.out.println("Customers, whose Id is greater than 105:");

        List<Customer> getCustomers1 =
                bankingService.getCustomerById(customers);
        getCustomers1.forEach(System.out::println);

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 8 ----------------------");
        System.out.println("------------------------------------------------------");
        System.out.println("Customers Names:");
        List<String> CustomerNames =
                bankingService.getCustomerNames(customers);
        CustomerNames.forEach(System.out::println);

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 9 ----------------------");
        System.out.println("------------------------------------------------------");

        System.out.println("Sorting by Customers Names:");
        List<Customer> sortByName =
                bankingService.sortByCustomerName(customers);
        getCustomers1.forEach(System.out::println);
        System.out.println("------------------------------------------------------");

        System.out.println("Sorting by Customers ID:");
        List<Customer> sortByCustomerId =
                bankingService.sortByCustomerId(customers);
        getCustomers1.forEach(System.out::println);
        System.out.println("------------------------------------------------------");

        System.out.println("Sorting by Customers Type:");
        List<Customer> sortByCustomerType =
                bankingService.sortByCustomerType(customers);
        getCustomers1.forEach(System.out::println);

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 10 ---------------------");
        System.out.println("------------------------------------------------------");

        System.out.println("Highest Balance account:");
        Optional<BankAccount> getHighestBalanceAccount =
                bankingService.getHighestBalanceAccount(bankAccounts);
        getHighestBalanceAccount.ifPresent(System.out::println);

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 11 ---------------------");
        System.out.println("------------------------------------------------------");

        System.out.println("Lowest Balance account:");
        Optional<BankAccount> getLowestBalanceAccount =
                bankingService.getLowestBalanceAccount(bankAccounts);
        getLowestBalanceAccount.ifPresent(System.out::println);


        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 12 ---------------------");
        System.out.println("------------------------------------------------------");

        double totalBalance = bankingService.getTotalBalance(bankAccounts);
        System.out.println("Total balance using map and reduce:"+totalBalance);

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 13 ---------------------");
        System.out.println("------------------------------------------------------");

        double averageBalance = bankingService.getAverageBalance(bankAccounts);
        System.out.println("Avergae account balance:"+averageBalance);

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 14 ---------------------");
        System.out.println("------------------------------------------------------");

        long totalPremiumCustomers = bankingService.getTotalPremiumCustomers(customers);
        System.out.println("Total Premium Customers:"+totalPremiumCustomers);

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 15 ---------------------");
        System.out.println("------------------------------------------------------");

        System.out.println("Group By Cities:");
        Map<String,List<Customer>> groupByCity =
                bankingService.getCustomersByCity(customers);
        groupByCity.forEach((city, customerList) -> {
            System.out.println("City: " + city);
            customerList.forEach(System.out::println);
        });

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 16 ---------------------");
        System.out.println("------------------------------------------------------");

        System.out.println("Group By AccountTypes:");
        Map<String,Long> groupByAccountType =
                bankingService.getAccountTypeWithCount(bankAccounts);
        groupByAccountType.forEach((accountType, count) -> {
            System.out.println(accountType + ": " + count);

        });

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 17 ---------------------");
        System.out.println("------------------------------------------------------");

        System.out.println("Group By AccountTypes with Balance:");
        Map<String,Double> groupByAccountTypeWithBalance =
                bankingService.getAccountTypeWithBalance(bankAccounts);
        groupByAccountTypeWithBalance.forEach((accountType, balance) -> {
            System.out.println(accountType + ": " + balance);

        });


        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 18 ---------------------");
        System.out.println("------------------------------------------------------");

        System.out.println("High Value Customers::");
        List<Customer> highValueCustomers =
                bankingService.getHighValueCustomers(
                        customers,
                        bankAccounts
                );

        highValueCustomers.forEach(System.out::println);

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 19 ---------------------");
        System.out.println("------------------------------------------------------");

        // Total deposits
        double totalDeposits =
                bankingService.getTotalDeposits(transactions);

        System.out.println("Total deposits: " + totalDeposits);
        System.out.println("------------------------------------------------------");


        // Highest transaction
        System.out.println("\nHighest transaction:");

        bankingService.getHighestTransaction(transactions)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("No transactions found")
                );
        System.out.println("------------------------------------------------------");



        // Count by transaction type
        System.out.println("\nTransaction count by type:");

        Map<String, Long> transactionCountByType =
                bankingService.getTransactionCountByType(transactions);

        transactionCountByType.forEach(
                (type, count) ->
                        System.out.println(type + " : " + count)
        );
        System.out.println("------------------------------------------------------");



        // Average transaction amount
        double averageTransactionAmount =
                bankingService.getAverageTransactionAmount(transactions);

        System.out.println(
                "\nAverage transaction amount: "
                        + averageTransactionAmount
        );
        System.out.println("------------------------------------------------------");



        // Transactions above 50,000
        System.out.println("\nTransactions above 50,000:");

        List<Transaction> transactionsAbove50000 =
                bankingService.getTransactionsAbove50000(transactions);

        if (transactionsAbove50000.isEmpty()) {
            System.out.println("No transactions found above 50,000");
        } else {
            transactionsAbove50000.forEach(System.out::println);
        }
        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 20 ---------------------");
        System.out.println("------------------------------------------------------");

        System.out.println("Find Customer By Id using Optional class:");

        Optional<Customer> getCustomerById=bankingService.getCustomerById(customers,999);

        getCustomerById.ifPresent(System.out::println);
        System.out.println(getCustomerById.orElse(null));
        //getCustomerById.orElseThrow(()->new RuntimeException("Customer Not Found"));


        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 21 ---------------------");
        System.out.println("------------------------------------------------------");

        System.out.println("Method Refernce Example:");
        customers.forEach(System.out::println);


        // Task 22 - Java Date & Time API

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 22 ---------------------");
        System.out.println("------------------------------------------------------");

        LocalDate currentDate = LocalDate.now();
        LocalTime currentTime = LocalTime.now();
        LocalDateTime currentDateTime = LocalDateTime.now();

        System.out.println("Current Date : " + currentDate);
        System.out.println("Current Time : " + currentTime);
        System.out.println("Current Date Time : " + currentDateTime);

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 23 ---------------------");
        System.out.println("------------------------------------------------------");

        //constructor
        CustomerRecord customerRecord=new CustomerRecord(101,"Pawan","Hyderabad","Premium");
        CustomerRecord customerRecord1=new CustomerRecord(102,"Ramesh","Hyderabad","Premium");

        //accessors
        System.out.println("Customer id "+customerRecord.customerId());
        System.out.println("Customer name "+customerRecord.name());

        //equals
        System.out.println("Equals: "+customerRecord.equals(customerRecord1));

        //hashcode
        System.out.println("HashCode "+customerRecord.hashCode());

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 24 ---------------------");
        System.out.println("------------------------------------------------------");

        TransactionRecord transactionRecord=new TransactionRecord(101,1011,"Loan",245.00);
        System.out.println("Transaction id "+transactionRecord.transactionId());


        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 26 ---------------------");
        System.out.println("------------------------------------------------------");

       bankAccounts.forEach(bankingService::displayAccountDetails);

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 27 ---------------------");
        System.out.println("------------------------------------------------------");


        System.out.println("Pattern Matching :");
        String transactionCategory=bankingService.getTransactionCategory(t14.getTransactionType());
        System.out.println("Transaction Category of t14: "+transactionCategory);

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 28 ---------------------");
        System.out.println("------------------------------------------------------");


        System.out.println("Text Block :");
        BankingReport bankingReport=new BankingReport();
        String statement=bankingReport.generateAccountStatement(a5, c2.getName());

        System.out.println("Block Statement : \n"+statement);

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 29 ---------------------");
        System.out.println("------------------------------------------------------");


        System.out.println("Json Block :");
        String jsonStatement=bankingReport.generateCustomerJson(c2);

        System.out.println("JSON Statement : \n"+jsonStatement);

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 30 ---------------------");
        System.out.println("------------------------------------------------------");


        System.out.println("Banking Analytics Dashboard :");

        String bankingDashboard=bankingReport.generateBankingReport(bankAccounts,customers,transactions,bankingService);
        System.out.println("Banking Dashboard : \n"+bankingDashboard);


        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 31 ---------------------");
        System.out.println("------------------------------------------------------");

        double amount=3000;
        System.out.println("Deposit amount :"+amount);
        double updatedDepositAmount=bankingService.depositAmount(a6,amount);
        System.out.println("Updated balance for account "+a6.getAccountNumber()+" : "+updatedDepositAmount);
        System.out.println("------------------------------------------------------");

        double withdrawAmount=4000;
        System.out.println("Withdraw amount :"+withdrawAmount);
        double updatedWithdrawAmount=bankingService.withdrawAmount(a6,withdrawAmount);
        System.out.println("Updated balance for account "+a6.getAccountNumber()+" : "+updatedWithdrawAmount);
        System.out.println("------------------------------------------------------");

        System.out.println("Transfer Amount: "+a6.getAccountNumber()+" to "+a7.getAccountNumber()+" for amount: "+amount);
        bankingService.transferAmount(a6,a7,amount,transactions);
        System.out.println("Updated balance for account "+a6.getAccountNumber()+" is "+a6.getBalance()+" and for "+a7.getAccountNumber()+" is "+a7.getBalance());

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 32 ---------------------");
        System.out.println("------------------------------------------------------");

        System.out.println("List of transactions :"+transactions);

        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 33 ---------------------");
        System.out.println("------------------------------------------------------");

        System.out.println("All transactions :");
        List<Transaction> allTransactions=bankingService.getAllTransactions(transactions);
        allTransactions.forEach(System.out::println);
        System.out.println("------------------------------------------------------");



        System.out.println("Deposited transactions :");
        List<Transaction> depositTransactions=bankingService.getDepositTransactions(transactions);
        depositTransactions.forEach(System.out::println);
        System.out.println("------------------------------------------------------");

        System.out.println("Withdrawal transactions :");
        List<Transaction> withdrawalTransactions=bankingService.getWithdrawalTransactions(transactions);
        withdrawalTransactions.forEach(System.out::println);
        System.out.println("----------------------------------------------------");

        System.out.println("Transfer transactions :");
        List<Transaction> transferTransactions=bankingService.getTransferTransactions(transactions);
        transferTransactions.forEach(System.out::println);
        System.out.println("----------------------------------------------------");

        System.out.println("Transactions above 50000 :");
        List<Transaction> transactions1=bankingService.getTransactionsAbove50000(transactions);
        transactions1.forEach(System.out::println);
        System.out.println("--------------------------------------------------");

        System.out.println(" Last 5 Transactions :");
        List<Transaction> transactions2=bankingService.getLastFewTransactions(transactions);
        transactions2.forEach(System.out::println);
        System.out.println("-------------------------------------------------");


        System.out.println("------------------------------------------------------");
        System.out.println("------------------------ TASK 35 ---------------------");
        System.out.println("------------------------------------------------------");

        Scanner sc=new Scanner(System.in);

        boolean running=true;

        while(running) {
            System.out.println(
                    """
                            ===========================================     
                            Console-Based Banking Application
                            ===========================================
                            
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
                            
                                    Enter your choice:      
                            
                            """
            );

            //System.out.println("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {

                    System.out.println("Enter Customer Details");
                    System.out.println("Enter Customer Id:");
                    int customerId = sc.nextInt();
                    System.out.println("Enter Name:");
                    String name = sc.next();
                    System.out.println("Enter Email:");
                    String email = sc.next();
                    System.out.println("Enter City:");
                    String city = sc.next();
                    System.out.println("Enter Phone:");
                    String phone = sc.next();
                    System.out.println("Enter CustomerType:");
                    String customerType = sc.next();

                    bankingService.addCustomer(customers, customerId, name, email, city, phone, customerType);
                }

                case 2 -> {

                    System.out.println("All Customer Details");
                    List<Customer> customerList = bankingService.getAllCustomers(customers);
                    customerList.forEach(System.out::println);

                }

                case 3 -> {
                    System.out.println("Enter Customer Id: ");
                    int customerId = sc.nextInt();
                    Customer customer = bankingService.getCustomer(customers, customerId);
                    System.out.println(customer);
                }

                case 4 -> {
                    System.out.println("""
                            Select Account Type:
                            1.Saving Account
                            2.Current Account
                            3.Loan Account
                            Enter your choice: """);

                    int choice1 = sc.nextInt();

                    System.out.println("Enter Account Number:");
                    long accountNumber = sc.nextLong();
                    System.out.println("Enter Customer Id:");
                    int customerId = sc.nextInt();
                    System.out.println("Enter Intial Balance:");
                    double initialBalance = sc.nextDouble();

                    BankAccount account = null;

                    switch (choice1) {
                        case 1 -> {
                            System.out.println("Enter Intrest rate:");
                            double rate = sc.nextDouble();

                            account = new SavingsAccount(accountNumber, customerId, "SAVINGS", initialBalance, "ACTIVE", rate);
                        }

                        case 2 -> {
                            System.out.println("Enter Overdraft limit:");
                            double overdraftLimit = sc.nextDouble();

                            account = new CurrentAccount(accountNumber, customerId, "CURRENT", initialBalance, "ACTIVE", overdraftLimit);

                        }

                        case 3 -> {
                            System.out.println("Enter Loan Amount:");
                            double loanAmount = sc.nextDouble();

                            System.out.println("Enter Interest Rate:");
                            double interestRate = sc.nextDouble();

                            account = new LoanAccount(accountNumber, customerId, "LOAN", initialBalance, "ACTIVE", loanAmount, interestRate);
                        }
                        default -> System.out.println("Invalid choice");
                    }

                    if (account != null) {
                        bankingService.addAccount(bankAccounts, account);
                        System.out.println("Account Created Successfully");
                    }

                }

                case 5 -> {
                    System.out.println("All Bank Accounts Details");
                    List<BankAccount> bankAccountList = bankingService.getAllAccounts(bankAccounts);
                    bankAccountList.forEach(System.out::println);
                }

                case 6 -> {

                    System.out.println("Enter Account Number:");
                    long accountNumber = sc.nextLong();
                    System.out.println("Enter Deposit Amount:");
                    double depositAmount = sc.nextDouble();

                    BankAccount account = bankingService.getAccount(bankAccounts, accountNumber);

                    double updatedBalance = bankingService.depositAmount(account, depositAmount);

                    System.out.println("Deposit Successfully, updated Balance: " + updatedBalance);
                }

                case 7 -> {
                    System.out.println("Enter Account Number:");
                    long accountNumber = sc.nextLong();
                    System.out.println("Enter Withdraw Amount:");
                    double withdrawAmount1 = sc.nextDouble();

                    BankAccount account = bankingService.getAccount(bankAccounts, accountNumber);

                    double updatedBalance = bankingService.withdrawAmount(account, withdrawAmount1);
                    System.out.println("Withdraw Successfully, updated Balance: " + updatedBalance);
                }

                case 8 -> {
                    System.out.println("Enter Source Account Number:");
                    long sourceAccountNumber = sc.nextLong();

                    System.out.println("Enter Target Account Number:");
                    long targetAccountNumber = sc.nextLong();

                    System.out.println("Enter Transfer Amount:");
                    double transferAmount1 = sc.nextDouble();

                    BankAccount sourceAccount = bankingService.getAccount(bankAccounts, sourceAccountNumber);
                    BankAccount targetAccount = bankingService.getAccount(bankAccounts, targetAccountNumber);

                    bankingService.transferAmount(sourceAccount, targetAccount, transferAmount1, transactions);

                    System.out.println("Transfer Successfully, Source updated Balance: " + sourceAccount.getBalance() + " target updated Balance: " + targetAccount.getBalance());
                }

                case 9 -> {
                    System.out.println("Enter your Account Number to check Balance: ");
                    long accountNumber = sc.nextLong();

                    BankAccount account = bankingService.getAccount(bankAccounts, accountNumber);

                    System.out.println("Account Balance: " + account.getBalance());
                }

                case 10 -> {
                    System.out.println("Transaction History: ");
                    List<Transaction> transactions3 = bankingService.getAllTransactions(transactions);
                    transactions3.forEach(System.out::println);
                }

                case 11 -> {
                    String BankingAnalytics = bankingReport.generateBankingReport(bankAccounts, customers, transactions, bankingService);
                    System.out.println("Banking Analytics: \n" + BankingAnalytics);
                }

                case 12 -> {
                    System.out.println("Premium Customers:");
                    bankingService.getPremiumCustomers(customers)
                            .forEach(System.out::println);

                    System.out.println("\nCustomers by City:");
                    bankingService.getCustomersByCity(customers)
                            .forEach((city, list) ->
                                    System.out.println(
                                            city + " : " + list.size()
                                    )
                            );

                }

                case 13 -> {
                    System.out.println("Account Count by Type:");
                    bankingService.getAccountTypeWithCount(bankAccounts)
                            .forEach((type, count) ->
                                    System.out.println(
                                            type + " : " + count
                                    )
                            );

                    System.out.println("\nBalance by Account Type:");
                    bankingService.getAccountTypeWithBalance(bankAccounts)
                            .forEach((type, balance) ->
                                    System.out.println(
                                            type + " : " + balance
                                    )
                            );
                }

                case 14 -> {

                    System.out.println("========== TRANSACTION REPORT ==========");

                    System.out.println(
                            "Total Deposits: "
                                    + bankingService.getTotalDeposits(transactions)
                    );

                    System.out.println(
                            "Average Transaction Amount: "
                                    + bankingService.getAverageTransactionAmount(transactions)
                    );

                    System.out.println("\nTransaction Count By Type:");

                    bankingService.getTransactionCountByType(transactions)
                            .forEach((type, count) ->
                                    System.out.println(type + " : " + count)
                            );

                    System.out.println("\nHighest Transaction:");

                    bankingService.getHighestTransaction(transactions)
                            .ifPresent(System.out::println);

                    System.out.println("\nTransactions Above 50,000:");

                    bankingService.getTransactionsAbove50000(transactions)
                            .forEach(System.out::println);

                    System.out.println("\nLatest 5 Transactions:");

                    bankingService.getLastFewTransactions(transactions)
                            .forEach(System.out::println);
                }

                case 15 -> {
                    System.out.println("Enter Account Number: ");
                    long accountNumber = sc.nextLong();
                    BankAccount account = bankingService.getAccount(bankAccounts, accountNumber);

                    String accountStatement = bankingReport.generateAccountStatement(account, "Pawan");

                    System.out.println("Account Statement: \n" + accountStatement);
                }
                case 16 -> {
                    running = false;
                    System.out.println("Thank you for using Banking Report");

                }

                default -> System.out.println("Invalid choice");
            }
        }
    }
}