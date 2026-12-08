// Select HTML elements
const feedbackForm = document.getElementById("feedbackForm");
const rating = document.getElementById("rating");
const ratingValue = document.getElementById("ratingValue");
const feedbackTableBody = document.getElementById("feedbackTableBody");

// Update rating when slider moves
rating.addEventListener("input", function () {
    ratingValue.textContent = rating.value;
});

// Handle form submission
feedbackForm.addEventListener("submit", function (event) {

    event.preventDefault();

    // Validate form using HTML validation rules
    if (!feedbackForm.checkValidity()) {
        feedbackForm.reportValidity();
        return;
    }

    // Read input values
    const customerName =
        document.getElementById("customerName").value.trim();

    const email =
        document.getElementById("email").value.trim();

    const selectedRating = rating.value;

    const suggestions =
        document.getElementById("suggestions").value.trim();

    const departmentElement =
        document.getElementById("department");

    const department =
        departmentElement.options[departmentElement.selectedIndex].text;

    const subscribe =
        document.getElementById("subscribe").checked
            ? "Yes"
            : "No";

    // Create a new table row
    const newRow = document.createElement("tr");

    // Values to display
    const values = [
        customerName,
        email,
        selectedRating,
        suggestions,
        department,
        subscribe
    ];

    // Create cells dynamically
    values.forEach(function (value) {

        const cell = document.createElement("td");

        cell.textContent = value;

        newRow.appendChild(cell);
    });

    // Add row to the table
    feedbackTableBody.appendChild(newRow);

    // Reset form
    feedbackForm.reset();

    // Reset rating display
    ratingValue.textContent = rating.value;

    alert("Feedback submitted successfully!");
});