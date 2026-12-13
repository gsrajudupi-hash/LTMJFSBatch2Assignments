const prices={Laptop:45000,Mouse:600,Keyboard:1200,Headphones:2500},
cart={};
const $=id=>document.getElementById(id);
const money=n=>'₹'+n.toFixed(2);
function render(){
    const body=$('items');
    body.replaceChildren();
    let count=0,total=0;
    Object.entries(cart).
    forEach(([name,qty])=>{
        count+=qty;total+=qty*prices[name];
        const tr=document.createElement('tr');[name,money(prices[name]),String(qty),money(qty*prices[name])].forEach(v=>{
            const td=document.createElement('td');td.textContent=v;tr.appendChild(td);});
            const td=document.createElement('td');[['+','plus'],['−','minus'],['Remove','remove']].forEach(([label,action])=>
                {
                    const b=document.createElement('button');
                    b.textContent=label;
                    b.addEventListener('click',()=>{if(action==='plus')cart[name]++;if(action==='minus')
                        {cart[name]--;if(cart[name]===0)delete cart[name];

                        }if(action==='remove')delete cart[name];render();
                    });td.appendChild(b);});tr.appendChild(td);body.appendChild(tr);});$('summary').textContent=`Total Items: ${count}\nGrand Total: ${money(total)}`;}$('add').addEventListener('click',()=>{
                        const name=$('product').value;cart[name]=(cart[name]||0)+1;render();});render();