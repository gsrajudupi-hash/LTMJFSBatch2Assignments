const studentForm=document.getElementById('studentForm');

const studentName=document.getElementById('studentName');
const nameError=document.getElementById('nameError');

const studentEmail=document.getElementById('studentEmail');
const emailError=document.getElementById('emailError');
const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

const studentPhone=document.getElementById('studentPhone');
const numberError=document.getElementById('numberError');
const numberPattern=/^[0-9]{10}$/;

const studentPassword=document.getElementById('studentPassword');
const passwordError=document.getElementById('passwordError');
const studentConfirmPassword=document.getElementById('studentConfirmPassword');
const confirmPasswordError=document.getElementById('confirmPasswordError');


studentForm.addEventListener("submit",function(event){
    event.preventDefault();

    let isValid=true;
    
    //Name Validation
    if(studentName.value.trim()===""){
        nameError.textContent="Name is required";
        isValid=false;
    }else{
        nameError.textContent="";
    }

    //Email Validation
    if(studentEmail.value.trim()===""){
        emailError.textContent="Email field is required"
        isValid=false;
    }else if(!emailPattern.test(studentEmail.value.trim())){
        isValid=false;
        emailError.textContent="Email Format is incorrect";
    }else{
        emailError.textContent="";
    }

    //Phone Validation
    if(studentPhone.value.trim()===""){
        numberError.textContent="Phone Number is Required"
        isValid=false;
    }else if(!numberPattern.test(studentPhone.value.trim())){
        numberError.textContent="Phone number must contain exactly 10 digits";
        isValid=false;
    }else{
        numberError.textContent="";
    }

    //Password Validation
    if(studentPassword.value.trim()===""){
        passwordError.textContent="Password is required";
        isValid=false;
    }else if(studentPassword.value.length<8){
        passwordError.textContent="Password must contain at least 8 characters";
        isValid=false;
    }else{
        passwordError.textContent="";
    }

    //Confirm Password Validation
    if(studentConfirmPassword.value.trim()===""){
        confirmPasswordError.textContent="Please confirm your password";
        isValid=false;
    }else if(studentPassword.value !== studentConfirmPassword.value){
        confirmPasswordError.textContent="Password and Confirm Password must be same";
        isValid=false;
    }else{
        confirmPasswordError.textContent="";
    }

    if(isValid){
        alert("Registration Successful");
        studentForm.reset();
    }







});






