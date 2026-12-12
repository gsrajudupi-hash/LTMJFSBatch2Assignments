// app.js - Common app utilities

import { getTheme, setTheme } from "./storage.js";
import { getCurrentCustomer, logout } from "./auth.js";

export const showNotification = (message, type = "success") => {
  const existing = document.querySelector(".notification");
  if (existing) existing.remove();

  const div = document.createElement("div");
  div.className = `notification ${type}`;
  div.textContent = message;
  document.body.appendChild(div);

  setTimeout(() => div.remove(), 3500);
};

export const applyTheme = () => {
  const theme = getTheme();
  document.body.classList.toggle("dark", theme === "dark");
};

export const toggleTheme = () => {
  const current = getTheme();
  const next = current === "dark" ? "light" : "dark";
  setTheme(next);
  applyTheme();
};

export const setupCommonUI = () => {
  applyTheme();

  const themeBtn = document.getElementById("themeToggle");
  if (themeBtn) {
    themeBtn.addEventListener("click", toggleTheme);
  }

  const logoutBtn = document.getElementById("logoutBtn");
  if (logoutBtn) {
    logoutBtn.addEventListener("click", (e) => {
      e.preventDefault();
      logout();
    });
  }

  const customer = getCurrentCustomer();
  const nameEl = document.getElementById("userName");
  if (nameEl && customer) {
    nameEl.textContent = customer.firstName;
  }
};

// Mobile nav
export const setupMobileNav = () => {
  const toggle = document.getElementById("navToggle");
  const nav = document.getElementById("mainNav");
  if (toggle && nav) {
    toggle.addEventListener("click", () => {
      nav.classList.toggle("open");
    });
  }
};