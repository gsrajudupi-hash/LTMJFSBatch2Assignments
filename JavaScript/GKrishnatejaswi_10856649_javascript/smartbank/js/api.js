// api.js - Fetch API + async helpers

export const loadCustomersFromJSON = async () => {
  try {
    const response = await fetch("./data/customers.json");
    if (!response.ok) throw new Error("Failed to load customers");
    const data = await response.json();
    return data;
  } catch (error) {
    console.error(error);
    return [];
  }
};

export const checkAccount = (accountNumber) => {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      if (accountNumber && accountNumber.startsWith("SB")) {
        resolve("Account found");
      } else {
        reject("Account not found");
      }
    }, 1000);
  });
};

export const verifyAccount = async (accountNumber) => {
  try {
    const result = await checkAccount(accountNumber);
    return result;
  } catch (error) {
    throw error;
  }
};