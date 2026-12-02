package record;

import model.Transaction;

/**
 * Author  : Pawan Kumar
 * Date    : 24-11-2026
 * Time    : 22:39
 * Project : BankingApplication
 *
 */
//Task 24
public record TransactionRecord(int transactionId, long accountNumber,String transactionType,double amount) {

    public TransactionRecord{
        if(amount <0){
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        if(transactionType == null){
            throw new IllegalArgumentException("TransactionType cannot be null");
        }
    }
}
