document.getElementById('calc').addEventListener('click', () => { 
    const $ = id => document.getElementById(id); 
    const q = Number($('qty').value), 
          p = Number($('price').value); 
          
          if (!$('product').value.trim() || !Number.isInteger(q) || q <= 0 || $('price').value === '' || !Number.isFinite(p) || p < 0) { $('result').textContent = 'Enter a product, positive whole-number quantity, and valid price.'; 
            return; 
        } 
    const sub = q * p, gst = sub * .18, 
          discount = sub > 5000 ? sub * .10 : 0, final = sub + gst - discount; 
    const fmt = n => '₹' + n.toFixed(2); $('result').textContent = `Product: ${$('product').value}\nSubtotal: ${fmt(sub)}\nGST (18%): ${fmt(gst)}\nDiscount: ${fmt(discount)}\nFinal Amount: ${fmt(final)}`; 
});