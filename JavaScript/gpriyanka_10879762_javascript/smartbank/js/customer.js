// customer.js – Customer class + Profile page (view / update with validation)

import { getCustomers, saveCustomers, getSession } from './storage.js';
import { appReady, notify } from './app.js';

// ---------- ES6 Class ----------
export class Customer {
  constructor({ customerId, firstName, lastName, dob, gender, email, mobile,
    address, city, state, pin, username, password }) {
    Object.assign(this, {
      customerId, firstName, lastName, dob, gender, email, mobile,
      address, city, state, pin, username, password
    });
  }

  get fullName() {
    return `${this.firstName} ${this.lastName}`;
  }
}

export const generateCustomerId = (customers = getCustomers()) => {
  const max = customers
    .map(({ customerId }) => parseInt(String(customerId).replace('CUST', ''), 10) || 0)
    .reduce((m, n) => Math.max(m, n), 0);
  return `CUST${String(max + 1).padStart(3, '0')}`;
};

export const getCurrentCustomer = () =>
  getCustomers().find((c) => c.username === getSession()) || null;

// ---------- Validation helpers (shared with registration) ----------
export const validators = {
  email: (value) => /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(value) || 'Enter a valid email address',
  mobile: (value) => /^[6-9]\d{9}$/.test(value) || 'Mobile must be a valid 10-digit number',
  pin: (value) => /^\d{6}$/.test(value) || 'PIN code must be exactly 6 digits',
  required: (value) => Boolean(String(value).trim()) || 'This field is required'
};

// ---------- Profile page ----------
const initProfile = () => {
  const form = document.getElementById('profileForm');
  if (!form) return;

  const raw = getCurrentCustomer();
  if (!raw) return;
  const customer = new Customer(raw);

  document.getElementById('profileName').textContent = customer.fullName;
  document.getElementById('profileUsername').textContent = `@${customer.username}`;
  document.getElementById('profileCustomerId').textContent = customer.customerId;

  // Pre-fill editable fields
  ['email', 'mobile', 'address', 'city', 'state', 'pin'].forEach((field) => {
    if (form.elements[field]) form.elements[field].value = customer[field] || '';
  });

  form.addEventListener('submit', (event) => {
    event.preventDefault();
    const updates = {
      email: form.email.value.trim(),
      mobile: form.mobile.value.trim(),
      address: form.address.value.trim(),
      city: form.city.value.trim(),
      state: form.state.value.trim(),
      pin: form.pin.value.trim()
    };

    const errors = [];
    Object.entries(updates).forEach(([field, value]) => {
      const required = validators.required(value);
      if (required !== true) errors.push(`${field}: ${required}`);
    });
    [['email', updates.email], ['mobile', updates.mobile], ['pin', updates.pin]]
      .forEach(([field, value]) => {
        const result = validators[field](value);
        if (result !== true) errors.push(result);
      });

    const errorBox = document.getElementById('profileErrors');
    if (errors.length) {
      errorBox.innerHTML = errors.map((e) => `<li>${e}</li>`).join('');
      errorBox.parentElement.hidden = false;
      notify('Please fix the highlighted errors.', 'error');
      return;
    }
    errorBox.parentElement.hidden = true;

    saveCustomers(getCustomers().map((c) =>
      c.username === customer.username ? { ...c, ...updates } : c
    ));
    notify('Profile updated successfully.', 'success');
  });
};

document.addEventListener('DOMContentLoaded', () => {
  appReady.then(initProfile);
});
