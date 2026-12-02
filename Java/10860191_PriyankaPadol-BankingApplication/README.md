# Banking Application
 
## 1. Project Overview
 
The Banking Application is a Java-based console application developed using Core Java, Java 8 features, Java 17 features, and Maven.
 
It supports customer management, bank account management, banking transactions, transaction history, and banking analytics.
 
## 2. Technologies Used
 
- Java 17
- Java 8 Stream API
- Maven
- Spring Tool Suite (STS)
- Collections Framework
- Functional Interfaces
- Lambda Expressions
- Java Records
- Sealed Classes
- Optional
- Date and Time API
 
## 3. Project Features
 
1. Add and display customers.
2. Search customers.
3. Create bank accounts.
4. Display bank accounts.
5. Deposit money.
6. Withdraw money.
7. Transfer money.
8. Check account balance.
9. View transaction history.
10. Generate banking analytics.
11. Generate customer reports.
12. Generate account type reports.
13. Generate transaction reports.
14. Generate account statements.
 
## 4. Java 8 Features Implemented
 
- Lambda Expressions
- Functional Interfaces
- Predicate
- Consumer
- Function
- Supplier
- Stream API
- filter()
- map()
- sorted()
- distinct()
- limit()
- skip()
- count()
- min() and max()
- reduce()
- collect()
- groupingBy()
- partitioningBy()
- Optional
- Method References
 
## 5. Java 17 Features Implemented
 
- Records
- Sealed Classes
- Pattern Matching instanceof
- Switch Expressions
- Text Blocks
 
## 6. Project Structure
 
src/main/java
    com.bank
        Main.java
 
    com.bank.model
        Customer.java
        BankAccount.java
        SavingsAccount.java
        CurrentAccount.java
        LoanAccount.java
        Transaction.java
 
    com.bank.record
        CustomerRecord.java
        TransactionRecord.java
        AccountSummary.java
 
    com.bank.service
        BankingService.java
        BankingReport.java
 
    com.bank.functional
        BankingOperation.java
 
    com.bank.exception
        InsufficientBalanceException.java
        AccountNotFoundException.java
        InvalidTransactionException.java
        InvalidAccountException.java
        CustomerNotFoundException.java
 
## 7. Prerequisites
 
- JDK 17
- Maven
- Spring Tool Suite or Eclipse IDE
 
## 8. How to Run
 
1. Import the project into STS.
2. Configure JDK 17.
3. Update the Maven project.
4. Open Main.java.
5. Right-click and select Run As → Java Application.
6. Use the console menu to perform banking operations.
 
## 9. Main Menu
 
1. Add Customer
2. Display All Customers
3. Search Customer
4. Add Bank Account
5. Display All Accounts
6. Deposit
7. Withdraw
8. Transfer
9. Check Balance
10. Transaction History
11. Banking Analytics
12. Customer Report
13. Account Type Report
14. Transaction Report
15. Generate Account Statement
16. Exit
 
## 10. Conclusion
 
This project demonstrates practical implementation of Java 8 and Java 17 features in a banking application. It combines object-oriented programming, functional programming, exception handling, collections, streams, records, sealed classes, and reporting.