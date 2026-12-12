import Account from "./Account.js";

// Create a new account
export function createAccount(customerId, accountType, initialBalance) {

    const accounts = JSON.parse(
        localStorage.getItem("accounts") || "[]"
    );

    // Generate a unique account number
    let accountNumber;

    do {
        accountNumber = String(
            Math.floor(1000000000 + Math.random() * 9000000000)
        );
    } while (
        accounts.some(account => account.accountNumber === accountNumber)
    );

    // Create Account object
    const account = new Account(
        accountNumber,
        customerId,
        accountType,
        initialBalance,
        "ACTIVE"
    );

    // Add account to array
    accounts.push(account);

    // Save updated accounts
    localStorage.setItem(
        "accounts",
        JSON.stringify(accounts)
    );

    return account;
}