const $=id=>document.getElementById(id);$('form').addEventListener('submit',e=>{
    e.preventDefault();
const values=[$('name').value.trim(),$('email').value.trim(),$('rating').value,$('suggestions').value.trim(),$('department').value,$('subscribe').checked?'Yes':'No'];
const tr=document.createElement('tr');values.forEach(value=>
    {
        const td=document.createElement('td');td.textContent=value;tr.appendChild(td);
    });$('rows').appendChild(tr);$('form').reset();
});