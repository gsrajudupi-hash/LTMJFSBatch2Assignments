const productName = document.getElementById('productName');
const productQuantity = document.getElementById('productQuantity');
const productPrice = document.getElementById('productPrice');
const calculateBtn = document.getElementById('calculateBtn');

const subTotalElement = document.getElementById('subTotal');
const gstElement = document.getElementById('gst');
const discountElement = document.getElementById('discount');
const finalAmountElement = document.getElementById('total');

calculateBtn.addEventListener('click', () => {
    if(productName.value === '' || productQuantity.value === '' || productPrice.value === '') {
        alert('Please fill in all fields');
        return;
    }

    if(productQuantity.value <= 0 || productPrice.value <= 0) {
        alert('Quantity and Price must be greater than 0');
        return;
    }

    const subTotalValue=productQuantity.value * productPrice.value;
    const gstValue = subTotalValue * 0.18;
    let discountValue =0;
    if(subTotalValue > 5000) {
         discountValue = subTotalValue * 0.1;
    }

    const finalAmount = subTotalValue + gstValue - discountValue;

    subTotalElement.textContent = subTotalValue.toFixed(2);
    gstElement.textContent = gstValue.toFixed(2);
    discountElement.textContent = discountValue.toFixed(2);
    finalAmountElement.textContent = finalAmount.toFixed(2);





})
