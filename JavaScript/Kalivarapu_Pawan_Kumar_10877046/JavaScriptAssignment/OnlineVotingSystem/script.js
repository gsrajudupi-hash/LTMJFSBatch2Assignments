const voteBtn = document.getElementById('voteBtn');
const result = document.getElementById('result');



voteBtn.addEventListener('click', () => {
    const selectedCandidate = document.querySelector('input[name="candidate"]:checked');
    if (selectedCandidate) {
        result.textContent =
    `You voted for ${selectedCandidate.value}. Thank you for voting!`;
        voteBtn.disabled = true;
        result.textContent = 'Thank you for voting!';
    } else {
        result.textContent = 'Please select a candidate before voting.';
    }

  

    
});