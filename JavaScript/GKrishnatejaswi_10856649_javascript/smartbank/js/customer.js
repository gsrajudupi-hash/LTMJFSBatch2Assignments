// customer.js - Customer class and related functions

export class Customer {
  constructor({
    customerId,
    firstName,
    lastName,
    email,
    mobile,
    username,
    password,
    accountNumber,
    accountType,
    balance = 0,
    address = "",
    city = "",
    state = "",
    pin = "",
    dob = "",
    gender = ""
  }) {
    this.customerId = customerId;
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.mobile = mobile;
    this.username = username;
    this.password = password;
    this.accountNumber = accountNumber;
    this.accountType = accountType;
    this.balance = balance;
    this.address = address;
    this.city = city;
    this.state = state;
    this.pin = pin;
    this.dob = dob;
    this.gender = gender;
  }

  get fullName() {
    return `${this.firstName} ${this.lastName}`;
  }
}

export const generateCustomerId = (customers) => {
  const next = customers.length + 1;
  return `CUST${String(next).padStart(3, "0")}`;
};

export const generateAccountNumber = (customers) => {
  const next = customers.length + 1;
  return `SB${String(100000 + next)}`;
};