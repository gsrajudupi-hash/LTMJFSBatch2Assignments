import { read, write, getAccount, money } from './storage.js';
import { Account } from './account.js';
import { record } from './transaction.js';
import { verifyAccount } from './api.js';

export function initTransfer(notify) {
    const form = document.querySelector('#transferForm');
    if (!form) return;

    form.elements.from.value = getAccount().accountNumber;

    const dialog = document.querySelector('#confirmDialog');
    let pending = null;

    form.addEventListener('submit', async e => {
        e.preventDefault();

        try {
            const f = Object.fromEntries(new FormData(form));
            const amount = Number(f.amount);
            const source = getAccount();

            if (!Number.isFinite(amount) || amount <= 0) {
                throw Error('Enter a positive amount');
            }
            if (f.to === source.accountNumber) {
                throw Error('Cannot transfer to the same account');
            }
            if (amount > source.balance) {
                throw Error('Insufficient balance');
            }
            if (
                (f.kind === 'IMPS' && amount > 200000) ||
                (f.kind === 'NEFT' && amount > 1000000) ||
                (f.kind === 'RTGS' && amount < 200000)
            ) {
                throw Error('Amount exceeds or does not meet transfer limits');
            }

            const dest = await verifyAccount(f.to, read('accounts'));
            if (!dest) {
                throw Error('Beneficiary account not found in this browser');
            }

            const recipient = read('customers').find(c => c.customerId === dest.customerId);
            if (
                !recipient ||
                `${recipient.firstName} ${recipient.lastName}`.toLowerCase() !==
                    f.beneficiary.trim().toLowerCase()
            ) {
                throw Error('Beneficiary name does not match account');
            }

            pending = { f, amount };
            document.querySelector('#confirmText').textContent =
                `Send ${money(amount)} via ${f.kind} to ${f.beneficiary} (${f.to})?`;
            dialog.showModal();
        } catch (err) {
            notify(err.message, true);
        }
    });

    document.querySelector('#cancelTransfer').addEventListener('click', () => dialog.close());

    document.querySelector('#confirmTransfer').addEventListener('click', () => {
        if (!pending) return;

        try {
            const { f, amount } = pending;
            const accounts = read('accounts');
            const source = accounts.find(a => a.accountNumber === f.from);
            const dest = accounts.find(a => a.accountNumber === f.to);

            if (!source || !dest) {
                throw Error('Account unavailable');
            }

            const a = new Account(
                source.accountNumber,
                source.customerId,
                source.type,
                source.balance
            );
            const b = new Account(
                dest.accountNumber,
                dest.customerId,
                dest.type,
                dest.balance
            );

            a.withdraw(amount);
            b.deposit(amount);

            Object.assign(source, { balance: a.balance });
            Object.assign(dest, { balance: b.balance });
            write('accounts', accounts);

            record(source, 'Transfer', amount, `To ${f.to}: ${f.remarks || f.kind}`);
            record(dest, 'Credit', amount, `From ${f.from}: ${f.remarks || f.kind}`);

            notify('Fund transfer completed');
            form.reset();
            form.elements.from.value = source.accountNumber;
        } catch (err) {
            notify(err.message, true);
        } finally {
            pending = null;
            dialog.close();
        }
    });
}
