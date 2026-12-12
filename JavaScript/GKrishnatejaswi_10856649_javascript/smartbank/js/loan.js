// loan.js - Loan EMI Calculator

export const calculateEMI = (principal, annualRate, tenureMonths) => {
  const P = principal;
  const R = annualRate / 12 / 100;
  const N = tenureMonths;

  if (R === 0) {
    return {
      emi: P / N,
      totalInterest: 0,
      totalPayable: P
    };
  }

  const emi = (P * R * Math.pow(1 + R, N)) / (Math.pow(1 + R, N) - 1);
  const totalPayable = emi * N;
  const totalInterest = totalPayable - P;

  return {
    emi: Math.round(emi * 100) / 100,
    totalInterest: Math.round(totalInterest * 100) / 100,
    totalPayable: Math.round(totalPayable * 100) / 100
  };
};

export const LOAN_TYPES = {
  "Personal Loan": 12,
  "Home Loan": 8.5,
  "Car Loan": 9.5,
  "Education Loan": 10
};