const formatCurrency = (value) =>
  new Intl.NumberFormat("en-IN", { style: "currency", currency: "INR" }).format(value);

// 1. Student registration
const registrationForm = document.getElementById("registrationForm");
registrationForm.addEventListener("submit", (event) => {
  event.preventDefault();
  const name = document.getElementById("studentName").value.trim();
  const email = document.getElementById("studentEmail").value.trim();
  const mobile = document.getElementById("mobile").value.trim();
  const password = document.getElementById("password").value;
  const confirmPassword = document.getElementById("confirmPassword").value;
  let valid = true;

  const setError = (field, message) => {
    document.getElementById(`${field}Error`).textContent = message;
  };
  setError("studentName", name ? "" : "Name is required.");
  setError("studentEmail", /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email) ? "" : "Enter a valid email.");
  setError("mobile", /^\d{10}$/.test(mobile) ? "" : "Mobile must contain exactly 10 digits.");
  setError("password", password.length >= 8 ? "" : "Password must be at least 8 characters.");
  setError("confirmPassword", confirmPassword === password && password ? "" : "Passwords do not match.");

  if (!name || !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email) || !/^\d{10}$/.test(mobile) ||
      password.length < 8 || confirmPassword !== password) valid = false;

  const success = document.getElementById("registrationSuccess");
  success.textContent = valid ? "Registration successful!" : "";
  if (valid) registrationForm.reset();
});

// 2. Employee attendance
const attendanceStatus = document.getElementById("attendanceStatus");
const attendanceTime = document.getElementById("attendanceTime");
document.getElementById("checkIn").addEventListener("click", () => {
  const id = document.getElementById("employeeId").value.trim();
  const name = document.getElementById("employeeName").value.trim();
  attendanceStatus.textContent = "Checked In";
  attendanceStatus.className = "checked-in";
  attendanceTime.textContent = `${id || "Employee"} ${name ? `- ${name}` : ""} | ${new Date().toLocaleString()}`;
});
document.getElementById("checkOut").addEventListener("click", () => {
  const id = document.getElementById("employeeId").value.trim();
  const name = document.getElementById("employeeName").value.trim();
  attendanceStatus.textContent = "Checked Out";
  attendanceStatus.className = "checked-out";
  attendanceTime.textContent = `${id || "Employee"} ${name ? `- ${name}` : ""} | ${new Date().toLocaleString()}`;
});

// 3. Product price calculator
document.getElementById("calculatePrice").addEventListener("click", () => {
  const quantity = Math.max(0, Number(document.getElementById("quantity").value) || 0);
  const price = Math.max(0, Number(document.getElementById("price").value) || 0);
  const subtotal = quantity * price;
  const gst = subtotal * 0.18;
  const discount = subtotal > 5000 ? subtotal * 0.10 : 0;
  const finalAmount = subtotal + gst - discount;
  document.getElementById("subtotal").textContent = formatCurrency(subtotal);
  document.getElementById("gstAmount").textContent = formatCurrency(gst);
  document.getElementById("discountAmount").textContent = formatCurrency(discount);
  document.getElementById("finalAmount").textContent = formatCurrency(finalAmount);
});

// 4. Voting
const candidateInputs = document.querySelectorAll('input[name="candidate"]');
const voteButton = document.getElementById("voteButton");
candidateInputs.forEach((input) => input.addEventListener("change", () => {
  document.getElementById("selectedCandidate").textContent = `Selected candidate: ${input.value}`;
}));
voteButton.addEventListener("click", () => {
  const selected = document.querySelector('input[name="candidate"]:checked');
  if (!selected) {
    document.getElementById("selectedCandidate").textContent = "Please select a candidate.";
    return;
  }
  candidateInputs.forEach((input) => { input.disabled = true; });
  voteButton.disabled = true;
  document.getElementById("voteMessage").textContent = "Thank you for voting.";
});

// 5. Login
document.getElementById("showPassword").addEventListener("change", (event) => {
  document.getElementById("loginPassword").type = event.target.checked ? "text" : "password";
});
document.getElementById("loginForm").addEventListener("submit", (event) => {
  event.preventDefault();
  const username = document.getElementById("username").value.trim();
  const password = document.getElementById("loginPassword").value;
  const message = document.getElementById("loginMessage");
  if (username === "admin" && password === "admin123") {
    message.textContent = `Welcome, ${username}!`;
    message.style.color = "var(--green)";
  } else {
    message.textContent = "Invalid username or password.";
    message.style.color = "var(--red)";
  }
});

// 6. Feedback
document.getElementById("feedbackForm").addEventListener("submit", (event) => {
  event.preventDefault();
  const row = document.createElement("tr");
  const values = [
    document.getElementById("customerName").value.trim(),
    document.getElementById("feedbackEmail").value.trim(),
    document.getElementById("rating").value,
    document.getElementById("department").value,
    document.getElementById("suggestions").value.trim(),
    document.getElementById("subscribe").checked ? "Yes" : "No"
  ];
  values.forEach((value) => {
    const cell = document.createElement("td");
    cell.textContent = value;
    row.appendChild(cell);
  });
  document.getElementById("feedbackTable").appendChild(row);
  event.target.reset();
});

// 7. Shopping cart
let cart = [];
let nextCartId = 1;
const renderCart = () => {
  const table = document.getElementById("cartTable");
  table.replaceChildren();
  let totalItems = 0;
  let grandTotal = 0;
  cart.forEach((item) => {
    const total = item.price * item.quantity;
    totalItems += item.quantity;
    grandTotal += total;
    const row = document.createElement("tr");
    const cells = [item.name, formatCurrency(item.price)];
    cells.forEach((value) => {
      const cell = document.createElement("td");
      cell.textContent = value;
      row.appendChild(cell);
    });
    const quantityCell = document.createElement("td");
    const decrease = document.createElement("button");
    decrease.type = "button";
    decrease.className = "qty-button";
    decrease.textContent = "−";
    decrease.addEventListener("click", () => {
      if (item.quantity > 1) item.quantity -= 1;
      else cart = cart.filter((entry) => entry.id !== item.id);
      renderCart();
    });
    const increase = document.createElement("button");
    increase.type = "button";
    increase.className = "qty-button";
    increase.textContent = "+";
    increase.addEventListener("click", () => { item.quantity += 1; renderCart(); });
    quantityCell.append(decrease, document.createTextNode(String(item.quantity)), increase);
    row.appendChild(quantityCell);
    const totalCell = document.createElement("td");
    totalCell.textContent = formatCurrency(total);
    row.appendChild(totalCell);
    const actionCell = document.createElement("td");
    const remove = document.createElement("button");
    remove.type = "button";
    remove.className = "remove-button";
    remove.textContent = "Remove";
    remove.addEventListener("click", () => { cart = cart.filter((entry) => entry.id !== item.id); renderCart(); });
    actionCell.appendChild(remove);
    row.appendChild(actionCell);
    table.appendChild(row);
  });
  document.getElementById("totalItems").textContent = totalItems;
  document.getElementById("grandTotal").textContent = formatCurrency(grandTotal);
};
document.getElementById("addProduct").addEventListener("click", () => {
  const name = document.getElementById("cartProduct").value.trim();
  const price = Math.max(0, Number(document.getElementById("cartPrice").value) || 0);
  if (!name) return;
  cart.push({ id: nextCartId++, name, price, quantity: 1 });
  document.getElementById("cartProduct").value = "";
  document.getElementById("cartPrice").value = "0";
  renderCart();
});

// 8. Image gallery
const galleryImages = [
  { title: "Mountain Sunrise", colorA: "#ffb36b", colorB: "#5a66b4" },
  { title: "Ocean Blue", colorA: "#56b9d8", colorB: "#204b78" },
  { title: "Forest Trail", colorA: "#72a86f", colorB: "#1d4d3b" },
  { title: "Desert Dunes", colorA: "#edbb72", colorB: "#b66b42" }
];
const makeImage = ({ title, colorA, colorB }) => {
  const svg = `<svg xmlns="http://www.w3.org/2000/svg" width="800" height="500" viewBox="0 0 800 500">
    <defs><linearGradient id="g" x1="0" y1="0" x2="1" y2="1"><stop stop-color="${colorA}"/><stop offset="1" stop-color="${colorB}"/></linearGradient></defs>
    <rect width="800" height="500" fill="url(#g)"/><circle cx="620" cy="130" r="72" fill="#fff" opacity=".65"/>
    <path d="M0 390L180 240 300 360 470 180 800 390V500H0Z" fill="#fff" opacity=".35"/>
    <text x="40" y="460" fill="#fff" font-family="Segoe UI,Arial" font-size="42" font-weight="700">${title}</text>
  </svg>`;
  return `data:image/svg+xml;charset=UTF-8,${encodeURIComponent(svg)}`;
};
const galleryGrid = document.getElementById("galleryGrid");
const preview = document.getElementById("galleryPreview");
galleryImages.forEach((item, index) => {
  const button = document.createElement("button");
  button.type = "button";
  button.className = "gallery-item";
  const image = document.createElement("img");
  image.src = makeImage(item);
  image.alt = item.title;
  button.appendChild(image);
  button.addEventListener("mouseenter", () => {
    document.getElementById("previewTitle").textContent = item.title;
  });
  button.addEventListener("mouseleave", () => {
    document.getElementById("previewTitle").textContent = "Hover or select an image";
  });
  button.addEventListener("click", () => {
    preview.src = makeImage(item);
    document.getElementById("previewTitle").textContent = item.title;
  });
  galleryGrid.appendChild(button);
  if (index === 0) {
    preview.src = makeImage(item);
  }
});

// 9. Online exam
const questions = [
  { text: "Which method is used to select an element by id?", options: ["getElementById()", "queryAll()", "findById()", "select()"], answer: "getElementById()" },
  { text: "Which event fires when a form is submitted?", options: ["change", "submit", "click", "load"], answer: "submit" },
  { text: "Which keyword declares a block-scoped variable?", options: ["var", "let", "function", "static"], answer: "let" },
  { text: "Which property changes the text inside an element?", options: ["innerHTML", "textContent", "valueOnly", "style"], answer: "textContent" },
  { text: "Which method adds an event listener?", options: ["addEvent()", "listen()", "addEventListener()", "on()"], answer: "addEventListener()" }
];
const examQuestions = document.getElementById("examQuestions");
questions.forEach((question, index) => {
  const fieldset = document.createElement("fieldset");
  fieldset.className = "question";
  const legend = document.createElement("legend");
  legend.textContent = `${index + 1}. ${question.text}`;
  fieldset.appendChild(legend);
  question.options.forEach((option) => {
    const label = document.createElement("label");
    const radio = document.createElement("input");
    radio.type = "radio";
    radio.name = `q${index}`;
    radio.value = option;
    label.append(radio, document.createTextNode(option));
    fieldset.appendChild(label);
  });
  examQuestions.appendChild(fieldset);
});
document.getElementById("examForm").addEventListener("submit", (event) => {
  event.preventDefault();
  let correct = 0;
  questions.forEach((question, index) => {
    const selected = document.querySelector(`input[name="q${index}"]:checked`);
    if (selected && selected.value === question.answer) correct += 1;
  });
  const wrong = questions.length - correct;
  const percentage = (correct / questions.length) * 100;
  document.getElementById("correctAnswers").textContent = correct;
  document.getElementById("wrongAnswers").textContent = wrong;
  document.getElementById("examPercentage").textContent = `${percentage}%`;
  document.getElementById("examStatus").textContent = percentage >= 40 ? "Pass" : "Fail";
});

// 10. Salary calculator
document.getElementById("calculateSalary").addEventListener("click", () => {
  const name = document.getElementById("salaryName").value.trim();
  const basic = Math.max(0, Number(document.getElementById("basicSalary").value) || 0);
  const hra = basic * 0.20;
  const da = basic * 0.15;
  const pf = basic * 0.12;
  const professionalTax = 200;
  const gross = basic + hra + da;
  const deductions = pf + professionalTax;
  const net = gross - deductions;
  document.getElementById("slipName").textContent = name || "—";
  document.getElementById("slipBasic").textContent = formatCurrency(basic);
  document.getElementById("slipHra").textContent = formatCurrency(hra);
  document.getElementById("slipDa").textContent = formatCurrency(da);
  document.getElementById("grossSalary").textContent = formatCurrency(gross);
  document.getElementById("totalDeductions").textContent = formatCurrency(deductions);
  document.getElementById("netSalary").textContent = formatCurrency(net);
});
