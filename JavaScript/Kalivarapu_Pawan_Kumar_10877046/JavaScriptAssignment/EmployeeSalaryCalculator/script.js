const salaryForm = document.getElementById("salaryForm");

const employeeName = document.getElementById("employeeName");
const basicSalary = document.getElementById("basicSalary");

const salarySlip = document.getElementById("salarySlip");

salaryForm.addEventListener("submit", function(event) {

    event.preventDefault();

    // Read input values
    const name = employeeName.value.trim();
    const basic = Number(basicSalary.value);

    // Validate employee name
    if (name === "") {
        alert("Please enter employee name.");
        return;
    }

    // Validate basic salary
    if (basicSalary.value.trim() === "" ||
        !Number.isFinite(basic) ||
        basic <= 0) {

        alert("Please enter a valid basic salary.");
        return;
    }

    // Calculate allowances
    const hra = basic * 0.20;
    const da = basic * 0.15;

    // Calculate deductions
    const pf = basic * 0.12;
    const professionalTax = 200;

    // Gross Salary
    const gross = basic + hra + da;

    // Total Deductions
    const deductions = pf + professionalTax;

    // Net Salary
    const net = gross - deductions;

    // Currency formatting
    const formatCurrency = (amount) => {
        return "₹" + amount.toFixed(2);
    };

    // Display employee name
    document.getElementById("displayName").textContent = name;

    // Display salary components
    document.getElementById("displayBasic").textContent =
        formatCurrency(basic);

    document.getElementById("hraAmount").textContent =
        formatCurrency(hra);

    document.getElementById("daAmount").textContent =
        formatCurrency(da);

    document.getElementById("pfAmount").textContent =
        formatCurrency(pf);

    document.getElementById("professionalTax").textContent =
        formatCurrency(professionalTax);

    document.getElementById("grossSalary").textContent =
        formatCurrency(gross);

    document.getElementById("totalDeductions").textContent =
        formatCurrency(deductions);

    document.getElementById("netSalary").textContent =
        formatCurrency(net);

    // Display salary slip
    salarySlip.hidden = false;

});