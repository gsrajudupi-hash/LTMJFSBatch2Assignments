// transfer.js – Fund Transfer with beneficiary verification, limits and confirmation

import { getAccounts } from './storage.js';
import { checkAccount, delay } from './api.js';
import { Account, updateAccount, getMyAccounts } from './account.js';
import { recordTransaction } from './transaction.js';
import { appReady, notify, formatINR } from './app.js';

// Transaction limits per transfer type
const LIMITS = {
  IMPS: { min: 1, max: 500000 },
  NEFT: { min: 1, max: 1000000 },
  RTGS: { min: 200000, max: 2000000 }
};

let pendingTransfer = null;

const fillFromAccounts = () => {
  const select = document.getElementById('fromAccount');
  if (!select) return;
  select.innerHTML = getMyAccounts()
    .map((a) => `<option value="${a.accountNumber}">${a.accountNumber} (${a.type}) – ${formatINR(a.balance)}</option>`)
    .join('');
};

const showConfirmation = (transfer) => {
  const panel = document.getElementById('confirmPanel');
  const details = document.getElementById('confirmDetails');
  const { fromAccount, beneficiaryAccount, beneficiaryName, amount, transferType, remarks } = transfer;
  details.innerHTML = `
    <li><span>From Account</span><strong>${fromAccount}</strong></li>
    <li><span>Beneficiary Account</span><strong>${beneficiaryAccount}</strong></li>
    <li><span>Beneficiary Name</span><strong>${beneficiaryName}</strong></li>
    <li><span>Amount</span><strong>${formatINR(amount)}</strong></li>
    <li><span>Transfer Type</span><strong>${transferType}</strong></li>
    <li><span>Remarks</span><strong>${remarks || '—'}</strong></li>`;
  panel.hidden = false;
  document.getElementById('transferForm').hidden = true;
};

const hideConfirmation = () => {
  document.getElementById('confirmPanel').hidden = true;
  document.getElementById('transferForm').hidden = false;
  pendingTransfer = null;
};

const executeTransfer = async () => {
  if (!pendingTransfer) return;
  const { fromAccount, beneficiaryAccount, beneficiaryName, amount, transferType, remarks } = pendingTransfer;
  const button = document.getElementById('confirmTransfer');
  button.disabled = true;
  button.textContent = 'Processing…';

  try {
    await delay(900);
    const source = Account.from(getAccounts().find((a) => a.accountNumber === fromAccount));
    source.withdraw(amount); // throws on insufficient balance
    updateAccount(source);
    recordTransaction({
      accountNumber: fromAccount,
      type: 'Debit',
      category: 'Transfer',
      description: `${transferType} transfer to ${beneficiaryName} (${beneficiaryAccount})${remarks ? ' – ' + remarks : ''}`,
      amount,
      balanceAfter: source.balance
    });

    // Credit the beneficiary (same bank simulation)
    const beneficiary = getAccounts().find((a) => a.accountNumber === beneficiaryAccount);
    if (beneficiary) {
      const target = Account.from(beneficiary);
      target.deposit(amount);
      updateAccount(target);
      recordTransaction({
        accountNumber: beneficiaryAccount,
        type: 'Credit',
        category: 'Transfer',
        description: `${transferType} transfer from ${fromAccount}${remarks ? ' – ' + remarks : ''}`,
        amount,
        balanceAfter: target.balance
      });
    }

    notify(`Fund transfer completed. ${formatINR(amount)} sent to ${beneficiaryName}.`, 'success');
    document.getElementById('transferForm').reset();
    hideConfirmation();
    fillFromAccounts();
  } catch (error) {
    notify(error.message, 'error');
    hideConfirmation();
  } finally {
    button.disabled = false;
    button.textContent = 'Confirm Transfer';
  }
};

const initTransfer = () => {
  const form = document.getElementById('transferForm');
  if (!form) return;

  fillFromAccounts();

  form.addEventListener('submit', async (event) => {
    event.preventDefault();
    const fromAccount = form.fromAccount.value;
    const beneficiaryAccount = form.beneficiaryAccount.value.trim().toUpperCase();
    const beneficiaryName = form.beneficiaryName.value.trim();
    const amount = parseFloat(form.amount.value);
    const transferType = form.transferType.value;
    const remarks = form.remarks.value.trim();

    const button = form.querySelector('button[type="submit"]');
    try {
      if (!fromAccount) throw new Error('Select a source account');
      if (!beneficiaryAccount) throw new Error('Beneficiary account is required');
      if (beneficiaryAccount === fromAccount) throw new Error('Beneficiary cannot be the same as source account');
      if (!beneficiaryName) throw new Error('Beneficiary name is required');
      if (!(amount > 0)) throw new Error('Amount must be greater than zero');

      // Transaction limits per type
      const { min, max } = LIMITS[transferType];
      if (amount < min) throw new Error(`${transferType} transfers require a minimum of ${formatINR(min)}`);
      if (amount > max) throw new Error(`${transferType} transfer limit is ${formatINR(max)}`);

      const source = getAccounts().find((a) => a.accountNumber === fromAccount);
      if (!source) throw new Error('Source account not found');
      if (amount > source.balance) throw new Error('Insufficient balance');

      button.disabled = true;
      button.textContent = 'Verifying beneficiary…';

      // Promise-based verification (rejects if account invalid)
      await checkAccount(beneficiaryAccount);

      pendingTransfer = { fromAccount, beneficiaryAccount, beneficiaryName, amount, transferType, remarks };
      showConfirmation(pendingTransfer);
    } catch (error) {
      notify(error.message.includes('not found') ? 'Invalid beneficiary account' : error.message, 'error');
    } finally {
      button.disabled = false;
      button.textContent = 'Continue';
    }
  });

  document.getElementById('confirmTransfer')?.addEventListener('click', executeTransfer);
  document.getElementById('cancelTransfer')?.addEventListener('click', hideConfirmation);
};

document.addEventListener('DOMContentLoaded', () => {
  appReady.then(initTransfer);
});
