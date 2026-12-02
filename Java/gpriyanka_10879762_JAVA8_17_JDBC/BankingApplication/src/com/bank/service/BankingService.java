package com.bank.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;

import com.bank.exception.CustomerNotFoundException;
import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAccountException;
import com.bank.exception.InvalidTransactionException;
import com.bank.functional.BankingOperation;
import com.bank.model.BankAccount;
import com.bank.model.CurrentAccount;
import com.bank.model.Customer;
import com.bank.model.LoanAccount;
import com.bank.model.SavingsAccount;
import com.bank.model.Transaction;

/**
 * Author 	:10879762
 * Date  	:23 Nov 2026
 * Time 	:1:09:56 pm
 * Project	:BankingApplication
 */

public class BankingService {

	private final Map<Integer,Customer> customers=new LinkedHashMap<>();
	private final Map<Long,BankAccount> accounts=new LinkedHashMap<>();
	private final List<Transaction> transactions=new ArrayList<>();
	private final AtomicLong accountIds=new AtomicLong(100000),transactionIds=new AtomicLong(1);
	private final Supplier<Long> accountNumberGenerator=accountIds::incrementAndGet;


	private final BankingOperation depositOperation=(amount,balance)-> balance+amount, withdrawOperation=(amount,balance)->balance-amount,interestOperation=(rate,balance)->balance*rate/100.0;


	public synchronized void addCustomer(Customer c){

		Objects.requireNonNull(c);
		if(customers.containsKey(c.getCustomerId()))
			throw new IllegalArgumentException("Duplicate customer ID");
		customers.put(c.getCustomerId(),c);
	}

	public synchronized Customer findCustomer(int id){
		return Optional.ofNullable(customers.get(id)).orElseThrow(()->new CustomerNotFoundException("Customer not found: "+id));
	}

	public synchronized Optional<Customer> optionalCustomer(int id){
		return Optional.ofNullable(customers.get(id));
	}

	public synchronized List<Customer> getCustomers(){
		return List.copyOf(customers.values());
	}

	public synchronized List<BankAccount> getAccounts(){
		return List.copyOf(accounts.values());
	}

	public synchronized List<Transaction> getTransactions(){
		return List.copyOf(transactions);
	}

	public synchronized BankAccount addAccount(int customerId,String type,double opening){
		findCustomer(customerId);
		validateAmount(opening);
		long number=accountNumberGenerator.get();
		BankAccount a=switch(type.toUpperCase()){
		case "SAVINGS"->new SavingsAccount(number,customerId,opening);

		case "CURRENT"->new CurrentAccount(number,customerId,opening);

		case "LOAN"->new LoanAccount(number,customerId,opening);

		default->throw new InvalidAccountException("Unknown account type");
		};

		if(opening<a.getMinimumBalance())
			throw new InsufficientBalanceException("Opening balance below minimum INR "+a.getMinimumBalance());

		accounts.put(number,a);record(number,"DEPOSIT",opening,"Opening balance");
		return a;
	}


	public synchronized BankAccount account(long number){
		BankAccount a=accounts.get(number);

		if(a==null)
			throw new InvalidAccountException("Account not found: "+number);
		return a;
	}

	private static void validateAmount(double amount){

		if(!Double.isFinite(amount)||amount<=0)
			throw new InvalidTransactionException("Amount must be positive and finite");
	}


	private static void active(BankAccount a){

		if(!"ACTIVE".equals(a.getStatus()))
			throw new InvalidAccountException("Inactive account: "+a.getAccountNumber());
	}

	private void record(long number,String type,double amount,String description){

		transactions.add(new Transaction(transactionIds.getAndIncrement(),number,type,amount,LocalDateTime.now(),description));

	}
	public synchronized double deposit(long number,double amount){

		validateAmount(amount);
		BankAccount a=account(number);
		active(a);
		double next=depositOperation.execute(amount,a.getBalance());

		if(!Double.isFinite(next))

			throw new InvalidTransactionException("Balance overflow");
		a.setBalance(next);record(number,"DEPOSIT",amount,"Cash deposit");
		return next;
	}


	public synchronized double withdraw(long number,double amount){

		validateAmount(amount);
		BankAccount a=account(number);
		active(a);
		double next=withdrawOperation.execute(amount,a.getBalance());

		if(next<a.getMinimumBalance())
			throw new InsufficientBalanceException("Minimum balance INR "+a.getMinimumBalance()+" required");
		a.setBalance(next);
		record(number,"WITHDRAW",amount,"Cash withdrawal");
		return next;
	}


	public synchronized void transfer(long source,long target,double amount){

		validateAmount(amount);
		if(source==target)
			throw new InvalidTransactionException("Cannot transfer to same account");
		BankAccount a=account(source),b=account(target);
		active(a);
		active(b);

		double nextA=a.getBalance()-amount,nextB=b.getBalance()+amount;

		if(nextA<a.getMinimumBalance())
			throw new InsufficientBalanceException("Transfer violates source minimum balance");

		if(!Double.isFinite(nextB))
			throw new InvalidTransactionException("Balance overflow");
		a.setBalance(nextA);
		b.setBalance(nextB);
		record(source,"TRANSFER_OUT",amount,"Transfer to "+target);
		record(target,"TRANSFER_IN",amount,"Transfer from "+source);
	}

	public synchronized double calculateInterest(long number,double annualRate){

		if(!Double.isFinite(annualRate)||annualRate<=0)
			throw new InvalidTransactionException("Invalid interest rate");
		BankAccount a=account(number);
		active(a);
		double interest=interestOperation.execute(annualRate,a.getBalance());

		if(!Double.isFinite(interest)||!Double.isFinite(a.getBalance()+interest))
			throw new InvalidTransactionException("Interest overflow");
		a.setBalance(a.getBalance()+interest);
		record(number,"INTEREST",interest,"Interest at "+annualRate+"%");
		return interest;
	}


	public synchronized double checkBalance(long number){

		return account(number).getBalance();
	}

	public synchronized List<Transaction> history(long number){

		account(number);
		return transactions.stream().filter(t->t.getAccountNumber()==number).sorted(Comparator.comparing(Transaction::getTransactionDate).thenComparingLong(Transaction::getTransactionId)).toList();
	}

	public synchronized List<BankAccount> searchAccounts(String type,String status,Double minimum){
		return accounts.values().stream().filter(a->type==null||a.getAccountType().equalsIgnoreCase(type)).filter(a->status==null||a.getStatus().equalsIgnoreCase(status)).filter(a->minimum==null||a.getBalance()>=minimum).toList();
	}
}