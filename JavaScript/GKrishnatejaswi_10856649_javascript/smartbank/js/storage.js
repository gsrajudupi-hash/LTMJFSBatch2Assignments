// storage.js - LocalStorage & SessionStorage helpers

export const getCustomers = () => {
  const data = localStorage.getItem("customers");
  return data ? JSON.parse(data) : [];
};

export const saveCustomers = (customers) => {
  localStorage.setItem("customers", JSON.stringify(customers));
};

export const getTransactions = () => {
  const data = localStorage.getItem("transactions");
  return data ? JSON.parse(data) : [];
};

export const saveTransactions = (transactions) => {
  localStorage.setItem("transactions", JSON.stringify(transactions));
};

export const getLoggedInUser = () => {
  return sessionStorage.getItem("loggedInUser");
};

export const setLoggedInUser = (username) => {
  sessionStorage.setItem("loggedInUser", username);
};

export const logoutUser = () => {
  sessionStorage.removeItem("loggedInUser");
};

export const getTheme = () => {
  return localStorage.getItem("theme") || "light";
};

export const setTheme = (theme) => {
  localStorage.setItem("theme", theme);
};