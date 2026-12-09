// storage.js – localStorage / sessionStorage wrappers (JSON + exception handling)

const KEYS = {
  customers: 'smartbank_customers',
  accounts: 'smartbank_accounts',
  transactions: 'smartbank_transactions',
  seeded: 'smartbank_seeded',
  theme: 'smartbank_theme',
  session: 'loggedInUser'
};

const read = (key, fallback = []) => {
  try {
    const raw = localStorage.getItem(key);
    return raw ? JSON.parse(raw) : fallback;
  } catch (error) {
    console.error(`Failed to parse localStorage key "${key}"`, error);
    return fallback;
  }
};

const write = (key, value) => localStorage.setItem(key, JSON.stringify(value));

// ---- Customers ----
export const getCustomers = () => read(KEYS.customers);
export const saveCustomers = (customers) => write(KEYS.customers, customers);

// ---- Accounts ----
export const getAccounts = () => read(KEYS.accounts);
export const saveAccounts = (accounts) => write(KEYS.accounts, accounts);

// ---- Transactions ----
export const getTransactions = () => read(KEYS.transactions);
export const saveTransactions = (transactions) => write(KEYS.transactions, transactions);

// ---- Seed flag ----
export const isSeeded = () => localStorage.getItem(KEYS.seeded) === 'true';
export const markSeeded = () => localStorage.setItem(KEYS.seeded, 'true');

// ---- Session (logged-in user) ----
export const setSession = (username) => sessionStorage.setItem(KEYS.session, username);
export const getSession = () => sessionStorage.getItem(KEYS.session);
export const clearSession = () => sessionStorage.removeItem(KEYS.session);

// ---- Theme ----
export const getTheme = () => localStorage.getItem(KEYS.theme) || 'light';
export const setTheme = (theme) => localStorage.setItem(KEYS.theme, theme);
