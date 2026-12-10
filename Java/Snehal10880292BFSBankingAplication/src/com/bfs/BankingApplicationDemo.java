package com.bfs;

import java.math.BigDecimal;
import java.util.Scanner;
import com.bfs.model.Customer;
import com.bfs.service.BankingService;
import com.bfs.utils.BankingReport;

public class BankingApplicationDemo {
    public static void main(String[] args) {
        BankingService service = new BankingService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== BANKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Display All Customers");
            System.out.println("3. Search Customer");
            System.out.println("4. Add Bank Account");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Deposit Money");
            System.out.println("7. Withdraw Money");
            System.out.println("8. Transfer Money");
            System.out.println("9. Check Account Balance");
            System.out.println("10. Display Transaction History");
            System.out.println("11. Banking Analytics");
            System.out.println("12. Customer Report");
            System.out.println("13. Account Type Report");
            System.out.println("14. Transaction Report");
            System.out.println("15. Generate Account Statement");
            System.out.println("16. Exit");
            System.out.print("Enter choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine().trim());
                switch (choice) {
                    case 1:
                        System.out.print("Customer ID: ");
                        int customerId = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Customer Name: ");
                        String name = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("City: ");
                        String city = sc.nextLine();
                        System.out.print("Phone: ");
                        String phone = sc.nextLine();
                        System.out.print("Customer Type (PREMIUM/REGULAR): ");
                        String customerType = sc.nextLine().trim().toUpperCase();
                        Customer customer = new Customer(customerId, name, email, city, phone, customerType);
                        service.addCustomer(customer);
                        System.out.println("Customer added successfully.");
                        break;
                    case 2:
                        System.out.println("===== ALL CUSTOMERS =====");
                        service.customers().forEach(System.out::println);
                        break;
                    case 3:
                        System.out.print("Enter Customer ID: ");
                        int searchId = Integer.parseInt(sc.nextLine().trim());
                        System.out.println(service.customer(searchId));
                        break;
                    case 4:
                        System.out.print("Account Number: ");
                        long accountNumber = Long.parseLong(sc.nextLine().trim());
                        System.out.print("Customer ID: ");
                        int custId = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Account Type (SAVINGS/CURRENT/LOAN): ");
                        String accountType = sc.nextLine().trim();
                        System.out.print("Opening Balance: ");
                        BigDecimal openingBalance = new BigDecimal(sc.nextLine().trim());
                        service.addAccount(accountNumber, custId, accountType, openingBalance);
                        System.out.println("Account added successfully.");
                        break;
                    case 5:
                        System.out.println("===== ALL ACCOUNTS =====");
                        service.accounts().forEach(System.out::println);
                        break;
                    case 6:
                        System.out.print("Account Number: ");
                        long depositAccount = Long.parseLong(sc.nextLine().trim());
                        System.out.print("Deposit Amount: ");
                        BigDecimal depositAmount = new BigDecimal(sc.nextLine().trim());
                        service.deposit(depositAccount, depositAmount);
                        System.out.println("Money deposited successfully.");
                        break;
                    case 7:
                        System.out.print("Account Number: ");
                        long withdrawAccount = Long.parseLong(sc.nextLine().trim());
                        System.out.print("Withdraw Amount: ");
                        BigDecimal withdrawAmount = new BigDecimal(sc.nextLine().trim());
                        service.withdraw(withdrawAccount, withdrawAmount);
                        System.out.println("Money withdrawn successfully.");
                        break;
                    case 8:
                        System.out.print("From Account Number: ");
                        long fromAccount = Long.parseLong(sc.nextLine().trim());
                        System.out.print("To Account Number: ");
                        long toAccount = Long.parseLong(sc.nextLine().trim());
                        System.out.print("Transfer Amount: ");
                        BigDecimal transferAmount = new BigDecimal(sc.nextLine().trim());
                        service.transfer(fromAccount, toAccount, transferAmount);
                        System.out.println("Money transferred successfully.");
                        break;
                    case 9:
                        System.out.print("Account Number: ");
                        long balanceAccount = Long.parseLong(sc.nextLine().trim());
                        System.out.println("Account Balance: " + service.checkBalance(balanceAccount));
                        break;
                    case 10:
                        System.out.println("===== TRANSACTION HISTORY =====");
                        service.transactions().forEach(System.out::println);
                        break;
                    case 11:
                        System.out.println(BankingReport.dashboard(service));
                        break;
                    case 12:
                        BankingReport.customerReport(service);
                        break;
                    case 13:
                        BankingReport.accountReport(service);
                        break;
                    case 14:
                        BankingReport.transactionReport(service);
                        break;
                    case 15:
                        System.out.print("Account Number: ");
                        long statementAccount = Long.parseLong(sc.nextLine().trim());
                        System.out.println(BankingReport.statement(service, statementAccount));
                        break;
                    case 16:
                        System.out.println("Application closed.");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid menu choice. Enter 1 to 16.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter correct input.");
            } catch (IllegalArgumentException e) {
                System.out.println("Validation error: " + e.getMessage());
            } catch (java.util.NoSuchElementException e) {
                System.out.println("Input closed. Exiting.");
                sc.close();
                return;
            }
        }
    }
}
