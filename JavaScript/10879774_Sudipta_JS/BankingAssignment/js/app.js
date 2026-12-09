import { Customer, Account } from "./models.js";
import { STORAGE_KEYS, getItem, setItem, seedStorage } from "./storage.js";

seedStorage();

const app = document.getElementById("app");
const toast = document.getElementById("toast");
const currentPage = document.body.dataset.page || "home";
let sampleCustomers = [];

function renderHeader() {
  const links = [
    ["Home", "index.html", false],
    ["About", "index.html#about", false],
    ["Services", "index.html#services", false],
    ["Dashboard", "dashboard.html", true],
    ["Accounts", "accounts.html", true],
    ["Transfer", "transfer.html", true],
    ["Transactions", "transactions.html", true],
    ["Loans", "loan.html", false],
    ["Contact", "index.html#contact", false],
    ["Profile", "profile.html", true]
  ];
  document.getElementById("siteHeader").innerHTML = `
    <header class="topbar">
      <button id="menuButton" class="menu-button" aria-label="Toggle navigation" aria-expanded="false">☰</button>
      <a class="brand" href="index.html"><span class="logo">S</span><span>SmartBank</span></a>
      <nav id="mainNav" class="nav" aria-label="Main navigation">
        ${links.map(([label, href, protectedLink]) => `
          <a href="${href}" ${protectedLink ? 'class="auth-link"' : ""}>${label}</a>
        `).join("")}
      </nav>
      <div class="header-actions">
        <button id="themeToggle" class="icon-button" title="Toggle theme" aria-label="Toggle light or dark theme">◐</button>
        <a id="loginLink" class="outline-button" href="login.html">Login</a>
        <a id="registerLink" class="primary-button" href="register.html">Register</a>
        <button id="logoutButton" class="danger-button hidden">Logout</button>
      </div>
    </header>`;
}

renderHeader();
const loggedInUser = () => sessionStorage.getItem("loggedInUser");

const formatCurrency = (amount) =>
  new Intl.NumberFormat("en-IN", { style: "currency", currency: "INR", maximumFractionDigits: 2 }).format(amount);
const sumAmounts = (...amounts) => amounts.reduce((total, amount) => total + Number(amount), 0);

const escapeHtml = (value = "") =>
  String(value).replace(/[&<>"']/g, (char) => ({ "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#039;" })[char]);

function notify(message, type = "success") {
  toast.textContent = message;
  toast.className = `toast show ${type}`;
  setTimeout(() => { toast.className = "toast"; }, 3200);
}

function generateId(prefix, storageKey) {
  const items = getItem(storageKey, []);
  return `${prefix}${String(items.length + 1).padStart(4, "0")}`;
}

function transactionId() {
  const date = new Date();
  const day = date.toISOString().slice(0, 10).replace(/-/g, "");
  const transactions = getItem(STORAGE_KEYS.transactions, []);
  const prefix = `TXN${day}`;
  let sequence = transactions.filter((item) => item.id.startsWith(prefix)).length + 1;
  let id = `${prefix}${String(sequence).padStart(4, "0")}`;
  while (transactions.some((item) => item.id === id)) {
    sequence += 1;
    id = `${prefix}${String(sequence).padStart(4, "0")}`;
  }
  return id;
}

function getCurrentCustomer() {
  const username = loggedInUser();
  return getItem(STORAGE_KEYS.customers, []).find((customer) => customer.username === username);
}

function getCurrentAccount() {
  const customer = getCurrentCustomer();
  if (!customer) return null;
  return getItem(STORAGE_KEYS.accounts, []).find((account) => account.customerId === customer.customerId);
}

function updateAuthUi() {
  const loggedIn = Boolean(loggedInUser());
  document.querySelectorAll(".auth-link").forEach((link) => { link.classList.toggle("hidden", !loggedIn); });
  document.getElementById("loginLink").classList.toggle("hidden", loggedIn);
  document.getElementById("registerLink").classList.toggle("hidden", loggedIn);
  document.getElementById("logoutButton").classList.toggle("hidden", !loggedIn);
}

const checkAccount = (accountNumber) =>
  new Promise((resolve, reject) => {
    setTimeout(() => {
      const account = getItem(STORAGE_KEYS.accounts, []).find((item) => item.accountNumber === accountNumber);
      account ? resolve(account) : reject(new Error("Account not found"));
    }, 600);
  });

async function verifyAccount(accountNumber) {
  try {
    return await checkAccount(accountNumber);
  } catch (error) {
    throw error;
  }
}

const services = [
  ["🏦", "Savings Account", "Grow your savings with secure everyday banking."],
  ["💳", "Current Account", "Flexible account solutions for businesses."],
  ["📈", "Fixed Deposit", "Higher returns through fixed-term deposits."],
  ["👤", "Personal Loan", "Quick personal finance with flexible tenure."],
  ["🏠", "Home Loan", "Make your dream home a reality."],
  ["🎓", "Education Loan", "Fund education goals at attractive rates."],
  ["💳", "Credit Card", "Rewarding purchases and convenient payments."],
  ["🌐", "Internet Banking", "Manage your money anytime, anywhere."]
];

function renderHome() {
  app.innerHTML = `
    <section class="hero">
      <div>
        <p>SMART DIGITAL BANKING</p>
        <h1>Banking that moves with you.</h1>
        <p>Manage accounts, transfer funds and plan loans from one secure, easy-to-use dashboard.</p>
        <div class="hero-actions">
          <a class="primary-button" href="register.html">Open an Account</a>
          <a class="outline-button" href="login.html">Customer Login</a>
        </div>
      </div>
      <div class="bank-panel">
        <span>SmartBank Digital</span>
        <strong>Always available.</strong>
        <p>Deposits • Transfers • Loans • Profile</p>
      </div>
    </section>
    <section class="container">
      <h2 id="about" class="section-title">Banking made for you</h2>
      <p class="section-copy">SmartBank is a fictional digital bank built to demonstrate convenient, secure client-side banking workflows.</p>
      <h2 id="services" class="section-title">Banking services</h2>
      <div class="service-grid">
        ${services.map(([icon, title, description]) => `
          <article class="service-card"><span>${icon}</span><h3>${title}</h3><p>${description}</p></article>
        `).join("")}
      </div>
      <section id="contact" class="card contact-card">
        <h2>Contact SmartBank</h2>
        <p>For this client-side demonstration, contact support at support@smartbank.example.</p>
        <p>Sample customer data loaded: <strong id="sampleCustomerCount">${sampleCustomers.length}</strong></p>
      </section>
    </section>`;
}

function field(name, label, type = "text", options = {}) {
  return `<div class="field ${options.full ? "full" : ""}">
    <label for="${name}">${label}</label>
    <${options.textarea ? "textarea" : "input"} id="${name}" name="${name}" type="${options.textarea ? "text" : type}"
      ${options.placeholder ? `placeholder="${options.placeholder}"` : ""}
      ${options.value ? `value="${escapeHtml(options.value)}"` : ""}
      ${options.rows ? `rows="${options.rows}"` : ""}>${options.textarea && options.value ? escapeHtml(options.value) : ""}${options.textarea ? "</textarea>" : ""}
    <small class="error" data-error="${name}"></small>
  </div>`;
}

function renderRegister() {
  app.innerHTML = `
    <div class="container auth-layout wide"><form id="registerForm" class="card" novalidate>
      <div class="page-title"><h1>Customer Registration</h1></div>
      <div class="form-grid">
        ${field("customerId", "Customer ID", "text", { value: generateId("CUST", STORAGE_KEYS.customers) })}
        ${field("firstName", "First Name")}
        ${field("lastName", "Last Name")}
        ${field("dob", "Date of Birth", "date")}
        <div class="field"><label for="gender">Gender</label><select id="gender"><option value="">Select</option><option>Male</option><option>Female</option><option>Other</option></select><small class="error" data-error="gender"></small></div>
        ${field("email", "Email", "email")}
        ${field("mobile", "Mobile Number", "tel")}
        ${field("address", "Address", "text", { full: true })}
        ${field("city", "City")}
        ${field("state", "State")}
        ${field("pinCode", "PIN Code")}
        <div class="field"><label for="accountType">Account Type</label><select id="accountType"><option>Savings</option><option>Current</option></select><small class="error" data-error="accountType"></small></div>
        ${field("initialDeposit", "Initial Deposit", "number", { value: "1000" })}
        ${field("username", "Username")}
        ${field("password", "Password", "password")}
        ${field("confirmPassword", "Confirm Password", "password")}
      </div>
      <div class="form-actions"><button type="submit" class="primary-button">Create Account</button></div>
    </form></div>`;

  document.getElementById("registerForm").addEventListener("submit", (event) => {
    event.preventDefault();
    const data = Object.fromEntries(new FormData(event.target).entries());
    const required = ["customerId", "firstName", "lastName", "dob", "gender", "email", "mobile", "address", "city", "state", "pinCode", "accountType", "initialDeposit", "username", "password", "confirmPassword"];
    let valid = true;
    document.querySelectorAll("[data-error]").forEach((item) => { item.textContent = ""; });
    const setError = (name, message) => { const element = document.querySelector(`[data-error="${name}"]`); if (element) element.textContent = message; valid = false; };

    required.forEach((name) => {
      if (!String(data[name] || document.getElementById(name)?.value || "").trim()) setError(name, "This field is required.");
    });
    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(document.getElementById("email").value)) setError("email", "Enter a valid email.");
    if (!/^\d{10}$/.test(document.getElementById("mobile").value)) setError("mobile", "Mobile must be 10 digits.");
    if (!/^\d{6}$/.test(document.getElementById("pinCode").value)) setError("pinCode", "PIN code must be 6 digits.");
    if (document.getElementById("password").value.length < 8) setError("password", "Password must be at least 8 characters.");
    if (document.getElementById("confirmPassword").value !== document.getElementById("password").value) setError("confirmPassword", "Passwords do not match.");
    const initialDeposit = Number(document.getElementById("initialDeposit").value);
    if (!Number.isFinite(initialDeposit) || initialDeposit < 1000) setError("initialDeposit", "Minimum initial deposit is ₹1,000.");
    if (!document.getElementById("dob").value) setError("dob", "Date of birth is required.");

    const username = document.getElementById("username").value.trim();
    if (getItem(STORAGE_KEYS.customers, []).some((customer) => customer.username === username)) setError("username", "Username already exists.");
    const customerId = document.getElementById("customerId").value.trim();
    if (getItem(STORAGE_KEYS.customers, []).some((customer) => customer.customerId === customerId)) setError("customerId", "Customer ID already exists.");
    const dateOfBirth = document.getElementById("dob").value;
    if (dateOfBirth && new Date(`${dateOfBirth}T00:00:00`) >= new Date(new Date().toDateString())) setError("dob", "Date of birth must be in the past.");
    if (!valid) return;

    const customer = new Customer({
      customerId,
      firstName: document.getElementById("firstName").value.trim(),
      lastName: document.getElementById("lastName").value.trim(),
      dob: document.getElementById("dob").value,
      gender: document.getElementById("gender").value,
      email: document.getElementById("email").value.trim(),
      mobile: document.getElementById("mobile").value.trim(),
      address: document.getElementById("address").value.trim(),
      city: document.getElementById("city").value.trim(),
      state: document.getElementById("state").value.trim(),
      pinCode: document.getElementById("pinCode").value.trim(),
      accountType: document.getElementById("accountType").value,
      username,
      password: document.getElementById("password").value
    });
    const customers = getItem(STORAGE_KEYS.customers, []);
    customers.push(customer);
    setItem(STORAGE_KEYS.customers, customers);
    const accounts = getItem(STORAGE_KEYS.accounts, []);
    const highestAccountNumber = accounts.reduce((highest, account) => {
      const number = Number(account.accountNumber.replace(/\D/g, ""));
      return Math.max(highest, number);
    }, 100000);
    const accountNumber = `SB${highestAccountNumber + 1}`;
    accounts.push(new Account(accountNumber, customer.accountType, initialDeposit, customerId));
    setItem(STORAGE_KEYS.accounts, accounts);
    const transactions = getItem(STORAGE_KEYS.transactions, []);
    transactions.unshift({ id: transactionId(), accountNumber, type: "Credit", description: "Initial deposit", amount: initialDeposit, date: new Date().toISOString(), balance: initialDeposit });
    setItem(STORAGE_KEYS.transactions, transactions);
    notify("Registration successful. Please log in.");
    location.href = "login.html";
  });
}

function renderLogin() {
  app.innerHTML = `
    <div class="container auth-layout"><form id="loginForm" class="card" novalidate>
      <div class="page-title"><h1>Customer Login</h1></div>
      ${field("loginUsername", "Username")}
      ${field("loginPassword", "Password", "password")}
      <label class="checkbox"><input id="showPassword" type="checkbox"> Show password</label>
      <div class="form-actions"><button type="submit" class="primary-button">Login</button></div>
    </form></div>`;

  document.getElementById("showPassword").addEventListener("change", (event) => {
    document.getElementById("loginPassword").type = event.target.checked ? "text" : "password";
  });
  document.getElementById("loginForm").addEventListener("submit", (event) => {
    event.preventDefault();
    const username = document.getElementById("loginUsername").value.trim();
    const password = document.getElementById("loginPassword").value;
    const customer = getItem(STORAGE_KEYS.customers, []).find((item) =>
      item.username === username && item.password === password);
    if (!customer) {
      notify("Invalid username or password.", "error");
      return;
    }
    sessionStorage.setItem("loggedInUser", username);
    notify(`Welcome, ${customer.firstName}!`);
    location.href = "dashboard.html";
  });
}

function requireLogin() {
  if (!loggedInUser() || !getCurrentCustomer()) {
    sessionStorage.removeItem("loggedInUser");
    location.replace("login.html");
    return false;
  }
  return true;
}

function renderDashboard() {
  if (!requireLogin()) return;
  const customer = getCurrentCustomer();
  const account = getCurrentAccount();
  if (!customer || !account) return;
  const transactions = getItem(STORAGE_KEYS.transactions, []).filter((item) => item.accountNumber === account.accountNumber);
  const credits = transactions.filter((item) => ["Credit", "Deposit", "Transfer In"].includes(item.type)).reduce((sum, item) => sum + Number(item.amount), 0);
  const debits = transactions.filter((item) => ["Debit", "Withdrawal", "Transfer Out"].includes(item.type)).reduce((sum, item) => sum + Number(item.amount), 0);
  const recent = [...transactions].sort((a, b) => new Date(b.date) - new Date(a.date)).slice(0, 5);
  app.innerHTML = `
    <div class="container">
      <div class="page-title"><div><p>Account overview</p><h1>Welcome, ${escapeHtml(customer.firstName)}</h1></div><button id="quickDeposit" class="primary-button">Quick Deposit</button></div>
      <div class="stats-grid">
        <div class="stat"><span>Available balance</span><strong>${formatCurrency(account.balance)}</strong></div>
        <div class="stat"><span>Total deposits</span><strong>${formatCurrency(credits)}</strong></div>
        <div class="stat"><span>Total withdrawals</span><strong>${formatCurrency(debits)}</strong></div>
        <div class="stat"><span>Transactions</span><strong>${transactions.length}</strong></div>
      </div>
      <div class="dashboard-grid">
        <div class="card"><h2>Recent transactions</h2>${transactionTable(recent)}</div>
        <div class="card"><h2>Account summary</h2><p><strong>${escapeHtml(customer.firstName)} ${escapeHtml(customer.lastName)}</strong></p><p>Account: ${account.accountNumber}</p><p>Type: ${account.type}</p><p>Status: ${account.status}</p></div>
      </div>
    </div>`;
  document.getElementById("quickDeposit").addEventListener("click", () => { location.href = "accounts.html#depositForm"; });
}

function transactionTable(rows) {
  if (!rows.length) return "<p>No transactions found.</p>";
  return `<div class="table-wrap"><table><thead><tr><th>Date</th><th>Transaction ID</th><th>Type</th><th>Description</th><th>Amount</th><th>Balance</th></tr></thead><tbody>
    ${rows.map((item) => `<tr><td>${new Date(item.date).toLocaleDateString("en-IN")}</td><td>${item.id}</td><td>${item.type}</td><td>${escapeHtml(item.description)}</td><td>${formatCurrency(item.amount)}</td><td>${formatCurrency(item.balance)}</td></tr>`).join("")}
  </tbody></table></div>`;
}

function renderAccounts() {
  if (!requireLogin()) return;
  const customer = getCurrentCustomer();
  const accounts = getItem(STORAGE_KEYS.accounts, []).filter((account) => account.customerId === customer.customerId);
  app.innerHTML = `
    <div class="container">
      <div class="page-title"><h1>Account Management</h1><button id="toggleBalances" class="outline-button">Hide Balances</button></div>
      <div class="account-grid">${accounts.map((account) => `
        <article class="card account-card"><span>${account.type} Account</span><div class="balance" data-balance>${formatCurrency(account.balance)}</div><p>Account number: ${account.accountNumber}</p><p>Status: ${account.status}</p></article>
      `).join("")}</div>
      <div class="dashboard-grid">
        <form id="depositForm" class="card"><h2>Deposit</h2>
          ${field("depositAccount", "Account Number", "text", { value: accounts[0]?.accountNumber || "" })}
          ${field("depositAmount", "Amount", "number")}
          <div class="field"><label for="depositType">Deposit Type</label><select id="depositType"><option>Cash</option><option>Cheque</option><option>Salary</option><option>Other</option></select></div>
          ${field("depositDescription", "Description")}
          <button type="submit" class="primary-button">Deposit</button>
        </form>
        <form id="withdrawForm" class="card"><h2>Withdrawal</h2>
          ${field("withdrawAccount", "Account Number", "text", { value: accounts[0]?.accountNumber || "" })}
          ${field("operationAmount", "Amount", "number")}
          ${field("withdrawDescription", "Description")}
          <button type="submit" class="danger-button">Withdraw</button>
        </form>
      </div>
    </div>`;

  document.getElementById("toggleBalances").addEventListener("click", (event) => {
    document.querySelectorAll("[data-balance]").forEach((element) => element.classList.toggle("balance-hidden"));
    event.target.textContent = event.target.textContent === "Hide Balances" ? "Show Balances" : "Hide Balances";
  });
  document.getElementById("depositForm").addEventListener("submit", (event) => {
    event.preventDefault();
    processDeposit();
  });
  document.getElementById("withdrawForm").addEventListener("submit", (event) => {
    event.preventDefault();
    processWithdrawal();
  });
}

async function processDeposit() {
  const accountNumber = document.getElementById("depositAccount").value.trim();
  const amount = Number(document.getElementById("depositAmount").value);
  try {
    await verifyAccount(accountNumber);
    if (accountNumber !== getCurrentAccount()?.accountNumber) throw new Error("You can only deposit into your own account.");
    if (!Number.isFinite(amount) || amount <= 0) throw new Error("Deposit amount must be greater than zero.");
    const accounts = getItem(STORAGE_KEYS.accounts, []);
    const account = accounts.find((item) => item.accountNumber === accountNumber);
    account.balance = Number(account.balance) + amount;
    setItem(STORAGE_KEYS.accounts, accounts);
    const description = document.getElementById("depositDescription").value.trim();
    const depositType = document.getElementById("depositType").value;
    addTransaction(accountNumber, "Credit", description ? `${depositType}: ${description}` : depositType, amount, account.balance);
    notify("Money deposited successfully.");
    renderAccounts();
  } catch (error) {
    notify(error.message, "error");
  }
}

async function processWithdrawal() {
  const accountNumber = document.getElementById("withdrawAccount").value.trim();
  const amount = Number(document.getElementById("operationAmount").value);
  try {
    await verifyAccount(accountNumber);
    if (accountNumber !== getCurrentAccount()?.accountNumber) throw new Error("You can only withdraw from your own account.");
    if (!Number.isFinite(amount) || amount <= 0) throw new Error("Withdrawal amount must be greater than zero.");
    const accounts = getItem(STORAGE_KEYS.accounts, []);
    const account = accounts.find((item) => item.accountNumber === accountNumber);
    if (amount > account.balance) throw new Error("Insufficient balance.");
    account.balance = Number(account.balance) - amount;
    setItem(STORAGE_KEYS.accounts, accounts);
    addTransaction(accountNumber, "Debit", document.getElementById("withdrawDescription").value || "Cash withdrawal", amount, account.balance);
    notify("Withdrawal completed successfully.");
    renderAccounts();
  } catch (error) {
    notify(error.message, "error");
  }
}

function addTransaction(accountNumber, type, description, amount, balance) {
  const transactions = getItem(STORAGE_KEYS.transactions, []);
  transactions.unshift({ id: transactionId(), accountNumber, type, description, amount, date: new Date().toISOString(), balance });
  setItem(STORAGE_KEYS.transactions, transactions);
}

function renderTransfer() {
  if (!requireLogin()) return;
  const account = getCurrentAccount();
  const beneficiaries = getItem(STORAGE_KEYS.beneficiaries, []);
  app.innerHTML = `
    <div class="container auth-layout wide"><form id="transferForm" class="card" novalidate>
      <div class="page-title"><h1>Fund Transfer</h1></div>
      <div class="form-grid">
        ${field("fromAccount", "From Account", "text", { value: account?.accountNumber || "" })}
        ${field("beneficiaryAccount", "Beneficiary Account")}
        ${field("beneficiaryName", "Beneficiary Name")}
        ${field("transferAmount", "Amount", "number")}
        <div class="field"><label for="transferType">Transfer Type</label><select id="transferType"><option>IMPS</option><option>NEFT</option><option>RTGS</option></select></div>
        ${field("remarks", "Remarks", "text", { full: true })}
      </div>
      <div id="transferConfirmation" class="hidden"></div>
      <div class="form-actions"><button type="button" id="reviewTransfer" class="primary-button">Review Transfer</button><button type="submit" id="confirmTransfer" class="primary-button hidden">Confirm Transfer</button></div>
    </form></div>`;

  document.getElementById("reviewTransfer").addEventListener("click", async () => {
    let source = getCurrentAccount();
    const beneficiaryAccount = document.getElementById("beneficiaryAccount").value.trim();
    const name = document.getElementById("beneficiaryName").value.trim();
    const amount = Number(document.getElementById("transferAmount").value);
    const transferType = document.getElementById("transferType").value;
    const remarks = document.getElementById("remarks").value.trim();
    if (!beneficiaryAccount || !name || !Number.isFinite(amount) || amount <= 0) {
      notify("Complete all transfer fields.", "warning");
      return;
    }
    try {
      const found = await verifyAccount(beneficiaryAccount);
      if (document.getElementById("beneficiaryAccount").value.trim() !== beneficiaryAccount ||
          document.getElementById("beneficiaryName").value.trim() !== name ||
          Number(document.getElementById("transferAmount").value) !== amount ||
          document.getElementById("transferType").value !== transferType) {
        throw new Error("Transfer details changed. Review the transfer again.");
      }
      source = getCurrentAccount();
      if (beneficiaryAccount === source?.accountNumber) throw new Error("Choose a different beneficiary account.");
      if (!source || source.accountNumber !== document.getElementById("fromAccount").value.trim()) throw new Error("Invalid source account.");
      if (amount > source.balance) throw new Error("Insufficient balance.");
      if (transferType === "RTGS" && amount < 200000) throw new Error("RTGS requires at least ₹2,00,000.");
      if (amount > 50000 && transferType === "IMPS") throw new Error("IMPS limit is ₹50,000.");
      const owner = getItem(STORAGE_KEYS.customers, []).find((item) => item.customerId === found.customerId);
      const verifiedName = `${owner?.firstName || ""} ${owner?.lastName || ""}`.trim();
      const savedBeneficiary = beneficiaries.find((item) => item.accountNumber === beneficiaryAccount);
      if (savedBeneficiary && savedBeneficiary.name !== verifiedName) throw new Error("Beneficiary name does not match the account.");
      if (name.toLowerCase() !== verifiedName.toLowerCase()) throw new Error("Beneficiary name does not match the account.");
      const panel = document.getElementById("transferConfirmation");
      panel.className = "confirmation";
      panel.innerHTML = `<strong>Confirm transfer</strong><p>To: ${escapeHtml(name)} (${beneficiaryAccount})</p><p>Amount: ${formatCurrency(amount)} via ${transferType}</p><p>Remarks: ${escapeHtml(remarks || "None")}</p>`;
      document.getElementById("confirmTransfer").classList.remove("hidden");
    } catch (error) {
      notify(error.message, "error");
    }
  });

  ["fromAccount", "beneficiaryAccount", "beneficiaryName", "transferAmount", "transferType", "remarks"].forEach((id) => {
    document.getElementById(id).addEventListener("input", invalidateConfirmation);
    document.getElementById(id).addEventListener("change", invalidateConfirmation);
  });

  function invalidateConfirmation() {
    document.getElementById("transferConfirmation").className = "hidden";
    document.getElementById("confirmTransfer").classList.add("hidden");
  }

  document.getElementById("transferForm").addEventListener("submit", (event) => {
    event.preventDefault();
    const source = getCurrentAccount();
    const beneficiaryAccount = document.getElementById("beneficiaryAccount").value.trim();
    const amount = Number(document.getElementById("transferAmount").value);
    if (!source || document.getElementById("confirmTransfer").classList.contains("hidden")) return;
    const type = document.getElementById("transferType").value;
    if (!Number.isFinite(amount) || amount <= 0 || beneficiaryAccount === source.accountNumber ||
        amount > source.balance || (type === "RTGS" && amount < 200000) ||
        (type === "IMPS" && amount > 50000)) {
      notify("Transfer details are no longer valid. Review the transfer again.", "error");
      return;
    }
    const accounts = getItem(STORAGE_KEYS.accounts, []);
    const sourceStored = accounts.find((item) => item.accountNumber === source.accountNumber);
    const beneficiary = accounts.find((item) => item.accountNumber === beneficiaryAccount);
    if (!sourceStored || !beneficiary) {
      notify("Source or beneficiary account is no longer available.", "error");
      return;
    }
    sourceStored.balance = Number(sourceStored.balance) - amount;
    beneficiary.balance = Number(beneficiary.balance) + amount;
    setItem(STORAGE_KEYS.accounts, accounts);
    const remarks = document.getElementById("remarks").value.trim();
    const memo = remarks ? ` - ${remarks}` : "";
    addTransaction(source.accountNumber, "Transfer Out", `Transfer to ${document.getElementById("beneficiaryName").value.trim()} (${type})${memo}`, amount, sourceStored.balance);
    addTransaction(beneficiaryAccount, "Transfer In", `Transfer from ${source.accountNumber}${memo}`, amount, beneficiary.balance);
    notify("Fund transfer completed.");
    location.href = "transactions.html";
  });
}

function renderTransactions() {
  if (!requireLogin()) return;
  const account = getCurrentAccount();
  let transactions = getItem(STORAGE_KEYS.transactions, []).filter((item) => item.accountNumber === account.accountNumber);
  app.innerHTML = `
    <div class="container">
      <div class="page-title"><h1>Transaction History</h1></div>
      <div class="card">
        <div class="filter-grid">
          ${field("transactionSearch", "Search")}
          ${field("transactionType", "Type")}
          ${field("transactionDate", "Date", "date")}
          ${field("minimumAmount", "Min amount", "number")}
          ${field("maximumAmount", "Max amount", "number")}
          <div class="field"><label for="transactionSort">Sort</label><select id="transactionSort"><option value="newest">Newest</option><option value="oldest">Oldest</option><option value="highest">Highest amount</option><option value="lowest">Lowest amount</option></select></div>
          <button id="filterTransactions" class="primary-button">Filter</button>
        </div>
        <div id="transactionAnalytics" class="stats-grid analytics-grid"></div>
        <div id="transactionTable">${transactionTable(transactions)}</div>
      </div>
    </div>`;

  document.getElementById("transactionSearch").addEventListener("input", applyFilters);
  document.getElementById("transactionType").addEventListener("input", applyFilters);
  document.getElementById("transactionDate").addEventListener("change", applyFilters);
  document.getElementById("minimumAmount").addEventListener("input", applyFilters);
  document.getElementById("maximumAmount").addEventListener("input", applyFilters);
  document.getElementById("transactionSort").addEventListener("change", applyFilters);
  document.getElementById("filterTransactions").addEventListener("click", applyFilters);

  function applyFilters() {
    const search = document.getElementById("transactionSearch").value.toLowerCase();
    const type = document.getElementById("transactionType").value.toLowerCase();
    const date = document.getElementById("transactionDate").value;
    const minAmount = Number(document.getElementById("minimumAmount").value);
    const maxAmount = Number(document.getElementById("maximumAmount").value);
    const sort = document.getElementById("transactionSort").value;
    let filtered = transactions
      .filter((item) => {
        const text = `${item.id} ${item.description} ${item.type} ${item.amount}`.toLowerCase();
        return (!search || text.includes(search)) &&
          (!type || item.type.toLowerCase().includes(type)) &&
          (!date || item.date.startsWith(date)) &&
          (!document.getElementById("minimumAmount").value || item.amount >= minAmount) &&
          (!document.getElementById("maximumAmount").value || item.amount <= maxAmount);
      });
    const sorters = {
      newest: (a, b) => new Date(b.date) - new Date(a.date),
      oldest: (a, b) => new Date(a.date) - new Date(b.date),
      highest: (a, b) => b.amount - a.amount,
      lowest: (a, b) => a.amount - b.amount
    };
    filtered = filtered.sort(sorters[sort]);
    const metrics = filtered.reduce((totals, item) => {
      totals.count += 1;
      if (["Credit", "Transfer In"].includes(item.type)) totals.credits += Number(item.amount);
      if (["Debit", "Withdrawal", "Transfer Out"].includes(item.type)) totals.debits += Number(item.amount);
      if (item.type.startsWith("Transfer")) totals.transfers += Number(item.amount);
      totals.highest = Math.max(totals.highest, Number(item.amount));
      totals.lowest = Math.min(totals.lowest, Number(item.amount));
      return totals;
    }, { count: 0, credits: 0, debits: 0, transfers: 0, highest: 0, lowest: Infinity });
    const average = metrics.count ? sumAmounts(...filtered.map(({ amount }) => amount)) / metrics.count : 0;
    document.getElementById("transactionAnalytics").innerHTML = [
      ["Credits", formatCurrency(metrics.credits)],
      ["Debits", formatCurrency(metrics.debits)],
      ["Transfers", formatCurrency(metrics.transfers)],
      ["Average", formatCurrency(average)],
      ["Highest", formatCurrency(metrics.highest)],
      ["Lowest", formatCurrency(metrics.count ? metrics.lowest : 0)]
    ].map(([label, value]) => `<div class="stat"><span>${label}</span><strong>${value}</strong></div>`).join("");
    document.getElementById("transactionTable").innerHTML = transactionTable(filtered);
  }

  applyFilters();
}

function renderLoan() {
  app.innerHTML = `
    <div class="container">
      <div class="page-title"><h1>Loan Calculator</h1></div>
      <div class="loan-layout">
        <form id="loanForm" class="card">
          <div class="field"><label for="loanType">Loan Type</label><select id="loanType"><option>Personal Loan</option><option>Home Loan</option><option>Car Loan</option><option>Education Loan</option></select></div>
          ${field("loanAmount", "Loan Amount", "number", { value: "500000" })}
          ${field("interestRate", "Interest Rate (% per year)", "number", { value: "10" })}
          ${field("loanTenure", "Loan Tenure (years)", "number", { value: "5" })}
          <button type="submit" class="primary-button">Calculate EMI</button>
        </form>
        <div class="card loan-output">
          <h2>Repayment Summary</h2>
          <p>Monthly EMI <strong id="monthlyEmi">₹0.00</strong></p>
          <p>Total Interest <strong id="totalInterest">₹0.00</strong></p>
          <p>Total Amount Payable <strong id="totalPayable">₹0.00</strong></p>
        </div>
      </div>
    </div>`;
  document.getElementById("loanForm").addEventListener("submit", (event) => {
    event.preventDefault();
    const principal = Number(document.getElementById("loanAmount").value);
    const annualRate = Number(document.getElementById("interestRate").value);
    const months = Number(document.getElementById("loanTenure").value) * 12;
    if (!Number.isFinite(principal) || principal <= 0 || !Number.isFinite(annualRate) ||
        annualRate < 0 || !Number.isFinite(months) || months <= 0) {
      notify("Enter valid loan details.", "warning");
      return;
    }
    const monthlyRate = annualRate / 12 / 100;
    const emi = monthlyRate === 0
      ? principal / months
      : principal * monthlyRate * Math.pow(1 + monthlyRate, months) / (Math.pow(1 + monthlyRate, months) - 1);
    const payable = emi * months;
    document.getElementById("monthlyEmi").textContent = formatCurrency(emi);
    document.getElementById("totalInterest").textContent = formatCurrency(payable - principal);
    document.getElementById("totalPayable").textContent = formatCurrency(payable);
  });
}

function renderProfile() {
  if (!requireLogin()) return;
  const customer = getCurrentCustomer();
  app.innerHTML = `
    <div class="container auth-layout wide"><form id="profileForm" class="card" novalidate>
      <div class="page-title"><h1>Profile Management</h1></div>
      <div class="form-grid">
        ${field("profileFirstName", "Customer Name", "text", { value: `${customer.firstName} ${customer.lastName}` })}
        ${field("profileEmail", "Email", "email", { value: customer.email })}
        ${field("profileMobile", "Mobile", "tel", { value: customer.mobile })}
        ${field("profileAddress", "Address", "text", { value: customer.address, full: true })}
        ${field("profileCity", "City", "text", { value: customer.city })}
        ${field("profileState", "State", "text", { value: customer.state })}
        ${field("profilePin", "PIN Code", "text", { value: customer.pinCode })}
      </div>
      <div class="form-actions"><button type="submit" class="primary-button">Save Changes</button></div>
    </form></div>`;

  document.getElementById("profileForm").addEventListener("submit", (event) => {
    event.preventDefault();
    const email = document.getElementById("profileEmail").value.trim();
    const mobile = document.getElementById("profileMobile").value.trim();
    const pin = document.getElementById("profilePin").value.trim();
    const name = document.getElementById("profileFirstName").value.trim();
    const address = document.getElementById("profileAddress").value.trim();
    const city = document.getElementById("profileCity").value.trim();
    const state = document.getElementById("profileState").value.trim();
    if (!name || !address || !city || !state) {
      notify("Name, address, city and state are required.", "error");
      return;
    }
    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
      notify("Enter a valid email.", "error");
      return;
    }
    if (!/^\d{10}$/.test(mobile)) {
      notify("Mobile must contain 10 digits.", "error");
      return;
    }
    if (!/^\d{6}$/.test(pin)) {
      notify("PIN code must contain 6 digits.", "error");
      return;
    }
    const customers = getItem(STORAGE_KEYS.customers, []);
    const stored = customers.find((item) => item.customerId === customer.customerId);
    const nameParts = name.split(/\s+/);
    Object.assign(stored, {
      firstName: nameParts.shift() || "",
      lastName: nameParts.join(" "),
      email,
      mobile,
      address,
      city,
      state,
      pinCode: pin
    });
    setItem(STORAGE_KEYS.customers, customers);
    notify("Profile updated successfully.");
  });
}

function route() {
  const routeName = currentPage;
  updateAuthUi();
  const routes = {
    "home": renderHome,
    "register": renderRegister,
    "login": renderLogin,
    "dashboard": renderDashboard,
    "accounts": renderAccounts,
    "transfer": renderTransfer,
    "transactions": renderTransactions,
    "loan": renderLoan,
    "profile": renderProfile
  };
  (routes[routeName] || renderHome)();
  document.title = `${routeName === "home" ? "Home" : routeName.charAt(0).toUpperCase() + routeName.slice(1)} | SmartBank`;
  if (routeName === "home" && ["#about", "#services", "#contact"].includes(location.hash)) {
    requestAnimationFrame(() => document.getElementById(location.hash.slice(1))?.scrollIntoView());
  }
  if (routeName === "accounts" && location.hash === "#depositForm") {
    requestAnimationFrame(() => document.getElementById("depositAmount")?.focus());
  }
}

async function loadSampleCustomers() {
  try {
    const response = await fetch("./data/customers.json");
    if (!response.ok) throw new Error("Could not load sample customer data.");
    const data = await response.json();
    if (!Array.isArray(data)) throw new Error("Sample customer data must be a JSON array.");
    sampleCustomers = data;
    if (currentPage === "home") renderHome();
  } catch (error) {
    notify(`Sample customer data unavailable: ${error.message}`, "warning");
  }
}

document.querySelectorAll("#mainNav a").forEach((link) => {
  link.addEventListener("click", () => {
    document.getElementById("mainNav").classList.remove("open");
    document.getElementById("menuButton").setAttribute("aria-expanded", "false");
  });
});

document.getElementById("menuButton").addEventListener("click", () => {
  const nav = document.getElementById("mainNav");
  const isOpen = nav.classList.toggle("open");
  document.getElementById("menuButton").setAttribute("aria-expanded", String(isOpen));
});

document.getElementById("themeToggle").addEventListener("click", () => {
  document.body.classList.toggle("dark");
  localStorage.setItem(STORAGE_KEYS.theme, document.body.classList.contains("dark") ? "dark" : "light");
});

document.getElementById("logoutButton").addEventListener("click", () => {
  sessionStorage.removeItem("loggedInUser");
  notify("You have been logged out.", "warning");
  location.href = "login.html";
});

if (localStorage.getItem(STORAGE_KEYS.theme) === "dark") {
  document.body.classList.add("dark");
}

loadSampleCustomers();
route();
