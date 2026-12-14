const $=id=>document.getElementById(id);$('form').addEventListener('submit',e=>
    {e.preventDefault();
    const v=id=>$(id).value.trim();
    const errors={
        name:v('name')?'':'Name is required.',
        email:/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(v('email'))?'':'Enter a valid email.',
        mobile:/^\d{10}$/.test(v('mobile'))?'':'Enter exactly 10 digits.',
        password:v('password').length>=8?'':'Password must have at least 8 characters.',
        confirm:v('confirm')===v('password')?'':'Passwords do not match.'};
        let valid=true;for(const [id,msg] of Object.entries(errors)){$(id+'Err').textContent=msg;if(msg)valid=false;}$('result').textContent=valid?'Registration validated successfully!':'Please correct the highlighted fields.';$('result').className=valid?'success':'error';});