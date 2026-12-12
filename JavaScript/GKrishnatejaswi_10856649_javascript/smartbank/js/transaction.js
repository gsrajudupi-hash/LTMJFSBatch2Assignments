// transaction.js - Transaction helpers

export const generateTransactionId = () => {
  const date = new Date();
  const y = date.getFullYear();
  const m = String(date.getMonth() + 1).padStart(2, "0");
  const d = String(date.getDate()).padStart(2, "0");
  const random = Math.floor(Math.random() * 9000) + 1000;
  return `TXN${y}${m}${d}${random}`;
};

export const createTransaction = ({
  accountNumber,
  type,
  description,
  amount,
  balanceAfter
}) => {
  return {
    id: generateTransactionId(),
    accountNumber,
    type,
    description,
    amount,
    balance: balanceAfter,
    date: new Date().toISOString().split("T")[0]
  };
};