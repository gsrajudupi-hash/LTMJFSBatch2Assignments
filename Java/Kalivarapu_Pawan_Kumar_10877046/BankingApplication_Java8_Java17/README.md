Banking Management System
Project Overview
The Banking Management System is a console-based Java application developed to demonstrate Core Java, Java 8, and Java 17 features in the Banking and Financial Services domain.

The application supports customer management, bank account management, deposits, withdrawals, money transfers, transaction history, banking analytics, reports, and account statement generation.

Technologies Used
Java 17 or above
Core Java
Java Stream API
Java Collections Framework
IntelliJ IDEA
Console-based user interface
No external libraries required
Project Structure
BankingApplication
│
├── README.md
│
└── src
├── Main.java
│
├── exception
│   ├── CustomerNotFoundException.java
│   ├── InsufficientBalanceException.java
│   ├── InvalidAccountException.java
│   └── InvalidTransactionException.java
│
├── functional
│   └── BankingOperation.java
│
├── model
│   ├── BankAccount.java
│   ├── SavingsAccount.java
│   ├── CurrentAccount.java
│   ├── LoanAccount.java
│   ├── Customer.java
│   └── Transaction.java
│
├── record
│   ├── CustomerRecord.java
│   └── TransactionRecord.java
│
├── service
│   └── BankingService.java
│
└── util
└── BankingReport.java
Main Classes
Customer
The Customer class stores:

Customer ID
Name
Email
City
Phone number
Customer type
Customer types include:

PREMIUM
REGULAR
BankAccount
BankAccount is a sealed abstract class containing common account information:

Account number
Customer ID
Account type
Balance
Account status
The following classes extend BankAccount:

SavingsAccount
CurrentAccount
LoanAccount
Transaction
The Transaction class stores:

Transaction ID
Account number
Transaction type
Amount
Transaction date and time
Description
Transaction types include:

DEPOSIT
WITHDRAWAL
TRANSFER
LOAN_PAYMENT
INTEREST
Account Types
Savings Account
A Savings Account contains an interest rate and requires a minimum balance of:

₹1,000
Current Account
A Current Account contains an overdraft limit and requires a minimum balance of:

₹5,000
Loan Account
A Loan Account contains:

Loan amount
Interest rate
Current loan balance

Application Features
The console application provides the following menu options:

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
    Banking Operations
    Deposit
    The deposit operation:

Finds the account using the account number.
Validates the account.
Validates the deposit amount.
Adds the amount to the current balance.
Returns the updated balance.
Withdrawal
The withdrawal operation:

Finds and validates the account.
Validates the withdrawal amount.
Checks the account's minimum balance rule.
Deducts the amount if the balance is sufficient.
Throws InsufficientBalanceException when the required minimum balance would be violated.
Money Transfer
The transfer operation:

Validates the source account.
Validates the target account.
Validates the transfer amount.
Debits the source account.
Credits the target account.
Creates transaction entries for the transfer.
Restores the source balance if the target deposit fails.
Interest Calculation
Interest is calculated using:

Interest = Balance × Interest Rate / 100
Java 8 Features Used
Lambda Expressions
Lambda expressions are used to implement banking operations:

BankingOperation deposit =
(amount, balance) -> balance + amount;

BankingOperation withdraw =
(amount, balance) -> balance - amount;

BankingOperation interest =
(rate, balance) -> balance * (rate / 100);
Custom Functional Interface
BankingOperation is a custom functional interface:

@FunctionalInterface
public interface BankingOperation {

    double execute(double amount, double balance);
}
Predicate
Predicate<Customer> is used to evaluate customer conditions, such as:

Premium customers
Customers from Bangalore
Customers from Mangalore
Customers with an ID greater than 105
Consumer
Consumer<Customer> is used to display customer information.

Function
Function<Customer, String> is used to obtain a customer's name from a Customer object.

Supplier
Supplier<Long> is used to generate account or transaction identifiers using the current timestamp.

Stream API
The Stream API is used for:

Filtering premium customers
Filtering customers by city
Filtering customers by name
Mapping customer objects to customer names
Sorting customers by name
Sorting customers by ID
Sorting by customer type and then name
Finding the account with the highest balance
Finding the account with the lowest balance
Calculating total account balance
Calculating average account balance
Counting premium customers
Grouping customers by city
Grouping accounts by type
Calculating total balances by account type
Identifying high-value customers
Analysing transactions
Retrieving the latest five transactions
Collectors
The application demonstrates:

Collectors.groupingBy()
Collectors.counting()
Collectors.summingDouble()
Collectors.toList()
Optional
Optional is used when searching for customers and accounts.

The project demonstrates:

ifPresent()
orElse()
orElseGet()
orElseThrow()
Using Optional avoids returning null for missing objects.

Method References
The application demonstrates:

Static method references
Instance method references
Constructor references
Examples:

System.out::println
Customer::getName
BankAccount::getBalance
ArrayList::new
Date and Time API
The application uses:

LocalDate
LocalTime
LocalDateTime
DateTimeFormatter
LocalDateTime is used to store transaction dates and times.

Java 17 Features Used
Records
The project contains:

CustomerRecord
TransactionRecord
Records automatically provide:

Constructor
Accessor methods
toString()
equals()
hashCode()
Records are immutable and do not provide setter methods.

Compact Constructor
TransactionRecord uses a compact constructor to validate:

The transaction amount must be positive.
The transaction type must not be null or blank.
Sealed Classes
BankAccount is a sealed abstract class.

Only the following classes are permitted to extend it:

SavingsAccount
CurrentAccount
LoanAccount
Pattern Matching for instanceof
Pattern matching is used to access account-specific information without explicit casting.

Example:

if (account instanceof SavingsAccount savings) {
System.out.println(savings.getInterestRate());
}
Switch Expressions
Switch expressions classify transactions:

DEPOSIT and INTEREST     → CREDIT
WITHDRAWAL and LOAN_PAYMENT → DEBIT
TRANSFER                 → TRANSFER
Other values             → UNKNOWN
Text Blocks
Text blocks are used for:

Console menu
Account statements
Banking analytics dashboard
JSON-style customer output
Stream Operations and Reports
Customer Report
The customer report includes:

Premium customers
Customers grouped by city
Customers sorted by name
Customers sorted by ID
Customers sorted by customer type and name
Account Type Report
The account type report includes:

Number of accounts by type
Total balance by account type
Highest account balance
Lowest account balance
Average account balance
Transaction Report
The transaction report includes:

Total deposit amount
Total withdrawal amount
Highest transaction
Average transaction amount
Transaction count by type
Transactions above ₹50,000
Latest five transactions
Banking Analytics Dashboard
The banking analytics dashboard contains:

Total customers
Total premium customers
Total accounts
Total account balance
Average account balance
Highest account balance
Total transactions
Total deposits
Total withdrawals
Accounts grouped by type
Customers grouped by city
Transactions grouped by category
Transaction History
The application maintains a mutable List<Transaction>.

The transaction history supports:

Displaying all transactions
Displaying deposit transactions
Displaying withdrawal transactions
Displaying transfer transactions
Displaying transactions above ₹50,000
Sorting transactions
Displaying the latest five transactions
New transfer transactions are added to the existing transaction list.

Exception Handling
The project contains four custom exceptions.

InvalidAccountException
Thrown when:

An account is null
An account does not exist
An account is inactive
InsufficientBalanceException
Thrown when a withdrawal or transfer violates the minimum balance requirement.

InvalidTransactionException
Thrown when:

The transaction amount is zero
The transaction amount is negative
Transaction data is invalid
CustomerNotFoundException
Thrown when a requested customer ID does not exist.

Sample Data
The application includes sample data for:

10 Customers
15 Bank Accounts
30 Transactions
The bank account data contains:

5 Savings Accounts
5 Current Accounts
5 Loan Accounts
The transaction data contains multiple transaction types and dates to support Stream API analysis.

Setup Instructions
Prerequisites
Install:

JDK 17 or above
IntelliJ IDEA Community or Ultimate Edition
IntelliJ IDEA Configuration
Open IntelliJ IDEA.
Select Open.
Select the BankingApplication project folder.
Open File → Project Structure.
Set the Project SDK to Java 17 or above.
Ensure the language level supports Java 17 features.
Apply the changes.
How to Run
Open Main.java.
Run the main() method.
The console menu will be displayed.
Enter a choice from 1 to 16.
Enter the requested details.
View the result in the console.
Select 16 to exit the application.
Sample Input and Output
Add a Customer
Input:

Enter your choice:
1

Enter Customer Id:
111

Enter Name:
Pawan

Enter Email:
pawan@gmail.com

Enter City:
Hyderabad

Enter Phone:
9876543220

Enter Customer Type:
PREMIUM
Output:

Customer added successfully.
Deposit Money
Input:

Enter your choice:
6

Enter Account Number:
100001

Enter Deposit Amount:
5000
Output:

Deposit successful. Updated Balance: 30000.0
Withdraw Money
Input:

Enter your choice:
7

Enter Account Number:
100001

Enter Withdraw Amount:
3000
Output:

Withdrawal successful. Updated Balance: 27000.0
Transfer Money
Input:

Enter your choice:
8

Enter Source Account Number:
100001

Enter Target Account Number:
100002

Enter Transfer Amount:
2000
Output:

Transfer successful.
Source Updated Balance: 25000.0
Target Updated Balance: 47000.0
Check Account Balance
Input:

Enter your choice:
9

Enter Account Number:
100001
Output:

Account Balance: 25000.0
Insufficient Balance
Input:

Enter Account Number:
100001

Enter Withdraw Amount:
25000
Output:

Withdrawal failed. Minimum balance required: 1000.0
Validation Rules
The application validates:

Customer existence
Account existence
Account status
Positive transaction amounts
Savings Account minimum balance of ₹1,000
Current Account minimum balance of ₹5,000
Source and target accounts must be different
Transaction type must not be null
Transaction Record amount must be positive
Limitations
This application stores information in memory using Java collections.

Data is not persisted after the application stops. A future version could use:

MySQL or PostgreSQL
JDBC
Spring Boot
JPA/Hibernate
REST APIs
Monetary values currently use double for assignment simplicity. In a production banking application, BigDecimal should be used for precise financial calculations.

Future Enhancements
Possible enhancements include:

Database integration
Customer authentication
Account-number auto-generation
Transaction-number sequence generation
Password encryption
Transaction rollback support
REST API development
Spring Boot implementation
Unit testing with JUnit 5
Logging with SLF4J and Logback
Account statement export to PDF
Multi-currency support

Author
K Pawan Kumar

Assignment
BFS Java 8 and Java 17 Practical Assignment