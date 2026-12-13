const $=id=>document.getElementById(id);
      $('show').addEventListener('change',()=>{
        $('password').type=$('show').checked?'text':'password';
    });
    $('form').addEventListener('submit',e=>{e.preventDefault();
        const ok=$('username').value.trim()==='admin'&&$('password').value==='Admin@123';$('result').textContent=ok?'Welcome, admin!':'Invalid username or password.';$('result').className='result '+(ok?'success':'error');

    });