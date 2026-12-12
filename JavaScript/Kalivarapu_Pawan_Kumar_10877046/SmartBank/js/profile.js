const profileForm = document.getElementById("profileForm");
const profileResult = document.getElementById("profileResult");

const loggedInCustomerId =
    sessionStorage.getItem("loggedInCustomerId");

// Check session
if (!loggedInCustomerId) {

    window.location.replace("./login.html");

} else {

    loadCustomerProfile();
}


// Load existing profile
function loadCustomerProfile() {

    const customers = JSON.parse(
        localStorage.getItem("customers") || "[]"
    );

    const customer = customers.find(
        c => String(c.customerId) === loggedInCustomerId
    );

    if (!customer) {

        sessionStorage.removeItem("loggedInCustomerId");
        window.location.replace("./login.html");
        return;
    }

    // Display customer details
    document.getElementById("profileCustomerId").textContent =
        customer.customerId;

    document.getElementById("profileName").value =
        customer.name;

    document.getElementById("profileEmail").value =
        customer.email;

    document.getElementById("profilePhone").value =
        customer.phone;
}


// Update customer profile
profileForm.addEventListener("submit", function(event) {

    event.preventDefault();

    const name =
        document.getElementById("profileName").value.trim();

    const email =
        document.getElementById("profileEmail").value.trim();

    const phone =
        document.getElementById("profilePhone").value.trim();

    // Validate fields
    if (!name || !email || !phone) {

        showProfileMessage(
            "Please fill in all fields.",
            false
        );
        return;
    }

    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    const phonePattern = /^[0-9]{10}$/;

    if (!emailPattern.test(email)) {

        showProfileMessage(
            "Please enter a valid email address.",
            false
        );
        return;
    }

    if (!phonePattern.test(phone)) {

        showProfileMessage(
            "Mobile number must contain exactly 10 digits.",
            false
        );
        return;
    }

    // Retrieve customers
    const customers = JSON.parse(
        localStorage.getItem("customers") || "[]"
    );

    // Find logged-in customer
    const customer = customers.find(
        c => String(c.customerId) === loggedInCustomerId
    );

    if (!customer) {

        showProfileMessage(
            "Customer not found.",
            false
        );
        return;
    }

    // Prevent duplicate email
    const duplicateEmail = customers.some(
        c =>
            String(c.customerId) !== loggedInCustomerId &&
            c.email.toLowerCase() === email.toLowerCase()
    );

    if (duplicateEmail) {

        showProfileMessage(
            "This email is already registered to another customer.",
            false
        );
        return;
    }

    // Update customer
    customer.name = name;
    customer.email = email;
    customer.phone = phone;

    // Save updated customers
    localStorage.setItem(
        "customers",
        JSON.stringify(customers)
    );

    showProfileMessage(
        "Profile updated successfully!",
        true
    );
});


// Display success/error messages
function showProfileMessage(message, success) {

    profileResult.textContent = message;

    profileResult.style.color =
        success ? "green" : "red";
}