// transaction.js – transaction records, unique IDs, history page (filters/sort/stats)

import { getTransactions, saveTransactions, getCustomers, getAccounts, getSession } from './storage.js';
import { appReady, formatINR, formatDate } from './app.js';

// Unique IDs like TXN202610020001 (date + 4-digit daily sequence)
export const generateTxnId = (transactions = getTransactions()) => {
  const now = new Date();
  const stamp = `${now.getFullYear()}${String(now.getMonth() + 1).padStart(2, '0')}${String(now.getDate()).padStart(2, '0')}`;
  const todayCount = transactions.filter(({ id }) => id.startsWith(`TXN${stamp}`)).length;
  return `TXN${stamp}${String(todayCount + 1).padStart(4, '0')}`;
};

// Rest/default parameters + spread persistence
export const recordTransaction = ({ accountNumber, type, category = type, description = '', amount, balanceAfter }) => {
  const transactions = getTransactions();
  const txn = {
    id: generateTxnId(transactions),
    accountNumber,
    type,
    category,
    description,
    amount,
    balanceAfter,
    date: new Date().toISOString()
  };
  saveTransactions([...transactions, txn]);
  return txn;
};

const getMyTransactions = () => {
  const customer = getCustomers().find((c) => c.username === getSession());
  if (!customer) return [];
  const myAccounts = getAccounts()
    .filter((a) => a.customerId === customer.customerId)
    .map((a) => a.accountNumber);
  return getTransactions().filter((t) => myAccounts.includes(t.accountNumber));
};

// ---------- Transaction history page ----------
const state = { sort: 'newest' };

const sorters = {
  newest: (a, b) => new Date(b.date) - new Date(a.date),
  oldest: (a, b) => new Date(a.date) - new Date(b.date),
  highest: (a, b) => b.amount - a.amount,
  lowest: (a, b) => a.amount - b.amount
};

const applyFilters = (transactions) => {
  const search = (document.getElementById('searchInput')?.value || '').trim().toLowerCase();
  const type = document.getElementById('typeFilter')?.value || 'All';
  const dateFrom = document.getElementById('dateFrom')?.value;
  const dateTo = document.getElementById('dateTo')?.value;
  const minAmount = parseFloat(document.getElementById('minAmount')?.value);
  const maxAmount = parseFloat(document.getElementById('maxAmount')?.value);

  // filter() chain
  return transactions
    .filter((t) => type === 'All' || t.type === type)
    .filter((t) => !search ||
      t.id.toLowerCase().includes(search) ||
      t.description.toLowerCase().includes(search))
    .filter((t) => !dateFrom || new Date(t.date) >= new Date(dateFrom))
    .filter((t) => !dateTo || new Date(t.date) <= new Date(`${dateTo}T23:59:59`))
    .filter((t) => Number.isNaN(minAmount) || t.amount >= minAmount)
    .filter((t) => Number.isNaN(maxAmount) || t.amount <= maxAmount);
};

const renderStats = (transactions) => {
  const statsEl = document.getElementById('txnStats');
  if (!statsEl) return;

  // reduce() for credits, debits, transfers, average, highest, lowest
  const totals = transactions.reduce(
    (acc, { type, category, amount }) => {
      if (type === 'Credit') acc.credits += amount;
      if (type === 'Debit') acc.debits += amount;
      if (category === 'Transfer') acc.transfers += amount;
      acc.highest = Math.max(acc.highest, amount);
      acc.lowest = acc.lowest === null ? amount : Math.min(acc.lowest, amount);
      return acc;
    },
    { credits: 0, debits: 0, transfers: 0, highest: 0, lowest: null }
  );
  const average = transactions.length
    ? transactions.reduce((sum, { amount }) => sum + amount, 0) / transactions.length
    : 0;

  statsEl.innerHTML = `
    <div class="stat-card"><span class="stat-label">Total Credits</span><span class="stat-value credit">${formatINR(totals.credits)}</span></div>
    <div class="stat-card"><span class="stat-label">Total Debits</span><span class="stat-value debit">${formatINR(totals.debits)}</span></div>
    <div class="stat-card"><span class="stat-label">Transfers</span><span class="stat-value">${formatINR(totals.transfers)}</span></div>
    <div class="stat-card"><span class="stat-label">Average</span><span class="stat-value">${formatINR(average)}</span></div>
    <div class="stat-card"><span class="stat-label">Highest</span><span class="stat-value">${formatINR(totals.highest)}</span></div>
    <div class="stat-card"><span class="stat-label">Lowest</span><span class="stat-value">${formatINR(totals.lowest || 0)}</span></div>`;
};

const renderTable = () => {
  const tbody = document.getElementById('transactionsBody');
  if (!tbody) return;

  const filtered = applyFilters(getMyTransactions()).sort(sorters[state.sort]);
  renderStats(filtered);

  tbody.innerHTML = filtered.length
    ? filtered.map((t) => `
        <tr>
          <td>${formatDate(t.date)}</td>
          <td>${t.id}</td>
          <td><span class="badge badge-${t.type.toLowerCase()}">${t.type}</span></td>
          <td>${t.description}</td>
          <td class="${t.type === 'Credit' ? 'credit' : 'debit'}">${t.type === 'Credit' ? '+' : '-'}${formatINR(t.amount)}</td>
          <td>${formatINR(t.balanceAfter)}</td>
        </tr>`).join('')
    : '<tr><td colspan="6" class="muted center">No matching transactions.</td></tr>';

  const count = document.getElementById('txnCount');
  if (count) count.textContent = `${filtered.length} transaction(s)`;
};

document.addEventListener('DOMContentLoaded', () => {
  if (!document.getElementById('transactionsBody')) return;
  appReady.then(() => {
    renderTable();
    ['searchInput', 'typeFilter', 'dateFrom', 'dateTo', 'minAmount', 'maxAmount']
      .forEach((id) => document.getElementById(id)?.addEventListener('input', renderTable));
    document.getElementById('sortSelect')?.addEventListener('change', (event) => {
      state.sort = event.target.value;
      renderTable();
    });
    document.getElementById('clearFilters')?.addEventListener('click', () => {
      document.getElementById('filterForm')?.reset();
      state.sort = 'newest';
      renderTable();
    });
  });
});
