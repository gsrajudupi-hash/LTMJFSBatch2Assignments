const form = document.getElementById("form");
const productName = document.getElementById("productName");
const price = document.getElementById("price");

const cartBody = document.getElementById("cartBody");
const totalItems = document.getElementById("totalItems");
const grandTotal = document.getElementById("grandTotal");

const cart = [];

// Add Product
form.addEventListener("submit", function (event) {

    event.preventDefault();

    const name = productName.value.trim();
    const productPrice = Number(price.value);

    if (name === "") {
        alert("Please enter a product name.");
        return;
    }

    if (price.value.trim() === "" ||
        !Number.isFinite(productPrice) ||
        productPrice <= 0) {

        alert("Please enter a valid price greater than zero.");
        return;
    }

    // Check whether product already exists
    const existingProduct = cart.find(
        product => product.name.toLowerCase() === name.toLowerCase()
    );

    if (existingProduct) {

        existingProduct.quantity++;

    } else {

        cart.push({
            name: name,
            price: productPrice,
            quantity: 1
        });
    }

    displayCart();

    form.reset();
});


// Display Cart
function displayCart() {

    cartBody.innerHTML = "";

    cart.forEach((product, index) => {

        const row = document.createElement("tr");

        // Product Name
        const nameCell = document.createElement("td");
        nameCell.textContent = product.name;
        row.appendChild(nameCell);

        // Price
        const priceCell = document.createElement("td");
        priceCell.textContent = product.price.toFixed(2);
        row.appendChild(priceCell);

        // Quantity
        const quantityCell = document.createElement("td");
        quantityCell.textContent = product.quantity;
        row.appendChild(quantityCell);

        // Actions
        const actionsCell = document.createElement("td");

        // Increase Button
        const increaseBtn = document.createElement("button");

        increaseBtn.textContent = "+";
        increaseBtn.className = "quantity-btn";
        increaseBtn.type = "button";

        increaseBtn.addEventListener("click", function () {

            cart[index].quantity++;

            displayCart();
        });

        // Decrease Button
        const decreaseBtn = document.createElement("button");

        decreaseBtn.textContent = "-";
        decreaseBtn.className = "quantity-btn";
        decreaseBtn.type = "button";

        decreaseBtn.addEventListener("click", function () {

            if (cart[index].quantity > 1) {

                cart[index].quantity--;

                displayCart();
            }
        });

        // Remove Button
        const removeBtn = document.createElement("button");

        removeBtn.textContent = "Remove";
        removeBtn.className = "remove-btn";
        removeBtn.type = "button";

        removeBtn.addEventListener("click", function () {

            cart.splice(index, 1);

            displayCart();
        });

        actionsCell.appendChild(increaseBtn);
        actionsCell.appendChild(decreaseBtn);
        actionsCell.appendChild(removeBtn);

        row.appendChild(actionsCell);

        cartBody.appendChild(row);
    });

    updateTotals();
}


// Calculate Total Items and Grand Total
function updateTotals() {

    const itemCount = cart.reduce(
        (total, product) => total + product.quantity,
        0
    );

    const totalAmount = cart.reduce(
        (total, product) =>
            total + product.price * product.quantity,
        0
    );

    totalItems.textContent = itemCount;

    grandTotal.textContent = totalAmount.toFixed(2);
}