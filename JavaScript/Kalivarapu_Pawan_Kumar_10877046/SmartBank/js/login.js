const loginForm = document.getElementById("loginForm");
const loginEmail = document.getElementById("loginEmail");
const loginResult = document.getElementById("loginResult");

loginForm.addEventListener("submit", function(event) {

    event.preventDefault();

    // Read entered email
    const email = loginEmail.value.trim().toLowerCase();

    // Validate email
    if (email === "") {
        showMessage("Please enter your email address.", false);
        return;
    }

    // Retrieve registered customers
    const customers = JSON.parse(
        localStorage.getItem("customers") || "[]"
    );

    // Find matching customer
    const registeredCustomer = customers.find(
        customer => customer.email.toLowerCase() === email
    );

    // Check whether customer exists
    if (!registeredCustomer) {
        showMessage("Customer not found. Please register first.", false);
        return;
    }

    // Create a simulated session
    sessionStorage.setItem(
        "loggedInCustomerId",
        registeredCustomer.customerId
    );

    // Display welcome message
    showMessage(
        `Welcome back, ${registeredCustomer.name}!`,
        true
    );

    // Redirect to dashboard after 1.5 seconds
    setTimeout(() => {
        window.location.href = "./dashboard.html";
    }, 1500);

});

// Display login messages
function showMessage(message, success) {

    loginResult.textContent = message;

    loginResult.style.color =
        success ? "green" : "red";
}z