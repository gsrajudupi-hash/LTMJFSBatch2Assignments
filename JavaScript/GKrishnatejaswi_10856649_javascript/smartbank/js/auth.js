// auth.js - Authentication helpers

import { getCustomers, setLoggedInUser, getLoggedInUser, logoutUser } from "./storage.js";

export const login = (username, password) => {
  const customers = getCustomers();
  const user = customers.find(
    c => c.username === username && c.password === password
  );
  if (user) {
    setLoggedInUser(username);
    return { success: true, user };
  }
  return { success: false, message: "Invalid username or password" };
};

export const requireAuth = () => {
  const user = getLoggedInUser();
  if (!user) {
    window.location.href = "login.html";
    return null;
  }
  return user;
};

export const getCurrentCustomer = () => {
  const username = getLoggedInUser();
  if (!username) return null;
  const customers = getCustomers();
  return customers.find(c => c.username === username) || null;
};

export const logout = () => {
  logoutUser();
  window.location.href = "login.html";
};