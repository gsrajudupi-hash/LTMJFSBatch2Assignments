// transfer.js - Fund transfer logic

import { getCustomers, saveCustomers, getTransactions, saveTransactions } from "./storage.js";
import { createTransaction } from "./transaction.js";

const TRANSFER_LIMITS = {
  IMPS: 200000,
  NEFT: 500000,
  RTGS: 2000000
};

export const validateTransfer = (fromAcc, toAcc, amount, transferType) => {
  const customers = getCustomers();
  const source = customers.find(c => c.accountNumber === fromAcc);
  const beneficiary = customers.find(c => c.accountNumber === toAcc);

  if (!source) return { valid: false, message: "Source account not found" };
  if (!beneficiary) return { valid: false, message: "Invalid beneficiary account" };
  if (fromAcc === toAcc) return { valid: false, message: "Cannot transfer to same account" };
  if (amount <= 0) return { valid: false, message: "Amount must be greater than zero" };
  if (amount > source.balance) return { valid: false, message: "Insufficient balance" };

  const limit = TRANSFER_LIMITS[transferType] || 100000;
  if (amount > limit) {
    return { valid: false, message: `Amount exceeds ${transferType} limit of ₹${limit}` };
  }

  return { valid: true, source, beneficiary };
};

export const processTransfer = async (fromAcc, toAcc, amount, transferType, remarks) => {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      const result = validateTransfer(fromAcc, toAcc, amount, transferType);
      if (!result.valid) {
        reject(result.message);
        return;
      }

      const { source, beneficiary } = result;
      const customers = getCustomers();
      const transactions = getTransactions();

      source.balance -= amount;
      beneficiary.balance += amount;

      const debitTxn = createTransaction({
        accountNumber: fromAcc,
        type: "Debit",
        description: `Transfer to ${toAcc} (${transferType}) - ${remarks || ""}`,
        amount,
        balanceAfter: source.balance
      });

      const creditTxn = createTransaction({
        accountNumber: toAcc,
        type: "Credit",
        description: `Transfer from ${fromAcc} (${transferType}) - ${remarks || ""}`,
        amount,
        balanceAfter: beneficiary.balance
      });

      const updatedCustomers = customers.map(c => {
        if (c.accountNumber === fromAcc) return { ...c, balance: source.balance };
        if (c.accountNumber === toAcc) return { ...c, balance: beneficiary.balance };
        return c;
      });

      saveCustomers(updatedCustomers);
      saveTransactions([...transactions, debitTxn, creditTxn]);

      resolve({
        message: "Fund transfer completed successfully",
        debitTxn,
        creditTxn
      });
    }, 1200);
  });
};