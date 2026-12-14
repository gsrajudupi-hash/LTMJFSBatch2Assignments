import { money } from './storage.js';

export function initLoan(notify) {
    const form = document.querySelector('#loanForm');
    if (!form) return;

    form.addEventListener('submit', event => {
        event.preventDefault();

        const values = Object.fromEntries(new FormData(form));
        const principal = Number(values.amount);
        const annualRate = Number(values.rate);
        const years = Number(values.years);
        const numberOfPayments = Math.round(years * 12);
        const monthlyRate = annualRate / 1200;

        if (
            !Number.isFinite(principal) ||
            principal <= 0 ||
            !Number.isFinite(annualRate) ||
            annualRate < 0 ||
            annualRate > 100 ||
            !Number.isFinite(years) ||
            years <= 0 ||
            years > 40 ||
            numberOfPayments < 1
        ) {
            notify('Enter valid loan details', true);
            return;
        }

        const emi =
            monthlyRate === 0
                ? principal / numberOfPayments
                : (principal * monthlyRate) /
                  (1 - Math.pow(1 + monthlyRate, -numberOfPayments));
        const totalPayable = emi * numberOfPayments;
        const loanResult = document.querySelector('#loanResult');

        if (!loanResult) return;

        loanResult.innerHTML = [
            ['Monthly EMI', emi],
            ['Total interest', totalPayable - principal],
            ['Total payable', totalPayable]
        ]
            .map(
                ([label, value]) =>
                    `<div class="stat"><small>${label}</small><strong>${money(value)}</strong></div>`
            )
            .join('');
    });

    form.requestSubmit();
}
