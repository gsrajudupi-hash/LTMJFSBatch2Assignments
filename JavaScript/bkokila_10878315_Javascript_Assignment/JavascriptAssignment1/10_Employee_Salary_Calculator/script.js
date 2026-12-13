const $=id=>document.getElementById(id);$('calculate').addEventListener('click',()=>{
    const name=$('name').value.trim(),
            basic=Number($('basic').value);if(!name||$('basic').value===''||!Number.isFinite(basic)||basic<0){$('slip').textContent='Enter a name and valid nonnegative basic salary.';
                return;}
    const hra=basic*.20,
          da=basic*.15,
          pf=basic*.12,
          tax=200,
          gross=basic+hra+da,
          deductions=pf+tax,
          net=gross-deductions;
    const fmt=n=>'₹'+n.toFixed(2);$('slip').textContent=`SALARY SLIP\nEmployee: ${name}\nBasic Salary: ${fmt(basic)}\nHRA (20%): ${fmt(hra)}\nDA (15%): ${fmt(da)}\nGross Salary: ${fmt(gross)}\nPF (12%): ${fmt(pf)}\nProfessional Tax: ${fmt(tax)}\nTotal Deductions: ${fmt(deductions)}\nNet Salary: ${fmt(net)}`;});