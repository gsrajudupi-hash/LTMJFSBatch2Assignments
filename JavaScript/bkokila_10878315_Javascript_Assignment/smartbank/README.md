# SmartBank: JavaScript ES6/ES7 Banking Website

Responsive educational banking simulation using only HTML5, CSS3 and JavaScript ES6/ES7. No backend or frameworks.

## Problem statement and objectives
Build a fictional digital banking portal demonstrating registration, login, account operations, fund transfers, transaction analysis, EMI calculations, client-side persistence and responsive design.

## Run
1. Extract this ZIP, preserving folders.
2. Open a terminal inside `smartbank/`.
3. Run `python -m http.server 8000` (or use VS Code Live Server).
4. Visit `http://localhost:8000/`.
5. Register with **fictional** information and a demo password (8+ characters), then log in.
6. To test a transfer, register a second account in the same browser (log out first), then use its account number and exact full name as beneficiary.

A local server is recommended because JavaScript ES modules and Fetch API may be blocked when opening HTML via `file://`.

## Pages
- `index.html`: landing page, service cards, about and contact
- `register.html`: validated customer onboarding
- `login.html`: session login
- `dashboard.html`: dynamic balance and activity overview
- `accounts.html`: account details, deposits and withdrawals
- `transfer.html`: verified beneficiary and confirmation workflow
- `transactions.html`: search, filters, sorting and summary
- `loan.html`: EMI calculator
- `profile.html`: editable contact information

## Folder structure
```
smartbank/
  index.html login.html register.html dashboard.html accounts.html
  transfer.html transactions.html loan.html profile.html
  css/style.css css/dashboard.css
  js/app.js js/auth.js js/customer.js js/account.js js/transaction.js
  js/transfer.js js/loan.js js/storage.js js/api.js
  data/customers.json
  README.md
```

## ES6/ES7 concepts
Modules/import/export, classes, let/const, arrow functions, template literals, destructuring, spread, default parameters, map/filter/reduce/find/sort, Promises, async/await, Fetch API, JSON, DOM events, form validation, exception handling, localStorage and sessionStorage.

## Sample tests
| Test | Expected result |
|---|---|
| Register with deposit below ₹1,000 | Validation error |
| Register with mismatched passwords | Validation error |
| Login with correct credentials | Dashboard opens |
| Withdraw more than balance | Insufficient balance error |
| Deposit ₹500 | Balance and history update |
| Transfer to nonexistent account | Beneficiary error |
| Transfer to registered beneficiary | Confirmation, debit and credit records |
| Loan ₹120,000 at 0% for 1 year | EMI ₹10,000 |
| Refresh after transaction | Data persists |
| Logout and visit dashboard | Redirect to login |

## Safety and limitations
**Demonstration only.** Credentials are stored in browser localStorage in plain text, which is NOT secure. Never enter real credentials or personal information. There is no backend, encryption, server validation, fraud protection or actual banking connectivity. Transfers work only between accounts created in the same browser storage. Browser storage can be cleared to reset the demo. The `data/customers.json` file contains illustrative public data only and is loaded via Fetch API; it is not used for login.

## Submission
Capture screenshots locally from home, registration, dashboard, transfer, transactions and loan pages. Upload the extracted `smartbank/` folder to your own GitHub repository.
