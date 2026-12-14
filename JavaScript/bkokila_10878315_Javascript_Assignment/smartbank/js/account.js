export class Account{
    constructor(accountNumber,customerId,type,balance)
    {
        Object.assign(this,{
        accountNumber,
        customerId,
        type,
        balance:Number(balance),
        status:'Active'})
    }
    deposit(amount)
    {
        if(!Number.isFinite(amount)||amount<=0)throw Error('Enter a valid amount');this.balance=Math.round((this.balance+amount)*100)/100}withdraw(amount)
    {
        if(!Number.isFinite(amount)||amount<=0)throw Error('Enter a valid amount');
        if(amount>this.balance)throw Error('Insufficient balance');
        this.balance=Math.round((this.balance-amount)*100)/100
    }
}
