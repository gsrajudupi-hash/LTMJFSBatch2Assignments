const loanForm = document.getElementById("loanForm");

const loanResults = document.getElementById("loanResults");
const loanError = document.getElementById("loanError");

loanForm.addEventListener("submit", function(event) {

    event.preventDefault();

    loanError.textContent = "";
    loanResults.hidden = true;

    const principal = Number(
        document.getElementById("loanAmount").value
    );

    const annualRate = Number(
        document.getElementById("interestRate").value
    );

    const tenureYears = Number(
        document.getElementById("loanTenure").value
    );

    // Validate inputs
    if (
        !Number.isFinite(principal) ||
        principal <= 0 ||
        !Number.isFinite(annualRate) ||
        annualRate < 0 ||
        !Number.isFinite(tenureYears) ||
        tenureYears <= 0
    ) {
        loanError.textContent =
            "Please enter valid loan details.";
        return;
    }

    // Convert annual rate to monthly rate
    const monthlyRate = annualRate / 12 / 100;

    // Convert years to months
    const months = tenureYears * 12;

    let emi;

    // Handle zero-interest loans
    if (monthlyRate === 0) {

        emi = principal / months;

    } else {

        const factor = Math.pow(1 + monthlyRate, months);

        emi = principal * monthlyRate * factor / (factor - 1);
    }

    // Calculate totals
    const totalPayable = emi * months;
    const totalInterest = totalPayable - principal;

    // Format currency
    const formatCurrency = amount =>
        new Intl.NumberFormat("en-IN", {
            style: "currency",
            currency: "INR"
        }).format(amount);

    // Display results
    document.getElementById("monthlyEMI").textContent =
        formatCurrency(emi);

    document.getElementById("totalInterest").textContent =
        formatCurrency(totalInterest);

    document.getElementById("totalPayable").textContent =
        formatCurrency(totalPayable);

    loanResults.hidden = false;
});