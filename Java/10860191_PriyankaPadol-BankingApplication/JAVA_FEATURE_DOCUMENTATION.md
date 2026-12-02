# Java 8 and Java 17 Feature Documentation
## Banking Application
 
## 1. Java 8 Features
 
### 1.1 Lambda Expressions
Used to implement banking operations such as deposit, withdrawal, and interest calculation.
 
### 1.2 Functional Interface
BankingOperation is a functional interface that defines the execute() method.
 
### 1.3 Predicate
Used to filter premium customers, customers by city, and customers based on customer ID.
 
### 1.4 Consumer
Used to display customer and account details.
 
### 1.5 Function
Used to transform customer information into customer names and other required values.
 
### 1.6 Supplier
Used to provide default values and generate sample information.
 
### 1.7 Stream API
Used for filtering, sorting, mapping, grouping, and analysing customer, account, and transaction data.
 
Operations demonstrated:
- filter()
- map()
- sorted()
- distinct()
- limit()
- skip()
- count()
- min()
- max()
- reduce()
- collect()
- flatMap()
- groupingBy()
- partitioningBy()
- summingDouble()
- averagingDouble()
- joining()
 
### 1.8 Optional
Used to avoid null-related problems.
 
Methods demonstrated:
- orElse()
- orElseGet()
- orElseThrow()
- ifPresent()
 
### 1.9 Method References
Used for static methods, instance methods, and constructors.
 
### 1.10 Date and Time API
LocalDate, LocalTime, LocalDateTime, and DateTimeFormatter are used for transaction dates and account statements.
 
## 2. Java 17 Features
 
### 2.1 Records
CustomerRecord, TransactionRecord, and AccountSummary are used to represent immutable data.
 
### 2.2 Sealed Classes
BankAccount is a sealed class that restricts its permitted subclasses.
 
- SavingsAccount
- CurrentAccount
- LoanAccount
 
### 2.3 Pattern Matching instanceof
Used to identify account types and perform type-specific operations.
 
### 2.4 Switch Expressions
Used to classify transactions.
 
| Transaction Type | Classification |
|---|---|
| DEPOSIT | CREDIT |
| INTEREST | CREDIT |
| WITHDRAW | DEBIT |
| LOAN_PAYMENT | DEBIT |
| TRANSFER | TRANSFER |
| Other | UNKNOWN |
 
### 2.5 Text Blocks
Used to generate readable:
- Account statements
- Customer JSON
- Account JSON
- Transaction JSON
 
## 3. Banking Application Business Features
 
- Customer management
- Account management
- Deposit and withdrawal
- Fund transfer
- Balance enquiry
- Transaction history
- Banking dashboard
- Customer analytics
- Account type reports
- Transaction reports
- High-value customer analysis
 
## 4. Exception Handling
 
Custom exceptions implemented:
 
- InsufficientBalanceException
- AccountNotFoundException
- InvalidTransactionException
- InvalidAccountException
- CustomerNotFoundException
 
These exceptions help handle invalid operations and banking errors.
 
## 5. Conclusion
 
The Banking Application demonstrates the practical use of Java 8 functional programming features and modern Java 17 language features in a real-world banking scenario.
has context menu