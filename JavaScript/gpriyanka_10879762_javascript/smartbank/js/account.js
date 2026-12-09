// account.js – Account class + Accounts page (balances, deposit, withdrawal)

import { getAccounts, saveAccounts, getCustomers } from './storage.js';
import { getSession } from './storage.js';
import { recordTransaction } from './transaction.js';
import { appReady, notify, formatINR } from './app.js';
import { delay } from './api.js';

// ---------- ES6 Class ----------
export class Account {
  constructor(accountNumber, customerId, type = 'Savings', balance = 0, status = 'Active') {
    this.accountNumber = accountNumber;
    this.customerId = customerId;
    this.type = type;
    this.balance = balance;
    this.status = status;
  }

  deposit(amount) {
    if (!(amount > 0)) throw new Error('Deposit amount must be greater than zero');
    this.balance += amount;
    return this.balance;
  }

  withdraw(amount) {
    if (!(amount > 0)) throw new Error('Withdrawal amount must be greater than zero');
    if (amount > this.balance) throw new Error('Insufficient balance');
    this.balance -= amount;
    return this.balance;
  }

  // Destructuring in static factory
  static from({ accountNumber, customerId, type, balance, status }) {
    return new Account(accountNumber, customerId, type, balance, status);
  }
}

// Dynamic account numbers like SB100001 (reduce for max)
export const generateAccountNumber = (accounts = getAccounts()) => {
  const max = accounts
    .map(({ accountNumber }) => parseInt(accountNumber.replace('SB', ''), 10) || 0)
    .reduce((m, n) => Math.max(m, n), 100000);
  return `SB${max + 1}`;
};

export const updateAccount = (updated) => {
  saveAccounts(getAccounts().map((a) =>
    a.accountNumber === updated.accountNumber ? { ...a, ...updated } : a
  ));
};

export const getMyAccounts = () => {
  const customer = getCustomers().find((c) => c.username === getSession());
  return customer ? getAccounts().filter((a) => a.customerId === customer.customerId) : [];
};

// ---------- Accounts page ----------
const renderAccounts = () => {
  const list = document.getElementById('accountsList');
  if (!list) return;
  const accounts = getMyAccounts();
  list.innerHTML = accounts.length
    ? accounts.map(({ accountNumber, type, balance, status }) => `
        <article class="card account-card">
          <h3>${type} Account</h3>
          <p class="muted">${accountNumber}</p>
          <p class="balance" data-balance="${balance}" data-hidden="true">••••••</p>
          <p><span class="badge badge-${status === 'Active' ? 'credit' : 'debit'}">${status}</span></p>
          <button class="btn btn-outline btn-sm toggle-balance" type="button">Show Balance</button>
        </article>`).join('')
    : '<p class="muted">No accounts found.</p>';

  // Hide/show balance control
  list.querySelectorAll('.toggle-balance').forEach((btn) => {
    btn.addEventListener('click', () => {
      const el = btn.closest('.account-card').querySelector('.balance');
      const hidden = el.dataset.hidden === 'true';
      el.textContent = hidden ? formatINR(el.dataset.balance) : '••••••';
      el.dataset.hidden = String(!hidden);
      btn.textContent = hidden ? 'Hide Balance' : 'Show Balance';
    });
  });
};

const fillAccountSelects = () => {
  const accounts = getMyAccounts();
  // Spread + map for option markup
  ['depositAccount', 'withdrawAccount'].forEach((id) => {
    const select = document.getElementById(id);
    if (select) {
      select.innerHTML = accounts
        .map((a) => `<option value="${a.accountNumber}">${a.accountNumber} (${a.type})</option>`)
        .join('');
    }
  });
};

const handleDeposit = () => {
  const form = document.getElementById('depositForm');
  if (!form) return;
  form.addEventListener('submit', async (event) => {
    event.preventDefault();
    const accountNumber = form.depositAccount.value;
    const amount = parseFloat(form.depositAmount.value);
    const depositType = form.depositType.value;
    const description = form.depositDescription.value.trim() || `${depositType} deposit`;
    try {
      if (!(amount > 0)) throw new Error('Amount must be greater than zero');
      const stored = getAccounts().find((a) => a.accountNumber === accountNumber);
      if (!stored) throw new Error('Account not found');
      const account = Account.from(stored);
      await delay(500); // simulated processing
      account.deposit(amount);
      updateAccount(account);
      recordTransaction({
        accountNumber, type: 'Credit', category: 'Deposit',
        description, amount, balanceAfter: account.balance
      });
      notify(`Money deposited successfully. New balance: ${formatINR(account.balance)}`, 'success');
      form.reset();
      renderAccounts();
      fillAccountSelects();
    } catch (error) {
      notify(error.message, 'error');
    }
  });
};

const handleWithdraw = () => {
  const form = document.getElementById('withdrawForm');
  if (!form) return;
  form.addEventListener('submit', async (event) => {
    event.preventDefault();
    const accountNumber = form.withdrawAccount.value;
    const amount = parseFloat(form.withdrawAmount.value);
    const description = form.withdrawDescription.value.trim() || 'Cash withdrawal';
    try {
      if (!(amount > 0)) throw new Error('Amount must be greater than zero');
      const stored = getAccounts().find((a) => a.accountNumber === accountNumber);
      if (!stored) throw new Error('Account not found');
      const account = Account.from(stored);
      await delay(500);
      account.withdraw(amount); // throws on insufficient balance
      updateAccount(account);
      recordTransaction({
        accountNumber, type: 'Debit', category: 'Withdrawal',
        description, amount, balanceAfter: account.balance
      });
      notify(`Withdrawal successful. New balance: ${formatINR(account.balance)}`, 'success');
      form.reset();
      renderAccounts();
      fillAccountSelects();
    } catch (error) {
      notify(error.message, 'error');
    }
  });
};

document.addEventListener('DOMContentLoaded', () => {
  appReady.then(() => {
    renderAccounts();
    fillAccountSelects();
    handleDeposit();
    handleWithdraw();
  });
});
