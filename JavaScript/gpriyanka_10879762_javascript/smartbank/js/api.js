// api.js – Fetch API, Promises and async/await (simulated banking services)

import {
  getCustomers, saveCustomers,
  getAccounts, saveAccounts,
  getTransactions, saveTransactions,
  isSeeded, markSeeded
} from './storage.js';

// Simulated network latency
export const delay = (ms = 600) => new Promise((resolve) => setTimeout(resolve, ms));

// Fetch API with promise chaining (.then / .catch)
export function fetchSeedData() {
  return fetch('./data/customers.json').then((response) => {
    if (!response.ok) throw new Error(`HTTP error ${response.status}`);
    return response.json();
  });
}

// Same fetch demonstrated with async/await + destructuring + spread
export async function initData() {
  if (isSeeded()) return;
  try {
    const { customers = [], accounts = [], transactions = [] } = await fetchSeedData();
    const existingUsers = getCustomers().map((c) => c.username);
    const newCustomers = customers.filter((c) => !existingUsers.includes(c.username));
    saveCustomers([...getCustomers(), ...newCustomers]);
    saveAccounts([...getAccounts(), ...accounts.filter(
      (a) => !getAccounts().some((e) => e.accountNumber === a.accountNumber)
    )]);
    saveTransactions([...getTransactions(), ...transactions]);
    markSeeded();
    console.log('SmartBank sample data loaded via Fetch API.');
  } catch (error) {
    console.warn('Could not load seed data (serve the site via a local server to enable fetch):', error);
  }
}

// Promise-based account verification (resolve / reject)
export function checkAccount(accountNumber) {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      const account = getAccounts().find((acc) => acc.accountNumber === accountNumber);
      if (account && account.status === 'Active') {
        resolve(account);
      } else {
        reject(new Error(`Account ${accountNumber || ''} not found or inactive`));
      }
    }, 700);
  });
}

// async/await wrapper with exception handling
export async function verifyAccount(accountNumber) {
  try {
    const account = await checkAccount(accountNumber);
    return { ok: true, account };
  } catch (error) {
    return { ok: false, message: error.message };
  }
}
