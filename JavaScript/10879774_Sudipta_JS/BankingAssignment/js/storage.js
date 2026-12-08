import { Customer, Account } from "./models.js";

export const STORAGE_KEYS = {
  customers: "smartbank_customers",
  accounts: "smartbank_accounts",
  transactions: "smartbank_transactions",
  beneficiaries: "smartbank_beneficiaries",
  theme: "smartbank_theme"
};

export const getItem = (key, fallback = []) =>
  JSON.parse(localStorage.getItem(key) || JSON.stringify(fallback));

export const setItem = (key, value) =>
  localStorage.setItem(key, JSON.stringify(value));

export const seedStorage = () => {
  if (!localStorage.getItem(STORAGE_KEYS.customers)) {
    setItem(STORAGE_KEYS.customers, [
      new Customer({
        customerId: "CUST001",
        firstName: "Aarav",
        lastName: "Sharma",
        dob: "1995-05-10",
        gender: "Male",
        email: "aarav@example.com",
        mobile: "9876543210",
        address: "12 Marine Road",
        city: "Mumbai",
        state: "Maharashtra",
        pinCode: "400001",
        username: "demo",
        password: "demo123",
        accountType: "Savings"
      }),
      new Customer({
        customerId: "CUST002",
        firstName: "Meera",
        lastName: "Kapoor",
        dob: "1997-08-21",
        gender: "Female",
        email: "meera@example.com",
        mobile: "9123456780",
        address: "8 Connaught Place",
        city: "Delhi",
        state: "Delhi",
        pinCode: "110001",
        username: "meera",
        password: "meera123",
        accountType: "Savings"
      })
    ]);
  }

  if (!localStorage.getItem(STORAGE_KEYS.accounts)) {
    setItem(STORAGE_KEYS.accounts, [
      new Account("SB100001", "Savings", 85000, "CUST001"),
      new Account("SB100002", "Savings", 125000, "CUST002")
    ]);
  }

  if (!localStorage.getItem(STORAGE_KEYS.transactions)) {
    setItem(STORAGE_KEYS.transactions, [
      { id: "TXN202609300001", accountNumber: "SB100001", type: "Credit", description: "Opening balance", amount: 37500, date: "2026-09-30T09:00:00", balance: 37500 },
      { id: "TXN202609300002", accountNumber: "SB100002", type: "Credit", description: "Opening balance", amount: 125000, date: "2026-09-30T09:00:00", balance: 125000 },
      { id: "TXN202610010001", accountNumber: "SB100001", type: "Credit", description: "Salary", amount: 50000, date: "2026-10-01T09:00:00", balance: 87500 },
      { id: "TXN202610020002", accountNumber: "SB100001", type: "Debit", description: "Electricity Bill", amount: 2500, date: "2026-10-02T14:30:00", balance: 85000 }
    ]);
  }

  const transactions = getItem(STORAGE_KEYS.transactions, []);
  const legacyDemoHistory = transactions.length === 2 &&
    transactions.some((item) => item.id === "TXN202610010001" && item.accountNumber === "SB100001" && item.type === "Credit" && item.description === "Salary" && item.amount === 50000) &&
    transactions.some((item) => item.id === "TXN202610020002" && item.accountNumber === "SB100001" && item.type === "Debit" && item.description === "Electricity Bill" && item.amount === 2500);
  if (legacyDemoHistory) {
    const updatedHistory = transactions.map((item) => ({
      ...item,
      balance: item.type === "Credit" ? 87500 : 85000
    }));
    updatedHistory.unshift({
      id: "TXN202609300001",
      accountNumber: "SB100001",
      type: "Credit",
      description: "Opening balance",
      amount: 37500,
      date: "2026-09-30T09:00:00",
      balance: 37500
    });
    if (getItem(STORAGE_KEYS.accounts, []).some((account) => account.accountNumber === "SB100002")) {
      updatedHistory.push({
        id: "TXN202609300002",
        accountNumber: "SB100002",
        type: "Credit",
        description: "Opening balance",
        amount: 125000,
        date: "2026-09-30T09:00:00",
        balance: 125000
      });
    }
    setItem(STORAGE_KEYS.transactions, updatedHistory);
  }

  if (!localStorage.getItem(STORAGE_KEYS.beneficiaries)) {
    setItem(STORAGE_KEYS.beneficiaries, [
      { accountNumber: "SB100001", name: "Aarav Sharma" },
      { accountNumber: "SB100002", name: "Meera Kapoor" }
    ]);
  }
};
