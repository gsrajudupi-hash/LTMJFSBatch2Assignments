const showPasswordElement=document.getElementById("showPassword");
const passwordElement=document.getElementById("password");

let userName1 = "admin";
let password1 = "admin123"; 

showPasswordElement.addEventListener("change", function() {
    if (this.checked) {
        passwordElement.type = "text";
    } else {
        passwordElement.type = "password";
    }
});

const loginForm= document.getElementById("loginForm");
const loginResult = document.getElementById("loginResult");

loginForm.addEventListener("submit",function(event){
    event.preventDefault();

    const userName = document.getElementById("userName").value;
    const password = document.getElementById("password").value; 

    if(userName.trim() === "" || password.trim() === "") {
        loginResult.textContent = "Please enter both username and password.";
        loginResult.style.color = "red";
    } else if(userName === userName1 && password === password1) {
        loginResult.textContent = "Welcome, admin!";
        loginResult.style.color = "green";
    } else {
        loginResult.textContent = "Invalid username or password.";
        loginResult.style.color = "red";
    }
})