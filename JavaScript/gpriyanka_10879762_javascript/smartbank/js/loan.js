// loan.js – EMI calculator (uses ES7 exponent operator ** and default parameters)

import { notify, formatINR } from './app.js';

// Default interest rates per loan type
const LOAN_RATES = {
  'Personal Loan': 11.5,
  'Home Loan': 8.4,
  'Car Loan': 9.2,
  'Education Loan': 10.0
};

// EMI = P × R × (1 + R)^N / ((1 + R)^N − 1)
export const calculateEMI = (principal, annualRate, years = 1) => {
  const monthlyRate = annualRate / 12 / 100;
  const months = Math.round(years * 12);
  if (monthlyRate === 0) {
    return { emi: principal / months, totalInterest: 0, totalPayable: principal, months };
  }
  const factor = (1 + monthlyRate) ** months;
  const emi = (principal * monthlyRate * factor) / (factor - 1);
  const totalPayable = emi * months;
  return { emi, totalInterest: totalPayable - principal, totalPayable, months };
};

const initLoanCalculator = () => {
  const form = document.getElementById('loanForm');
  if (!form) return;

  // Auto-fill default rate when loan type changes
  form.loanType.addEventListener('change', () => {
    form.interestRate.value = LOAN_RATES[form.loanType.value] ?? '';
  });
  form.interestRate.value = LOAN_RATES[form.loanType.value];

  form.addEventListener('submit', (event) => {
    event.preventDefault();
    try {
      const principal = parseFloat(form.loanAmount.value);
      const rate = parseFloat(form.interestRate.value);
      const years = parseFloat(form.tenure.value);

      if (!(principal > 0)) throw new Error('Loan amount must be greater than zero');
      if (!(rate >= 0)) throw new Error('Enter a valid interest rate');
      if (!(years > 0)) throw new Error('Tenure must be greater than zero');

      const { emi, totalInterest, totalPayable, months } = calculateEMI(principal, rate, years);

      const result = document.getElementById('loanResult');
      result.hidden = false;
      result.innerHTML = `
        <h3>${form.loanType.value} – Repayment Summary</h3>
        <div class="stat-grid">
          <div class="stat-card"><span class="stat-label">Monthly EMI</span><span class="stat-value accent">${formatINR(emi)}</span></div>
          <div class="stat-card"><span class="stat-label">Total Interest</span><span class="stat-value debit">${formatINR(totalInterest)}</span></div>
          <div class="stat-card"><span class="stat-label">Total Payable</span><span class="stat-value">${formatINR(totalPayable)}</span></div>
          <div class="stat-card"><span class="stat-label">Tenure</span><span class="stat-value">${months} months</span></div>
        </div>`;
      notify('EMI calculated successfully.', 'success');
    } catch (error) {
      notify(error.message, 'error');
    }
  });
};

document.addEventListener('DOMContentLoaded', initLoanCalculator);
