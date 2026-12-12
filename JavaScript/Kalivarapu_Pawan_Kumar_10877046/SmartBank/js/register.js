import Customer from "./Customer.js";

const registerForm = document.getElementById("registerForm");
const registerResult = document.getElementById("registerResult");

// Regular expressions
const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
const phonePattern = /^[0-9]{10}$/;

// Handle registration
registerForm.addEventListener("submit", function (event) {

    event.preventDefault();

    // Read form values
    const name = document.getElementById("customerName").value.trim();
    const email = document.getElementById("customerEmail").value.trim();
    const phone = document.getElementById("customerPhone").value.trim();

    const password = document.getElementById("customerPassword").value;
    const confirmPassword =
        document.getElementById("customerConfirmPassword").value;

    // Clear previous result
    registerResult.textContent = "";

    // Validate required fields
    if (!name || !email || !phone || !password || !confirmPassword) {
        showMessage("Please fill in all fields.", false);
        return;
    }

    // Validate name
    if (name.length < 2) {
        showMessage("Name must contain at least 2 characters.", false);
        return;
    }

    // Validate email
    if (!emailPattern.test(email)) {
        showMessage("Please enter a valid email address.", false);
        return;
    }

    // Validate phone
    if (!phonePattern.test(phone)) {
        showMessage("Phone number must contain exactly 10 digits.", false);
        return;
    }

    // Validate password
    if (password.length < 8) {
        showMessage("Password must contain at least 8 characters.", false);
        return;
    }

    // Validate confirm password
    if (password !== confirmPassword) {
        showMessage("Passwords do not match.", false);
        return;
    }

    // Retrieve existing customers
    const customers = JSON.parse(
        localStorage.getItem("customers") || "[]"
    );

    // Check duplicate email
    const emailExists = customers.some(
        customer => customer.email.toLowerCase() === email.toLowerCase()
    );

    if (emailExists) {
        showMessage("This email is already registered.", false);
        return;
    }

    // Generate customer ID
    const customerId = crypto.randomUUID();

    // Create Customer object
    const customer = new Customer(
        customerId,
        name,
        email,
        phone
    );

    // Add customer to array
    customers.push(customer);

    // Save customers in localStorage
    localStorage.setItem(
        "customers",
        JSON.stringify(customers)
    );

    // Display success message
    showMessage(
        `Customer registered successfully! Welcome, ${customer.name}.`,
        true
    );



    // Reset form
    registerForm.reset();

    // Redirect to login after 1.5 seconds
setTimeout(() => {
    window.location.href = "./login.html";
}, 1500);
});

// Display success/error message
function showMessage(message, success) {

    registerResult.textContent = message;

    registerResult.style.color =
        success ? "green" : "red";
}