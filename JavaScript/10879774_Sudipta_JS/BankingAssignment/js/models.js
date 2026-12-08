export class Customer {
  constructor(data) {
    Object.assign(this, data);
  }
}

export class Account {
  constructor(accountNumber, type, balance, customerId) {
    this.accountNumber = accountNumber;
    this.type = type;
    this.balance = Number(balance);
    this.customerId = customerId;
    this.status = "Active";
  }

  deposit(amount) {
    this.balance += Number(amount);
  }

  withdraw(amount) {
    if (Number(amount) <= this.balance) {
      this.balance -= Number(amount);
      return true;
    }
    return false;
  }
}
