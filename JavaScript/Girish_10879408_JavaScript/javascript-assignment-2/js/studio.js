"use strict";

const byId = id => document.getElementById(id);
const statusFor = id => byId(id).querySelector('[role="status"]');
const currency = new Intl.NumberFormat("en-IN", { style: "currency", currency: "INR" });
const money = paise => currency.format(paise / 100);

function onSubmit(id, handle) {
  byId(id).addEventListener("submit", event => {
    event.preventDefault();
    handle(new FormData(event.currentTarget), event);
  });
}

function message(id, text, warning = false) {
  const output = statusFor(id);
  output.classList.toggle("warn", warning);
  output.textContent = text;
}

function receipt(id, title, rows) {
  const heading = document.createElement("strong");
  heading.textContent = title;
  const list = document.createElement("dl");
  for (const [label, amount] of rows) {
    const term = document.createElement("dt");
    const value = document.createElement("dd");
    term.textContent = label;
    value.textContent = money(amount);
    list.append(term, value);
  }
  statusFor(id).replaceChildren(heading, list);
}

function showExercise() {
  const links = [...document.querySelectorAll("nav a")];
  const active = links.find(link => link.hash === location.hash) || links[0];
  for (const link of links) {
    byId(link.hash.slice(1)).hidden = link !== active;
    if (link === active) link.setAttribute("aria-current", "page");
    else link.removeAttribute("aria-current");
  }
}
window.addEventListener("hashchange", showExercise);
showExercise();

onSubmit("student", (data, event) => {
  const errors = {
    studentName: data.get("studentName").trim() ? "" : "Enter your full name.",
    email: /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(data.get("email")) &&
      event.target.elements.email.validity.valid ? "" : "Enter a valid email address.",
    mobile: /^\d{10}$/.test(data.get("mobile")) ? "" : "Enter exactly 10 digits.",
    password: data.get("password").length >= 8 ? "" : "Use at least 8 characters.",
    confirm: data.get("confirm") && data.get("confirm") === data.get("password") ? "" : "Re-enter the same password."
  };
  let firstInvalid;
  for (const [name, error] of Object.entries(errors)) {
    const field = event.target.elements[name];
    byId(field.getAttribute("aria-describedby")).textContent = error;
    field.setAttribute("aria-invalid", String(Boolean(error)));
    if (error && !firstInvalid) firstInvalid = field;
  }
  if (firstInvalid) firstInvalid.focus();
  message("registration", firstInvalid ? "Check the highlighted fields." : "Registration successful.", Boolean(firstInvalid));
});

const shifts = new Map();
onSubmit("shift", (data, event) => {
  const id = data.get("employeeId").trim();
  const name = data.get("employeeName").trim();
  const checkIn = event.submitter?.value !== "out";
  if (checkIn === shifts.has(id)) {
    message("attendance", checkIn ? `${id} is already checked in.` : `Check in ${id} first.`, true);
    return;
  }
  if (checkIn) shifts.set(id, name);
  else if (shifts.get(id) !== name) {
    message("attendance", "Use the same employee name as at check-in.", true);
    return;
  } else shifts.delete(id);
  message("attendance", `${name} (${id}) checked ${checkIn ? "in" : "out"} on ${new Date().toLocaleString()}.`, !checkIn);
});

onSubmit("pricing", data => {
  const subtotal = Number(data.get("qty")) * Math.round(Number(data.get("price")) * 100);
  const gst = Math.round(subtotal * .18);
  const discount = subtotal > 500000 ? Math.round(subtotal * .1) : 0;
  receipt("bill", data.get("product"), [
    ["Subtotal", subtotal], ["GST (18%)", gst], ["Discount", discount], ["Final amount", subtotal + gst - discount]
  ]);
});

const voteKey = "javascript-studio.assignment2.vote";
function displayVote(name) {
  for (const input of byId("ballot").elements.candidate) {
    input.checked = input.value === name;
    input.disabled = true;
  }
  byId("ballot").querySelector("button").disabled = true;
  message("voting", `You selected ${name}. Thank you for voting.`);
}
function restoreVote() {
  try {
    const vote = localStorage.getItem(voteKey);
    if (vote) displayVote(vote);
  } catch (error) {
    if (error.name !== "SecurityError") throw error;
    message("voting", "Browser storage is blocked. Voting is limited to this visit.", true);
  }
}
restoreVote();
window.addEventListener("storage", event => { if (event.key === voteKey && event.newValue) displayVote(event.newValue); });
onSubmit("ballot", data => {
  if (byId("ballot").querySelector("button").disabled) return;
  const name = data.get("candidate");
  try {
    const existing = localStorage.getItem(voteKey);
    if (existing) return displayVote(existing);
    localStorage.setItem(voteKey, name);
  } catch (error) {
    if (!["SecurityError", "QuotaExceededError"].includes(error.name)) throw error;
    displayVote(name);
    statusFor("voting").append(" Browser storage unavailable; vote retained for this visit only.");
    return;
  }
  displayVote(name);
});

byId("signin").elements.show.addEventListener("change", event => {
  byId("signin").elements.password.type = event.target.checked ? "text" : "password";
});
onSubmit("signin", data => {
  const valid = data.get("username") === "student" && data.get("password") === "Studio123";
  message("login", valid ? "Welcome, student!" : "Incorrect username or password.", !valid);
});

onSubmit("survey", (data, event) => {
  const row = byId("feedback").querySelector("tbody").insertRow();
  for (const name of ["customer", "email", "rating", "department", "suggestions"]) {
    row.insertCell().textContent = data.get(name);
  }
  row.insertCell().textContent = data.has("subscribe") ? "Yes" : "No";
  event.target.reset();
});

const prices = { Notebook: 12000, "Pen set": 7500, Planner: 25000 };
const basket = new Map();
function renderCart() {
  const list = byId("basket");
  list.replaceChildren();
  let items = 0, total = 0;
  for (const [product, qty] of basket) {
    items += qty;
    total += qty * prices[product];
    const row = document.createElement("li");
    const summary = document.createElement("span");
    summary.textContent = `${product} x ${qty} = ${money(qty * prices[product])}`;
    row.append(summary);
    for (const [label, delta] of [["Decrease", -1], ["Increase", 1], ["Remove", -qty]]) {
      const button = document.createElement("button");
      button.textContent = label;
      button.setAttribute("aria-label", `${label} ${product}`);
      button.addEventListener("click", () => changeCart(product, delta));
      row.append(button);
    }
    list.append(row);
  }
  message("cart", `Total items: ${items} | Grand total: ${money(total)}`);
}
function changeCart(product, delta) {
  const qty = (basket.get(product) || 0) + delta;
  if (qty > 0) basket.set(product, qty);
  else basket.delete(product);
  renderCart();
}
onSubmit("shop", data => changeCart(data.get("item"), 1));
renderCart();

function preview(image) {
  byId("preview").src = image.src;
  byId("preview").alt = image.alt;
  byId("gallery").querySelector("figcaption").textContent = image.alt;
}
for (const [file, title] of [
  ["summit", "Alpine dawn"], ["coast", "Coral coast"], ["dunes", "Golden dunes"], ["forest", "Moonlit forest"]
]) {
  const button = document.createElement("button");
  const image = document.createElement("img");
  const caption = document.createElement("span");
  image.src = `images/${file}.svg`;
  image.alt = title;
  caption.textContent = title;
  button.setAttribute("aria-label", `Preview ${title}`);
  button.append(image, caption);
  button.addEventListener("click", () => preview(image));
  byId("thumbnails").append(button);
  if (file === "summit") preview(image);
}

const questions = [
  ["Which event fires when a form is submitted?", ["change", "submit", "hover"], 1],
  ["Which property sets plain text on an element?", ["textContent", "className", "valueAsNumber"], 0],
  ["Which input allows one choice in a named group?", ["Checkbox", "Text", "Radio"], 2],
  ["What stops the default form submission?", ["preventDefault()", "stopPropagation()", "focus()"], 0],
  ["Which method attaches an event handler?", ["createElement()", "addEventListener()", "querySelector()"], 1]
];
questions.forEach(([prompt, choices], index) => {
  const group = document.createElement("fieldset");
  const legend = document.createElement("legend");
  legend.textContent = `${index + 1}. ${prompt}`;
  group.append(legend);
  choices.forEach((choice, i) => {
    const label = document.createElement("label");
    const input = document.createElement("input");
    input.type = "radio";
    input.name = `q${index}`;
    input.value = String(i);
    input.required = true;
    label.append(input, choice);
    group.append(label);
  });
  byId("questions").append(group);
});
onSubmit("quiz", data => {
  const correct = questions.filter(([, , answer], i) => data.get(`q${i}`) === String(answer)).length;
  const percent = correct / questions.length * 100;
  message("exam", `Correct answers: ${correct} | Wrong answers: ${questions.length - correct} | Percentage: ${percent}% | ${percent >= 60 ? "Pass" : "Fail"}`, percent < 60);
});

onSubmit("payroll", data => {
  const basic = Math.round(Number(data.get("basic")) * 100);
  const hra = Math.round(basic * .2), da = Math.round(basic * .15), pf = Math.round(basic * .12);
  const gross = basic + hra + da, deductions = pf + 20000;
  receipt("salary", `Salary slip: ${data.get("employeeName")}`, [
    ["Basic salary", basic], ["HRA (20%)", hra], ["DA (15%)", da], ["Gross salary", gross],
    ["PF (12%)", pf], ["Professional tax", 20000], ["Total deductions", deductions], ["Net salary", gross - deductions]
  ]);
});
