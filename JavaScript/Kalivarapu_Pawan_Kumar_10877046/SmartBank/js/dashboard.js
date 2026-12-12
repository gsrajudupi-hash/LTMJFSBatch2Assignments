import { createAccount } from "./accounts.js";
import Transaction from "./Transaction.js";

// ==========================================
// DOM ELEMENTS
// ==========================================

const accountSelect = document.getElementById("accountSelect");

const createAccountForm =
    document.getElementById("createAccountForm");

const depositForm = document.getElementById("depositForm");

const withdrawForm = document.getElementById("withdrawForm");

const operationResult =
    document.getElementById("operationResult");

const accountResult =
    document.getElementById("accountResult");

const logoutBtn =
    document.getElementById("logoutBtn");


// ==========================================
// SESSION VALIDATION
// ==========================================

const loggedInCustomerId =
    sessionStorage.getItem("loggedInCustomerId");

let currentCustomer = null;

if (!loggedInCustomerId) {

    window.location.replace("./login.html");

} else {

    const customers = JSON.parse(
        localStorage.getItem("customers") || "[]"
    );

    currentCustomer = customers.find(
        customer =>
            String(customer.customerId) === loggedInCustomerId
    );

    if (!currentCustomer) {

        sessionStorage.removeItem("loggedInCustomerId");

        window.location.replace("./login.html");

    } else {

        document.getElementById("customerName").textContent =
            currentCustomer.name;

        initializeDashboard();
    }
}


// ==========================================
// INITIALIZE DASHBOARD
// ==========================================

function initializeDashboard() {

    loadCustomerAccounts();

    // Account selection
    accountSelect.addEventListener("change", function () {

        displaySelectedAccount();

    });

    // Create account
    createAccountForm.addEventListener(
        "submit",
        handleAccountCreation
    );

    // Deposit
    depositForm.addEventListener(
        "submit",
        handleDeposit
    );

    // Withdrawal
    withdrawForm.addEventListener(
        "submit",
        handleWithdrawal
    );

    document.getElementById("transferForm")
    .addEventListener("submit", handleFundTransfer);
}


// ==========================================
// LOAD CUSTOMER ACCOUNTS
// ==========================================

function loadCustomerAccounts(preferredAccountNumber = null) {

    const accounts = JSON.parse(
        localStorage.getItem("accounts") || "[]"
    );

    const customerAccounts = accounts.filter(
        account =>
            String(account.customerId) === loggedInCustomerId
    );

    // Clear existing options
    accountSelect.innerHTML = "";

    // Default option
    const defaultOption = document.createElement("option");

    defaultOption.value = "";
    defaultOption.textContent = "Select an account";

    accountSelect.appendChild(defaultOption);

    // Add customer accounts
    customerAccounts.forEach(account => {

        const option = document.createElement("option");

        option.value = String(account.accountNumber);

        option.textContent =
            `${account.accountType} - ${account.accountNumber}`;

        accountSelect.appendChild(option);
    });

    // No accounts
    if (customerAccounts.length === 0) {

        accountSelect.value = "";

        displaySelectedAccount();

        return;
    }

    // Check preferred account
    const preferredAccount = customerAccounts.find(
        account =>
            String(account.accountNumber) ===
            String(preferredAccountNumber)
    );

    // Select preferred account or first account
    accountSelect.value = preferredAccount
        ? String(preferredAccount.accountNumber)
        : String(customerAccounts[0].accountNumber);

    displaySelectedAccount();
}


// ==========================================
// DISPLAY SELECTED ACCOUNT
// ==========================================

function displaySelectedAccount() {

    const selectedAccountNumber = accountSelect.value;

    const accounts = JSON.parse(
        localStorage.getItem("accounts") || "[]"
    );

    const account = accounts.find(
        account =>
            String(account.accountNumber) === selectedAccountNumber &&
            String(account.customerId) === loggedInCustomerId
    );

    // No account selected
    if (!account) {

        document.getElementById("accountNumber").textContent =
            "No account selected";

        document.getElementById("availableBalance").textContent =
            "₹0.00";

        document.getElementById(
            "operationAccountNumber"
        ).textContent = "None";

        loadTransactionHistory();
        return;
    }

    // Display account number
    document.getElementById("accountNumber").textContent =
        account.accountNumber;

    // Display available balance
    document.getElementById("availableBalance").textContent =
        `₹${Number(account.balance).toFixed(2)}`;

    // Display account for banking operations
    document.getElementById(
        "operationAccountNumber"
    ).textContent = account.accountNumber;

    loadTransactionHistory();
}


// ==========================================
// CREATE BANK ACCOUNT
// ==========================================

function handleAccountCreation(event) {

    event.preventDefault();

    const accountType =
        document.getElementById("accountType").value;

    const initialBalanceInput =
        document.getElementById("initialBalance").value;

    const initialBalance = Number(initialBalanceInput);

    // Validate account type
    if (!["SAVINGS", "CURRENT"].includes(accountType)) {

        showAccountMessage(
            "Please select a valid account type.",
            false
        );

        return;
    }

    // Validate initial balance
    if (
        initialBalanceInput.trim() === "" ||
        !Number.isFinite(initialBalance) ||
        initialBalance < 0
    ) {

        showAccountMessage(
            "Please enter a valid initial balance.",
            false
        );

        return;
    }

    // Create account
    const account = createAccount(
        loggedInCustomerId,
        accountType,
        roundAmount(initialBalance)
    );

    showAccountMessage(
        `Account ${account.accountNumber} created successfully!`,
        true
    );

    // Select newly created account
    loadCustomerAccounts(account.accountNumber);

    createAccountForm.reset();
}


// ==========================================
// PERFORM BANKING OPERATION
// ==========================================

function performBankingOperation(type, amount) {

    const selectedAccountNumber = accountSelect.value;

    // Validate account selection
    if (!selectedAccountNumber) {

        throw new Error("Please select an account first.");
    }

    // Validate amount
    if (!Number.isFinite(amount) || amount <= 0) {

        throw new Error("Amount must be greater than zero.");
    }

    amount = roundAmount(amount);

    if (amount <= 0) {
        throw new Error("Amount must be at least ₹0.01.");
    }

    // Retrieve accounts
    const accounts = JSON.parse(
        localStorage.getItem("accounts") || "[]"
    );

    // Find selected account
    const account = accounts.find(
        account =>
            String(account.accountNumber) === selectedAccountNumber &&
            String(account.customerId) === loggedInCustomerId
    );

    if (!account) {

        throw new Error("Account not found.");
    }

    // Validate account status
    if (account.status !== "ACTIVE") {

        throw new Error("Account is not active.");
    }

    const currentBalance = Number(account.balance);

    if (!Number.isFinite(currentBalance)) {
        throw new Error("Invalid account balance.");
    }

    // Deposit
    if (type === "DEPOSIT") {

        account.balance = roundAmount(
            currentBalance + amount
        );

    }

    // Withdrawal
    else if (type === "WITHDRAWAL") {

        if (currentBalance < amount) {

            throw new Error("Insufficient balance.");
        }

        account.balance = roundAmount(
            currentBalance - amount
        );

    }

    // Invalid operation
    else {

        throw new Error("Invalid banking operation.");
    }

    // Save updated accounts
    localStorage.setItem(
        "accounts",
        JSON.stringify(accounts)
    );

    recordTransaction(
    account.accountNumber,
    type,
    amount,
    type === "DEPOSIT"
        ? "Money deposited"
        : "Money withdrawn"
);

    // Refresh displayed balance
    displaySelectedAccount();

    return account;
}


// ==========================================
// DEPOSIT
// ==========================================

function handleDeposit(event) {

    event.preventDefault();

    const amountInput =
        document.getElementById("depositAmount").value;

    const amount = Number(amountInput);

    try {

        if (amountInput.trim() === "") {
            throw new Error("Please enter a deposit amount.");
        }

        const account = performBankingOperation(
            "DEPOSIT",
            amount
        );

        showOperationMessage(
            `₹${roundAmount(amount).toFixed(2)} deposited successfully into account ${account.accountNumber}.`,
            true
        );

        depositForm.reset();

    } catch (error) {

        showOperationMessage(error.message, false);
    }
}


// ==========================================
// WITHDRAWAL
// ==========================================

function handleWithdrawal(event) {

    event.preventDefault();

    const amountInput =
        document.getElementById("withdrawAmount").value;

    const amount = Number(amountInput);

    try {

        if (amountInput.trim() === "") {
            throw new Error("Please enter a withdrawal amount.");
        }

        const account = performBankingOperation(
            "WITHDRAWAL",
            amount
        );

        showOperationMessage(
            `₹${roundAmount(amount).toFixed(2)} withdrawn successfully from account ${account.accountNumber}.`,
            true
        );

        withdrawForm.reset();

    } catch (error) {

        showOperationMessage(error.message, false);
    }
}


// ==========================================
// ACCOUNT MESSAGE
// ==========================================

function showAccountMessage(message, success) {

    accountResult.textContent = message;

    accountResult.style.color =
        success ? "green" : "red";
}


// ==========================================
// OPERATION MESSAGE
// ==========================================

function showOperationMessage(message, success) {

    operationResult.textContent = message;

    operationResult.style.color =
        success ? "green" : "red";
}


// ==========================================
// ROUND MONETARY AMOUNTS
// ==========================================

function roundAmount(amount) {

    return Math.round(
        (amount + Number.EPSILON) * 100
    ) / 100;
}


// ==========================================
// LOGOUT
// ==========================================

logoutBtn.addEventListener("click", function () {

    sessionStorage.removeItem("loggedInCustomerId");

    window.location.replace("./login.html");
});

function recordTransaction(accountNumber, type, amount, description) {

    const transactions = JSON.parse(
        localStorage.getItem("transactions") || "[]"
    );

    const transaction = new Transaction(
        crypto.randomUUID(),
        accountNumber,
        type,
        amount,
        description,
        new Date().toISOString()
    );

    transactions.push(transaction);

    localStorage.setItem(
        "transactions",
        JSON.stringify(transactions)
    );

    return transaction;
}


function loadTransactionHistory() {

    const selectedAccountNumber = accountSelect.value;

    const transactions = JSON.parse(
        localStorage.getItem("transactions") || "[]"
    );

    // Only transactions for selected account
    const accountTransactions = transactions.filter(
        transaction =>
            String(transaction.accountNumber) === selectedAccountNumber
    );

    // Calculate total deposits
    const totalDeposits = accountTransactions
        .filter(t => t.transactionType === "DEPOSIT")
        .reduce((sum, t) => sum + Number(t.amount), 0);

    // Calculate total withdrawals
    const totalWithdrawals = accountTransactions
        .filter(t => t.transactionType === "WITHDRAWAL")
        .reduce((sum, t) => sum + Number(t.amount), 0);

    // Total number of transactions
    const transactionCount = accountTransactions.length;

    // Update summary cards
    document.getElementById("totalDeposits").textContent =
        `₹${totalDeposits.toFixed(2)}`;

    document.getElementById("totalWithdrawals").textContent =
        `₹${totalWithdrawals.toFixed(2)}`;

    document.getElementById("totalTransactions").textContent =
        transactionCount;

    // Display recent transactions
    const recentTransactionsBody =
        document.getElementById("recentTransactionsBody");

    recentTransactionsBody.innerHTML = "";

    const recentTransactions = [...accountTransactions]
        .sort((a, b) =>
            new Date(b.transactionDate) - new Date(a.transactionDate)
        )
        .slice(0, 5);

    if (recentTransactions.length === 0) {

        const row = document.createElement("tr");
        const cell = document.createElement("td");

        cell.colSpan = 4;
        cell.textContent = "No transactions available";

        row.appendChild(cell);
        recentTransactionsBody.appendChild(row);

        return;
    }

    recentTransactions.forEach(transaction => {

        const row = document.createElement("tr");

        const values = [
            new Date(transaction.transactionDate).toLocaleString(),
            transaction.transactionType,
            transaction.description,
            `₹${Number(transaction.amount).toFixed(2)}`
        ];

        values.forEach(value => {

            const cell = document.createElement("td");
            cell.textContent = value;

            row.appendChild(cell);
        });

        recentTransactionsBody.appendChild(row);
    });
}

function handleFundTransfer(event) {

    event.preventDefault();

    const sourceAccountNumber = accountSelect.value;

    const targetAccountNumber =
        document.getElementById("targetAccount").value.trim();

    const amountInput =
        document.getElementById("transferAmount").value;

    const amount = Number(amountInput);

    const transferResult =
        document.getElementById("transferResult");

    try {

        // Validate account numbers
        if (!sourceAccountNumber) {
            throw new Error("Please select a source account.");
        }

        if (!targetAccountNumber) {
            throw new Error("Enter beneficiary account number.");
        }

        if (sourceAccountNumber === targetAccountNumber) {
            throw new Error(
                "Source and beneficiary accounts cannot be the same."
            );
        }

        // Validate amount
        if (
            amountInput.trim() === "" ||
            !Number.isFinite(amount) ||
            amount <= 0
        ) {
            throw new Error("Enter a valid transfer amount.");
        }

        const transferAmount = roundAmount(amount);

        if (transferAmount <= 0) {
            throw new Error("Minimum transfer amount is ₹0.01.");
        }

        // Retrieve accounts
        const accounts = JSON.parse(
            localStorage.getItem("accounts") || "[]"
        );

        // Find source account belonging to logged-in customer
        const sourceAccount = accounts.find(
            account =>
                String(account.accountNumber) === sourceAccountNumber &&
                String(account.customerId) === loggedInCustomerId
        );

        // Find beneficiary account
        const targetAccount = accounts.find(
            account =>
                String(account.accountNumber) === targetAccountNumber
        );

        if (!sourceAccount) {
            throw new Error("Source account not found.");
        }

        if (!targetAccount) {
            throw new Error("Beneficiary account not found.");
        }

        if (
            sourceAccount.status !== "ACTIVE" ||
            targetAccount.status !== "ACTIVE"
        ) {
            throw new Error("Both accounts must be active.");
        }

        // Check available balance
        if (Number(sourceAccount.balance) < transferAmount) {
            throw new Error("Insufficient balance for transfer.");
        }

        // Debit source
        sourceAccount.balance = roundAmount(
            Number(sourceAccount.balance) - transferAmount
        );

        // Credit target
        targetAccount.balance = roundAmount(
            Number(targetAccount.balance) + transferAmount
        );

        // Save both balances together
        localStorage.setItem(
            "accounts",
            JSON.stringify(accounts)
        );

        // Record outgoing transfer
        recordTransaction(
            sourceAccountNumber,
            "TRANSFER_OUT",
            transferAmount,
            `Transfer to account ${targetAccountNumber}`
        );

        // Record incoming transfer
        recordTransaction(
            targetAccountNumber,
            "TRANSFER_IN",
            transferAmount,
            `Transfer from account ${sourceAccountNumber}`
        );

        // Refresh dashboard
        displaySelectedAccount();

        transferResult.textContent =
            `₹${transferAmount.toFixed(2)} transferred successfully to ${targetAccountNumber}.`;

        transferResult.style.color = "green";

        document.getElementById("transferForm").reset();

    } catch (error) {

        transferResult.textContent = error.message;
        transferResult.style.color = "red";
    }
}
