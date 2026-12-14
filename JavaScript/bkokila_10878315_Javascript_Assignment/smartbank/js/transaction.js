import {
    read,
    write,
    id,
    ownTransactions,
    money,
    escapeHtml
} from './storage.js';

export function record(account, type, amount, description) {
    const transaction = {
        id: id('TXN'),
        accountNumber: account.accountNumber,
        type,
        amount: Number(amount),
        description,
        date: new Date().toISOString(),
        balance: account.balance
    };

    write('transactions', [...read('transactions'), transaction]);
    return transaction;
}

export function summary(txns) {
    return txns.reduce(
        (s, t) => {
            const amount = Number(t.amount) || 0;

            return {
                ...s,
                credits: s.credits + (t.type === 'Credit' ? amount : 0),
                debits: s.debits + (t.type !== 'Credit' ? amount : 0),
                transfers: s.transfers + (t.type === 'Transfer' ? amount : 0),
                highest: Math.max(s.highest, amount),
                lowest: Math.min(s.lowest, amount)
            };
        },
        {
            credits: 0,
            debits: 0,
            transfers: 0,
            highest: 0,
            lowest: Infinity
        }
    );
}

export function initTransactions() {
    const rows = document.querySelector('#txnRows');
    if (!rows) return;

    const txns = ownTransactions();
    const s = summary(txns);
    const txnSummary = document.querySelector('#txnSummary');

    if (txnSummary) {
        txnSummary.innerHTML = [
            ['Total credits', money(s.credits)],
            ['Total debits', money(s.debits)],
            ['Transfers', money(s.transfers)],
            [
                'Average amount',
                money(
                    txns.length
                        ? txns.reduce(
                              (total, transaction) =>
                                  total + (Number(transaction.amount) || 0),
                              0
                          ) / txns.length
                        : 0
                )
            ],
            ['Highest', money(s.highest)],
            [
                'Lowest',
                money(Number.isFinite(s.lowest) ? s.lowest : 0)
            ]
        ]
            .map(
                ([key, value]) =>
                    `<div class="stat"><small>${key}</small><strong>${value}</strong></div>`
            )
            .join('');
    }

    const render = () => {
        const search = document.querySelector('#searchTxn');
        const typeFilter = document.querySelector('#typeFilter');
        const dateFilter = document.querySelector('#dateFilter');
        const minAmount = document.querySelector('#minAmount');
        const sort = document.querySelector('#sortTxn');

        if (!search || !typeFilter || !dateFilter || !minAmount || !sort) {
            return;
        }

        const query = search.value.toLowerCase();
        const type = typeFilter.value;
        const date = dateFilter.value;
        const minimum = Number(minAmount.value) || 0;
        const sortValue = sort.value;

        let filtered = txns.filter(transaction => {
            const id = String(transaction.id ?? '').toLowerCase();
            const description = String(transaction.description ?? '').toLowerCase();
            const amount = Number(transaction.amount) || 0;
            const transactionDate =
                typeof transaction.date === 'string'
                    ? transaction.date.slice(0, 10)
                    : '';

            return (
                (id.includes(query) || description.includes(query)) &&
                (!type || transaction.type === type) &&
                (!date || transactionDate >= date) &&
                amount >= minimum
            );
        });

        filtered.sort((a, b) => {
            const amountA = Number(a.amount) || 0;
            const amountB = Number(b.amount) || 0;

            if (sortValue === 'high') return amountB - amountA;
            if (sortValue === 'low') return amountA - amountB;
            if (sortValue === 'old') {
                return new Date(a.date).getTime() - new Date(b.date).getTime();
            }
            return new Date(b.date).getTime() - new Date(a.date).getTime();
        });

        rows.innerHTML =
            filtered
                .map(transaction => {
                    const amount = Number(transaction.amount) || 0;
                    const balance = Number(transaction.balance) || 0;
                    const dateText =
                        typeof transaction.date === 'string'
                            ? new Date(transaction.date).toLocaleString()
                            : '';

                    return `<tr>
                        <td>${escapeHtml(dateText)}</td>
                        <td>${escapeHtml(transaction.id)}</td>
                        <td>${escapeHtml(transaction.type)}</td>
                        <td>${escapeHtml(transaction.description)}</td>
                        <td class="${transaction.type === 'Credit' ? 'positive' : 'negative'}">
                            ${transaction.type === 'Credit' ? '+' : '−'}${money(amount)}
                        </td>
                        <td>${money(balance)}</td>
                    </tr>`;
                })
                .join('') || '<tr><td colspan="6">No matching transactions.</td></tr>';
    };

    [
        'searchTxn',
        'typeFilter',
        'dateFilter',
        'minAmount',
        'sortTxn'
    ].forEach(id => {
        const element = document.getElementById(id);
        if (element) {
            element.addEventListener('input', render);
        }
    });

    render();
}
