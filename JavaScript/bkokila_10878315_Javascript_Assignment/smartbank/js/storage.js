export const read = (key, fallback = []) => {
    try {
        return JSON.parse(localStorage.getItem('smartbank_' + key)) ?? fallback;
    } catch {
        return fallback;
    }
};

export const write = (key, value) =>
    localStorage.setItem('smartbank_' + key, JSON.stringify(value));

export const current = () => sessionStorage.getItem('loggedInUser');

export const getCustomer = () =>
    read('customers').find(c => c.username === current());

export const getAccount = () =>
    read('accounts').find(a => a.customerId === getCustomer()?.customerId);

export const ownTransactions = () =>
    read('transactions').filter(
        t => t.accountNumber === getAccount()?.accountNumber
    );

export const money = n =>
    new Intl.NumberFormat('en-IN', {
        style: 'currency',
        currency: 'INR'
    }).format(Number(n) || 0);

export const escapeHtml = s =>
    String(s ?? '').replace(
        /[&<>"']/g,
        c =>
            ({
                '&': '&amp;',
                '<': '&lt;',
                '>': '&gt;',
                '"': '&quot;',
                "'": '&#39;'
            })[c]
    );

export const id = prefix =>
    prefix +
    Date.now().toString(36).toUpperCase() +
    Math.random()
        .toString(36)
        .slice(2, 7)
        .toUpperCase();
