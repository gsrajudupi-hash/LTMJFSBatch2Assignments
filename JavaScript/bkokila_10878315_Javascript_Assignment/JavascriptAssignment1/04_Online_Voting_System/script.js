const key='assignment2_demo_vote';
const btn=document.getElementById('vote'),result=document.getElementById('result');
function lock(){
    btn.disabled=true;document.querySelectorAll('input[name=candidate]').
    forEach(x=>x.disabled=true);
}
const saved=localStorage.getItem(key);
if(saved){
    result.textContent=`Previously selected: ${saved}. Thank you for voting.`;lock();
}btn.addEventListener('click',()=>{
    const selected=document.querySelector('input[name=candidate]:checked');
    if(!selected){result.textContent='Please select a candidate.';
        return;
    }
    localStorage.setItem(key,selected.value);
    result.textContent=`Selected candidate: ${selected.value}\nThank you for voting.`;
    lock();
});