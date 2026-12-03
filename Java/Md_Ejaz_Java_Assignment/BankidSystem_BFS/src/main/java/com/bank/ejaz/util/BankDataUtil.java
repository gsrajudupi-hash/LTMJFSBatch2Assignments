package com.bank.ejaz.util;

import com.bank.ejaz.model.*;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

public class BankDataUtil {

    public static List<Customer> createCustomers() {

        List<Customer> customers = new ArrayList<>();

        customers.add(new Customer(
                101, "Rahul Sharma", "rahul@gmail.com",
                "Bangalore", "9876543210", "PREMIUM"));

        customers.add(new Customer(
                102, "Priya Singh", "priya@gmail.com",
                "Hyderabad", "9876543211", "REGULAR"));

        customers.add(new Customer(
                103, "Amit Kumar", "amit@gmail.com",
                "Pune", "9876543212", "PREMIUM"));

        customers.add(new Customer(
                104, "Sneha Reddy", "sneha@gmail.com",
                "Hyderabad", "9876543213", "PREMIUM"));

        customers.add(new Customer(
                105, "Arjun Mehta", "arjun@gmail.com",
                "Mumbai", "9876543214", "REGULAR"));

        customers.add(new Customer(
                106, "Neha Gupta", "neha@gmail.com",
                "Delhi", "9876543215", "PREMIUM"));

        customers.add(new Customer(
                107, "Rohan Das", "rohan@gmail.com",
                "Kolkata", "9876543216", "REGULAR"));

        customers.add(new Customer(
                108, "Anjali Rao", "anjali@gmail.com",
                "Bangalore", "9876543217", "PREMIUM"));

        customers.add(new Customer(
                109, "Vikram Patel", "vikram@gmail.com",
                "Ahmedabad", "9876543218", "REGULAR"));

        customers.add(new Customer(
                110, "Kavya Nair", "kavya@gmail.com",
                "Kochi", "9876543219", "PREMIUM"));

        return customers;
    }

    public static List<BankAccount> createAccounts(
            List<Customer> customers) {

        List<BankAccount> accounts = new ArrayList<>();

        accounts.add(new SavingsAccount(
                100001L, customers.get(0),
                50000, "SAVINGS", 4.5));

        accounts.add(new CurrentAccount(
                100002L, customers.get(1),
                75000, "CURRENT", 20000));

        accounts.add(new SavingsAccount(
                100003L, customers.get(2),
                120000, "SAVINGS", 4.8));

        accounts.add(new CurrentAccount(
                100004L, customers.get(3),
                90000, "CURRENT", 25000));

        accounts.add(new LoanAccount(
                100005L, customers.get(4),
                200000, "LOAN",
                500000, 8.5));

        accounts.add(new SavingsAccount(
                100006L, customers.get(5),
                45000, "SAVINGS", 4.2));

        accounts.add(new CurrentAccount(
                100007L, customers.get(6),
                85000, "CURRENT", 15000));

        accounts.add(new SavingsAccount(
                100008L, customers.get(7),
                150000, "SAVINGS", 5.0));

        accounts.add(new LoanAccount(
                100009L, customers.get(8),
                300000, "LOAN",
                750000, 9.0));

        accounts.add(new SavingsAccount(
                100010L, customers.get(9),
                65000, "SAVINGS", 4.6));

        // Customers can have more than one account

        accounts.add(new CurrentAccount(
                100011L, customers.get(0),
                40000, "CURRENT", 10000));

        accounts.add(new SavingsAccount(
                100012L, customers.get(1),
                35000, "SAVINGS", 4.4));

        accounts.add(new CurrentAccount(
                100013L, customers.get(2),
                95000, "CURRENT", 30000));

        accounts.add(new SavingsAccount(
                100014L, customers.get(3),
                55000, "SAVINGS", 4.7));

        accounts.add(new LoanAccount(
                100015L, customers.get(5),
                175000, "LOAN",
                400000, 8.2));
        return accounts;
    }

    public static List<Transaction> createTransactions() {

        List<Transaction> transactions = new ArrayList<>();

        LocalDateTime now = LocalDateTime.now();

        transactions.add(new Transaction(
                1, 100001L, "DEPOSIT", 5000,
                now.minusDays(15), "Cash deposit"));

        transactions.add(new Transaction(
                2, 100001L, "WITHDRAWAL", 2000,
                now.minusDays(14), "ATM withdrawal"));

        transactions.add(new Transaction(
                3, 100002L, "DEPOSIT", 10000,
                now.minusDays(13), "Cash deposit"));

        transactions.add(new Transaction(
                4, 100002L, "TRANSFER", 5000,
                now.minusDays(12), "Transfer to account 100003"));

        transactions.add(new Transaction(
                5, 100003L, "DEPOSIT", 15000,
                now.minusDays(11), "Online deposit"));

        transactions.add(new Transaction(
                6, 100003L, "WITHDRAWAL", 4000,
                now.minusDays(10), "ATM withdrawal"));

        transactions.add(new Transaction(
                7, 100004L, "DEPOSIT", 8000,
                now.minusDays(9), "Cash deposit"));

        transactions.add(new Transaction(
                8, 100004L, "TRANSFER", 6000,
                now.minusDays(8), "Transfer to account 100005"));

        transactions.add(new Transaction(
                9, 100005L, "DEPOSIT", 20000,
                now.minusDays(7), "Loan payment"));

        transactions.add(new Transaction(
                10, 100005L, "WITHDRAWAL", 5000,
                now.minusDays(6), "Account withdrawal"));

        transactions.add(new Transaction(
                11, 100006L, "DEPOSIT", 7000,
                now.minusDays(5), "Cash deposit"));

        transactions.add(new Transaction(
                12, 100006L, "WITHDRAWAL", 1500,
                now.minusDays(4), "ATM withdrawal"));

        transactions.add(new Transaction(
                13, 100007L, "DEPOSIT", 9000,
                now.minusDays(3), "Online deposit"));

        transactions.add(new Transaction(
                14, 100007L, "TRANSFER", 3000,
                now.minusDays(2), "Transfer to account 100008"));

        transactions.add(new Transaction(
                15, 100008L, "DEPOSIT", 25000,
                now.minusDays(1), "Salary deposit"));

        transactions.add(new Transaction(
                16, 100008L, "WITHDRAWAL", 6000,
                now.minusHours(20), "ATM withdrawal"));

        transactions.add(new Transaction(
                17, 100009L, "DEPOSIT", 30000,
                now.minusHours(18), "Loan payment"));

        transactions.add(new Transaction(
                18, 100009L, "WITHDRAWAL", 10000,
                now.minusHours(16), "Account withdrawal"));

        transactions.add(new Transaction(
                19, 100010L, "DEPOSIT", 12000,
                now.minusHours(14), "Online deposit"));

        transactions.add(new Transaction(
                20, 100010L, "TRANSFER", 4000,
                now.minusHours(12), "Transfer to account 100001"));

        transactions.add(new Transaction(
                21, 100011L, "DEPOSIT", 6000,
                now.minusHours(10), "Cash deposit"));

        transactions.add(new Transaction(
                22, 100011L, "WITHDRAWAL", 2500,
                now.minusHours(9), "ATM withdrawal"));

        transactions.add(new Transaction(
                23, 100012L, "DEPOSIT", 4500,
                now.minusHours(8), "Online deposit"));

        transactions.add(new Transaction(
                24, 100012L, "WITHDRAWAL", 1000,
                now.minusHours(7), "ATM withdrawal"));

        transactions.add(new Transaction(
                25, 100013L, "DEPOSIT", 11000,
                now.minusHours(6), "Cash deposit"));

        transactions.add(new Transaction(
                26, 100013L, "TRANSFER", 3500,
                now.minusHours(5), "Transfer to account 100014"));

        transactions.add(new Transaction(
                27, 100014L, "DEPOSIT", 7500,
                now.minusHours(4), "Online deposit"));

        transactions.add(new Transaction(
                28, 100014L, "WITHDRAWAL", 2000,
                now.minusHours(3), "ATM withdrawal"));

        transactions.add(new Transaction(
                29, 100015L, "DEPOSIT", 18000,
                now.minusHours(2), "Loan payment"));

        transactions.add(new Transaction(
                30, 100015L, "WITHDRAWAL", 5000,
                now.minusHours(1), "Account withdrawal"));

        return transactions;
    }
}
