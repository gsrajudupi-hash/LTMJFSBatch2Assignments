# SmartBank

## Problem Statement
Build a responsive, client-side banking portal for the fictional SmartBank using HTML, CSS, and JavaScript ES6/ES7.

## Objectives
- Demonstrate registration and login validation
- Manage account balances and transactions
- Provide fund transfers and transaction filtering
- Calculate loan EMI and profile information
- Persist application data using browser storage

## Technologies
HTML5, CSS3, JavaScript ES6/ES7, modules, localStorage, sessionStorage, Fetch API and JSON.

## Setup
Run the app from this folder through a local web server (modules and Fetch require HTTP):

```bash
cd BankingAssignment
npx serve .
```

Then open the displayed local URL. The project is organized into separate page files:
`index.html`, `login.html`, `register.html`, `dashboard.html`, `accounts.html`,
`transfer.html`, `transactions.html`, `loan.html`, and `profile.html`.

## Default Login
Use `demo` / `demo123` for Aarav Sharma or `meera` / `meera123` for Meera Kapoor. All data is fictional and stays in the current browser.

## Pages and Features
- `index.html`: responsive navigation, about/contact sections, and service cards rendered from JavaScript.
- `register.html` / `login.html`: customer validation, account creation, show-password control, and session-based authentication.
- `dashboard.html` / `accounts.html`: calculated account summaries, recent activity, balance visibility, deposits, and withdrawals.
- `transfer.html`: beneficiary verification, transfer limits, confirmation, and paired transfer records.
- `transactions.html`: type, date, ID/text, and amount filters, four sorting options, and transaction analytics.
- `loan.html` / `profile.html`: EMI, interest and payable calculations; validated profile edits.

## JavaScript Concepts Demonstrated
ES modules (`app.js`, `storage.js`, `models.js`), `Customer` and `Account` classes, `const`/`let`, arrow functions, template literals, destructuring, spread and rest syntax, default parameters, `map`, `filter`, `reduce`, `find`, `sort`, Promises, async/await, Fetch API, JSON, localStorage, sessionStorage, DOM rendering, event listeners, validation, and exception handling.

## Sample Test Cases
Run these checks in a fresh browser profile, or clear the `smartbank_*` localStorage keys to reset the demo. Sample balances start at INR 85,000 and INR 125,000; the seeded opening balance and sample transactions reconcile.

| Test | Steps | Expected result | Result |
|---|---|---|---|
| Login and session | Log in with `demo` / `demo123`, then open Dashboard | Dashboard shows Aarav's `SB100001` account; protected links appear | Pass |
| Registration validation | Submit the registration form with missing values | Inline errors appear; no account is created | Pass |
| Registration success | Submit valid details for a new customer | Customer and account are saved; account number is generated | Pass |
| Deposit | Deposit ₹500 to `SB100001` | Balance increases by ₹500 and a credit transaction is recorded | Pass |
| Withdrawal limit | Withdraw more than the available balance | An insufficient-balance error appears; balance is unchanged | Pass |
| Transfer | Transfer ₹1,000 from Aarav to Meera's `SB100002` using NEFT, review, then confirm | Both account balances and transfer histories update | Pass |
| Transaction filtering | Filter by amount range and transaction ID; change sort order | Matching rows and calculated analytics update | Pass |
| Loan EMI | Calculate ₹500,000 at 10% for 5 years | Monthly EMI is about ₹10,623.52; interest and total payable are shown | Pass |
| Theme persistence | Toggle dark mode and refresh | Selected theme remains active | Pass |

## Screenshots
See `screenshots/` for the home page, dashboard and accounts page captures.

## Submission Status
Project files, test cases and screenshots are included. GitHub publishing is not required for this submission.

## Client-Side Demo Notice
This is a browser-only teaching simulation, not a banking service. Passwords and account data are stored locally for demonstration and must not be real credentials or financial information.
