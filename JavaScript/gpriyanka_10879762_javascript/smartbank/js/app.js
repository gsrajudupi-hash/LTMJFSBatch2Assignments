// app.js – shared UI: theme, navigation, notifications, service cards, dashboard

import { initData } from './api.js';
import {
  getTheme, setTheme, getSession, clearSession,
  getCustomers, getAccounts, getTransactions
} from './storage.js';

// Promise all pages can await before reading data
export const appReady = initData();

export const formatINR = (amount = 0) =>
  `₹${Number(amount).toLocaleString('en-IN', { minimumFractionDigits: 2, maximumFractionDigits: 2 })}`;

export const formatDate = (iso) =>
  new Date(iso).toLocaleString('en-IN', { dateStyle: 'medium', timeStyle: 'short' });

// ---------- Notifications (success / warning / error) ----------
export const notify = (message, type = 'success') => {
  let container = document.querySelector('.toast-container');
  if (!container) {
    container = document.createElement('div');
    container.className = 'toast-container';
    document.body.appendChild(container);
  }
  const toast = document.createElement('div');
  toast.className = `toast toast-${type}`;
  const icons = { success: '✔', warning: '⚠', error: '✖', info: 'ℹ' };
  toast.innerHTML = `<span class="toast-icon">${icons[type] || 'ℹ'}</span><span>${message}</span>`;
  container.appendChild(toast);
  requestAnimationFrame(() => toast.classList.add('show'));
  setTimeout(() => {
    toast.classList.remove('show');
    setTimeout(() => toast.remove(), 300);
  }, 3500);
};

// ---------- Route guard for protected pages ----------
const guardPage = () => {
  if (document.body.dataset.protected === 'true' && !getSession()) {
    window.location.href = 'login.html';
  }
};

// ---------- Theme (persisted in localStorage) ----------
const applyTheme = (theme) => {
  document.documentElement.dataset.theme = theme;
  const btn = document.getElementById('themeToggle');
  if (btn) btn.textContent = theme === 'dark' ? '☀️' : '🌙';
};

const initTheme = () => {
  applyTheme(getTheme());
  const btn = document.getElementById('themeToggle');
  btn?.addEventListener('click', () => {
    const next = getTheme() === 'dark' ? 'light' : 'dark';
    setTheme(next);
    applyTheme(next);
  });
};

// ---------- Responsive navigation + auth-aware links ----------
const initNav = () => {
  const toggle = document.getElementById('navToggle');
  const links = document.getElementById('navLinks');
  toggle?.addEventListener('click', () => links?.classList.toggle('open'));

  const loggedIn = Boolean(getSession());
  document.querySelectorAll('[data-auth="in"]').forEach((el) => {
    el.style.display = loggedIn ? '' : 'none';
  });
  document.querySelectorAll('[data-auth="out"]').forEach((el) => {
    el.style.display = loggedIn ? 'none' : '';
  });

  document.getElementById('logoutLink')?.addEventListener('click', (event) => {
    event.preventDefault();
    clearSession(); // sessionStorage.removeItem('loggedInUser')
    notify('You have been logged out.', 'info');
    setTimeout(() => (window.location.href = 'login.html'), 600);
  });
};

// ---------- Dynamic service cards (home page) ----------
const services = [
  { icon: '💰', title: 'Savings Account', desc: 'Earn attractive interest with zero-balance savings accounts.' },
  { icon: '🏢', title: 'Current Account', desc: 'Smooth business banking with unlimited transactions.' },
  { icon: '📈', title: 'Fixed Deposit', desc: 'Guaranteed returns up to 7.5% p.a. on fixed deposits.' },
  { icon: '👤', title: 'Personal Loan', desc: 'Instant personal loans up to ₹20 lakh with minimal paperwork.' },
  { icon: '🏠', title: 'Home Loan', desc: 'Make your dream home real with rates starting at 8.4% p.a.' },
  { icon: '🎓', title: 'Education Loan', desc: 'Fund your education in India or abroad with easy EMIs.' },
  { icon: '💳', title: 'Credit Card', desc: 'Lifetime-free credit cards with rewards on every spend.' },
  { icon: '🌐', title: 'Internet Banking', desc: 'Bank anywhere, anytime with secure net banking.' }
];

const renderServices = () => {
  const grid = document.getElementById('servicesGrid');
  if (!grid) return;
  // Template literals + map() + destructuring
  grid.innerHTML = services
    .map(({ icon, title, desc }) => `
      <article class="card service-card">
        <div class="service-icon">${icon}</div>
        <h3>${title}</h3>
        <p>${desc}</p>
      </article>`)
    .join('');
};

// ---------- Dashboard ----------
const initDashboard = () => {
  const summary = document.getElementById('dashboardSummary');
  if (!summary) return;

  const username = getSession();
  const customer = getCustomers().find((c) => c.username === username);
  if (!customer) return;

  const accounts = getAccounts().filter((a) => a.customerId === customer.customerId);
  const accountNumbers = accounts.map((a) => a.accountNumber);
  const transactions = getTransactions().filter((t) => accountNumbers.includes(t.accountNumber));

  // reduce() for totals
  const totalBalance = accounts.reduce((sum, { balance }) => sum + balance, 0);
  const totalDeposits = transactions
    .filter(({ type }) => type === 'Credit')
    .reduce((sum, { amount }) => sum + amount, 0);
  const totalWithdrawals = transactions
    .filter(({ type }) => type === 'Debit')
    .reduce((sum, { amount }) => sum + amount, 0);

  document.getElementById('welcomeName').textContent = `${customer.firstName} ${customer.lastName}`;
  summary.innerHTML = `
    <div class="stat-card"><span class="stat-label">Account Number</span><span class="stat-value">${accountNumbers.join(', ') || '—'}</span></div>
    <div class="stat-card"><span class="stat-label">Available Balance</span><span class="stat-value accent">${formatINR(totalBalance)}</span></div>
    <div class="stat-card"><span class="stat-label">Total Deposits</span><span class="stat-value credit">${formatINR(totalDeposits)}</span></div>
    <div class="stat-card"><span class="stat-label">Total Withdrawals</span><span class="stat-value debit">${formatINR(totalWithdrawals)}</span></div>
    <div class="stat-card"><span class="stat-label">Transactions</span><span class="stat-value">${transactions.length}</span></div>`;

  // Recent transactions – sort() newest first, top 5
  const recent = [...transactions]
    .sort((a, b) => new Date(b.date) - new Date(a.date))
    .slice(0, 5);

  const tbody = document.getElementById('recentTransactions');
  if (tbody) {
    tbody.innerHTML = recent.length
      ? recent.map((t) => `
          <tr>
            <td>${formatDate(t.date)}</td>
            <td>${t.id}</td>
            <td><span class="badge badge-${t.type.toLowerCase()}">${t.type}</span></td>
            <td>${t.description}</td>
            <td class="${t.type === 'Credit' ? 'credit' : 'debit'}">${t.type === 'Credit' ? '+' : '-'}${formatINR(t.amount)}</td>
          </tr>`).join('')
      : '<tr><td colspan="5" class="muted center">No transactions yet.</td></tr>';
  }
};

guardPage();

document.addEventListener('DOMContentLoaded', () => {
  initTheme();
  initNav();
  renderServices();
  appReady.then(initDashboard);
});
