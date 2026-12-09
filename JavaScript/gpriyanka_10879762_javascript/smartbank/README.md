# SmartBank – Banking Website (JavaScript ES6/ES7 Assignment)

A responsive, interactive **client-side banking simulation** for a fictional bank, *SmartBank*.
Built with pure **HTML5, CSS3 and JavaScript ES6/ES7** — no backend, no frameworks.

> ⚠️ This is a learning project. No real banking transactions or sensitive customer data are involved.

## Problem Statement

SmartBank needs a digital banking portal where customers can register, log in, view account
information, perform simulated banking operations (deposit, withdrawal, fund transfer), review
transaction history and calculate loan EMIs — entirely in the browser using modern JavaScript.

## Objectives

- Demonstrate practical ES6/ES7 client-side scripting in a realistic banking scenario.
- Use `localStorage` for persistent data and `sessionStorage` for the logged-in session.
- Build modular code with ES6 `import`/`export`, classes, promises and the Fetch API.
- Render all dynamic content (service cards, dashboards, transaction tables) via DOM manipulation.

## Technologies

- HTML5, CSS3 (custom properties, grid, flexbox, responsive design)
- JavaScript ES6/ES7 (modules, classes, arrow functions, template literals, destructuring,
  spread/rest, default parameters, array methods, `**` operator, `includes()`)
- Promises, `async`/`await`, Fetch API
- Local Storage & Session Storage, JSON

## Project Structure

```
smartbank/
├── index.html          # Home (hero, about, dynamic service cards, loans, contact)
├── login.html          # Login with show/hide password
├── register.html       # Customer registration with full validation
├── dashboard.html      # Account summary + recent transactions (protected)
├── accounts.html       # Accounts list, deposit & withdrawal (protected)
├── transfer.html       # Fund transfer with confirmation screen (protected)
├── transactions.html   # Searchable/filterable/sortable history + stats (protected)
├── loan.html           # EMI calculator (Personal/Home/Car/Education)
├── profile.html        # View & update profile (protected)
├── css/
│   ├── style.css       # Global styles + light/dark theme variables
│   └── dashboard.css   # Dashboard / banking page styles
├── js/
│   ├── app.js          # Shared UI: theme, nav, notifications, service cards, dashboard
│   ├── auth.js         # Registration, login, session management
│   ├── customer.js     # Customer class, validators, profile page
│   ├── account.js      # Account class, deposit/withdraw, accounts page
│   ├── transaction.js  # Transaction IDs, records, history page (filters/sort/stats)
│   ├── transfer.js     # Fund transfer flow with limits & confirmation
│   ├── loan.js         # EMI calculation (uses ** exponent operator)
│   ├── storage.js      # localStorage / sessionStorage wrappers
│   └── api.js          # Fetch API seeding + promise-based account verification
└── data/
    └── customers.json  # Sample customers, accounts, transactions (seed data)
```

## Setup Instructions

ES6 modules and the Fetch API require the site to be served over HTTP (not opened via `file://`).

**Option 1 – VS Code Live Server:** right-click `index.html` → *Open with Live Server*.

**Option 2 – Python:**
```bash
cd smartbank
python -m http.server 8000
# open http://localhost:8000
```

**Option 3 – Node:**
```bash
npx serve smartbank
```

### Demo Credentials (loaded from `data/customers.json`)

| Username | Password  | Account    |
|----------|-----------|------------|
| `john`   | `john@123`  | SB100001 |
| `priya`  | `priya@123` | SB100002 |

Or register a new customer — an account number (e.g. `SB100003`) is generated automatically.

## Page Descriptions

| Page | Description |
|------|-------------|
| Home | Bank branding, nav, hero and 8 service cards generated dynamically with `map()` + template literals. |
| Register | Validates required fields, email, 10-digit mobile, 6-digit PIN, password length & match, min deposit ₹500 and age ≥ 18 — without page refresh. |
| Login | Client-side validation, show/hide password, simulated async verification, stores user in `sessionStorage`, redirects to dashboard. |
| Dashboard | Dynamically computed balance, total deposits/withdrawals (via `filter` + `reduce`), transaction count and 5 most recent transactions. |
| Accounts | Account cards with hide/show balance toggle; deposit & withdrawal forms that update balances, create transaction records and persist to `localStorage`. |
| Transfer | From-account, beneficiary, amount, IMPS/NEFT/RTGS limits, promise-based beneficiary verification and a confirmation screen before execution. |
| Transactions | Table with search, type/date/amount filters, 4 sort orders and stats (credits, debits, transfers, average, highest, lowest) via `reduce()`. |
| Loan | EMI calculator using `EMI = P·R·(1+R)^N / ((1+R)^N − 1)` showing EMI, total interest and total payable. |
| Profile | Displays customer details and allows validated updates to contact fields. |

## JavaScript Concepts Demonstrated

| Concept | Where |
|---------|-------|
| `let` / `const` | All modules |
| Arrow functions | All modules (e.g. `storage.js`, `app.js`) |
| Template literals | Dynamic HTML rendering in `app.js`, `transaction.js`, `account.js` |
| Destructuring | `api.js` (`initData`), `Account.from()`, `calculateEMI` result |
| Spread / Rest | `saveTransactions([...transactions, txn])`, `{ ...customer }`, `({ a, ...rest })` in `auth.js` |
| Default parameters | `delay(ms = 600)`, `Account` constructor, `calculateEMI(..., years = 1)` |
| `map()` / `filter()` / `reduce()` / `find()` / `sort()` | `transaction.js`, `app.js` (dashboard), `account.js` |
| ES6 Classes | `Customer` (customer.js), `Account` (account.js) |
| Modules (`import`/`export`) | All `js/*.js` files |
| Promises | `checkAccount()`, `delay()` in `api.js` |
| `async` / `await` | `initData()`, login, deposit/withdraw, transfer flow |
| Fetch API | `fetchSeedData()` (both `.then()` chain and `await`) |
| Local Storage | Customers, accounts, transactions, theme (`storage.js`) |
| Session Storage | `loggedInUser` (login/logout/page guards) |
| DOM manipulation | Dynamic cards, tables, stats, confirmation panel |
| Event handling | Forms, nav toggle, theme toggle, balance toggles, filters |
| Form validation | Registration, login, profile, transfer, loan |
| JSON | `JSON.parse` / `JSON.stringify` in storage; `customers.json` |
| Exception handling | `try`/`catch` + `throw` in storage, auth, account, transfer |
| ES7 (`**`, `includes()`) | `loan.js` EMI factor; array membership checks |

## E7 Challenge Features

- ✅ Unique transaction IDs: `TXN<yyyymmdd><4-digit sequence>` (e.g. `TXN202610020001`)
- ✅ Dynamic account numbers: `SB100001`, `SB100002`, …
- ✅ `reduce()` stats: total credits, debits, transfers, average, highest, lowest
- ✅ Sorting: newest, oldest, highest amount, lowest amount
- ✅ Light/Dark mode persisted in `localStorage`
- ✅ Responsive mobile navigation (hamburger toggle via JavaScript)

## Sample Test Cases

| # | Test | Steps | Expected Result |
|---|------|-------|-----------------|
| 1 | Registration validation | Submit empty form | Error list shown, no page refresh |
| 2 | Password mismatch | Register with different passwords | "Password and Confirm Password do not match" |
| 3 | Min deposit | Register with ₹100 deposit | "Minimum initial deposit is ₹500" |
| 4 | Successful login | Login `john` / `john@123` | Welcome toast → redirect to dashboard |
| 5 | Invalid login | Wrong password | "Invalid username or password" error toast |
| 6 | Protected page | Open `dashboard.html` without login | Redirect to `login.html` |
| 7 | Deposit | Deposit ₹1,000 | Balance increases, Credit transaction recorded, success toast |
| 8 | Over-withdrawal | Withdraw more than balance | "Insufficient balance" error, no change |
| 9 | Transfer to invalid account | Beneficiary `SB999999` | "Invalid beneficiary account" error |
| 10 | Valid transfer | `john` sends ₹2,000 IMPS to `SB100002` | Confirmation screen → debit + credit records created |
| 11 | RTGS minimum | RTGS transfer of ₹5,000 | "RTGS transfers require a minimum of ₹2,00,000" |
| 12 | Transaction filters | Filter type = Credit | Only credit rows displayed; stats update |
| 13 | EMI calculation | ₹5,00,000 @ 10% for 5 years | EMI ≈ ₹10,623.52 |
| 14 | Theme persistence | Toggle dark mode, reload | Dark theme remains |
| 15 | Logout | Click Logout | Session cleared → redirect to `login.html` |

## Screenshots

> Add screenshots of the completed pages here before submission (home, register, login,
> dashboard, accounts, transfer confirmation, transactions, loan calculator, profile,
> dark mode, mobile navigation).
