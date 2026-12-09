// auth.js – registration, login, session management

import {
  getCustomers, saveCustomers, getAccounts, saveAccounts, setSession
} from './storage.js';
import { delay } from './api.js';
import { appReady, notify } from './app.js';
import { Customer, generateCustomerId, validators } from './customer.js';
import { Account, generateAccountNumber } from './account.js';
import { recordTransaction } from './transaction.js';

const MIN_INITIAL_DEPOSIT = 500;
const MIN_AGE = 18;

// ---------- Registration ----------
const validateRegistration = (data, customers) => {
  const errors = [];
  const requiredFields = [
    'firstName', 'lastName', 'dob', 'gender', 'email', 'mobile', 'address',
    'city', 'state', 'pin', 'accountType', 'initialDeposit', 'username', 'password', 'confirmPassword'
  ];
  requiredFields.forEach((field) => {
    if (!String(data[field] ?? '').trim()) errors.push(`${field} is required`);
  });
  if (errors.length) return errors;

  if (validators.email(data.email) !== true) errors.push('Enter a valid email address');
  if (validators.mobile(data.mobile) !== true) errors.push('Mobile must be a valid 10-digit number');
  if (validators.pin(data.pin) !== true) errors.push('PIN code must be exactly 6 digits');
  if (data.password.length < 6) errors.push('Password must be at least 6 characters');
  if (data.password !== data.confirmPassword) errors.push('Password and Confirm Password do not match');

  const deposit = parseFloat(data.initialDeposit);
  if (!(deposit >= MIN_INITIAL_DEPOSIT)) errors.push(`Minimum initial deposit is ₹${MIN_INITIAL_DEPOSIT}`);

  const dob = new Date(data.dob);
  const age = (Date.now() - dob.getTime()) / (365.25 * 24 * 60 * 60 * 1000);
  if (Number.isNaN(dob.getTime()) || dob > new Date()) errors.push('Enter a valid date of birth');
  else if (age < MIN_AGE) errors.push(`You must be at least ${MIN_AGE} years old`);

  if (customers.some((c) => c.username === data.username.trim())) {
    errors.push('Username is already taken');
  }
  return errors;
};

const initRegister = () => {
  const form = document.getElementById('registerForm');
  if (!form) return;

  // Auto-generate read-only Customer ID
  appReady.then(() => {
    form.customerId.value = generateCustomerId();
  });

  form.addEventListener('submit', async (event) => {
    event.preventDefault();
    const data = Object.fromEntries(new FormData(form).entries());
    const customers = getCustomers();
    const errors = validateRegistration(data, customers);

    const errorBox = document.getElementById('registerErrors');
    if (errors.length) {
      errorBox.innerHTML = errors.map((e) => `<li>${e}</li>`).join('');
      errorBox.parentElement.hidden = false;
      notify('Please fix the validation errors.', 'error');
      return;
    }
    errorBox.parentElement.hidden = true;

    const button = form.querySelector('button[type="submit"]');
    button.disabled = true;
    button.textContent = 'Creating account…';
    await delay(900); // simulated processing

    const customerId = generateCustomerId(customers);
    const { confirmPassword, initialDeposit, accountType, ...profile } = data;
    const customer = new Customer({ ...profile, customerId });
    saveCustomers([...customers, { ...customer }]);

    const account = new Account(generateAccountNumber(), customerId, accountType);
    account.deposit(parseFloat(initialDeposit));
    saveAccounts([...getAccounts(), { ...account }]);

    recordTransaction({
      accountNumber: account.accountNumber,
      type: 'Credit',
      category: 'Deposit',
      description: 'Initial deposit',
      amount: parseFloat(initialDeposit),
      balanceAfter: account.balance
    });

    notify(`Registration successful! Your account number is ${account.accountNumber}.`, 'success');
    setTimeout(() => (window.location.href = 'login.html'), 1500);
  });
};

// ---------- Login ----------
const initLogin = () => {
  const form = document.getElementById('loginForm');
  if (!form) return;

  // Show / hide password
  document.getElementById('togglePassword')?.addEventListener('click', (event) => {
    const input = form.password;
    const isHidden = input.type === 'password';
    input.type = isHidden ? 'text' : 'password';
    event.target.textContent = isHidden ? '🙈' : '👁';
  });

  form.addEventListener('submit', async (event) => {
    event.preventDefault();
    const username = form.username.value.trim();
    const password = form.password.value;

    if (!username || !password) {
      notify('Username and password are required.', 'warning');
      return;
    }

    const button = form.querySelector('button[type="submit"]');
    button.disabled = true;
    button.textContent = 'Verifying…';

    try {
      await appReady;
      await delay(800); // simulated server check
      const customer = getCustomers().find((c) => c.username === username);
      if (!customer || customer.password !== password) {
        throw new Error('Invalid username or password');
      }
      setSession(username); // sessionStorage.setItem('loggedInUser', username)
      notify(`Welcome back, ${customer.firstName}!`, 'success');
      setTimeout(() => (window.location.href = 'dashboard.html'), 800);
    } catch (error) {
      notify(error.message, 'error');
      button.disabled = false;
      button.textContent = 'Login';
    }
  });
};

document.addEventListener('DOMContentLoaded', () => {
  initRegister();
  initLogin();
});
