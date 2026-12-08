const checkedIn=document.getElementById('checkedIn');
const checkedOut=document.getElementById('checkedOut');
const attendanceStatus=document.getElementById('attendanceStatus');
const attendanceTime=document.getElementById('attendanceTime');

const employeeId=document.getElementById('employeeId');
const employeeName=document.getElementById('employeeName');

function validateEmployeeDetails(){

    if(employeeId.value.trim() === '' || employeeName.value.trim() === '') {
        alert('Please enter both Employee ID and Name');
        return false;
    }
    return true;

}

checkedIn.addEventListener('click',function(){
    console.log('Checked In');
    if(!validateEmployeeDetails()) {
        return;
    }
    attendanceStatus.textContent = 'Checked In';
    attendanceTime.textContent = new Date().toLocaleString();
    attendanceStatus.style.color='green';
})

checkedOut.addEventListener('click',function(){
    if(!validateEmployeeDetails()) {
        return;
    }

    console.log('Checked Out');
    attendanceStatus.textContent = 'Checked Out';
    attendanceTime.textContent = new Date().toLocaleString();
    attendanceStatus.style.color='red';
})