class Transaction {

    constructor(
        transactionId,
        accountNumber,
        transactionType,
        amount,
        description,
        transactionDate
    ) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.description = description;
        this.transactionDate = transactionDate;
    }
}

export default Transaction;