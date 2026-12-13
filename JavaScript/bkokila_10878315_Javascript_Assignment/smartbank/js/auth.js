import { read, write } from './storage.js';
import { Customer } from './customer.js';
import { Account } from './account.js';
import { simulateService } from './api.js';

export function initAuth(notify) {
    const registerForm = document.querySelector('#registerForm');

    registerForm?.addEventListener('submit', async event => {
        event.preventDefault();

        const values = Object.fromEntries(new FormData(registerForm));

        try {
            const age =
                (Date.now() - new Date(values.dob).getTime()) /
                31557600000;

            if (!Number.isFinite(age) || age < 18 || age > 120) {
                throw Error('Customer must be at least 18 years old');
            }
            if (values.password !== values.confirm) {
                throw Error('Passwords do not match');
            }
            if (values.password.length < 8) {
                throw Error('Password must have at least 8 characters');
            }
            if (Number(values.deposit) < 1000) {
                throw Error('Minimum initial deposit is ₹1,000');
            }

            const customers = read('customers');
            if (
                customers.some(
                    customer =>
                        customer.username.toLowerCase() ===
                            values.username.toLowerCase() ||
                        customer.customerId === values.customerId ||
                        customer.email.toLowerCase() === values.email.toLowerCase()
                )
            ) {
                throw Error('Username, customer ID or email already exists');
            }

            const accounts = read('accounts');
            const highestAccountNumber = Math.max(
                100000,
                ...accounts.map(account =>
                    Number(account.accountNumber.slice(2)) || 100000
                )
            );
            const accountNumber = 'SB' + String(highestAccountNumber + 1);

            const { confirm, deposit, type, ...details } = values;
            const customer = new Customer({
                ...details,
                accountNumber
            });
            const account = new Account(
                accountNumber,
                values.customerId,
                type,
                Number(deposit)
            );

            await simulateService(true);

            write('customers', [...customers, customer]);
            write('accounts', [...accounts, account]);
            write('transactions', [
                ...read('transactions'),
                {
                    id: 'TXN' + Date.now(),
                    accountNumber,
                    type: 'Credit',
                    amount: Number(deposit),
                    description: 'Opening deposit',
                    date: new Date().toISOString(),
                    balance: Number(deposit)
                }
            ]);

            notify('Account created. Please sign in.');
            setTimeout(() => {
                location.href = 'login.html';
            }, 800);
        } catch (err) {
            notify(err.message, true);
        }
    });

    document.querySelectorAll('[data-toggle]').forEach(button => {
        button.addEventListener('click', () => {
            const input = document.getElementById(button.dataset.toggle);
            input.type = input.type === 'password' ? 'text' : 'password';
            button.textContent =
                input.type === 'password' ? 'Show' : 'Hide';
        });
    });

    document.querySelector('#loginForm')?.addEventListener('submit', async event => {
        event.preventDefault();

        const values = Object.fromEntries(new FormData(event.target));
        const customer = read('customers').find(
            customer =>
                customer.username === values.username &&
                customer.password === values.password
        );

        await simulateService(true);

        if (!customer) {
            notify('Invalid username or password', true);
            return;
        }

        sessionStorage.setItem('loggedInUser', customer.username);
        location.href = 'dashboard.html';
    });
}
