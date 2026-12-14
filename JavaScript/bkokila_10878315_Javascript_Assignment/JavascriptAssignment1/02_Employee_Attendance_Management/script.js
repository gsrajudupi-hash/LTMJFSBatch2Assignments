const $ = id => document.getElementById(id);
function mark(type) {
    const id = $('id').value.trim(),
        name = $('name').value.trim(); if (!id || !name) {
            $('details').textContent = 'Please enter employee ID and name.';
            return;
        } const now = new Date().toLocaleString(); $('status').textContent = type === 'in' ? 'Checked In' : 'Checked Out'; $('status').className = 'badge ' + type; $('details').textContent = `Employee: ${name} (${id})\n${type === 'in' ? 'Check In' : 'Check Out'}: ${now}`;
} $('in').addEventListener('click', () => mark('in')); $('out').addEventListener('click', () => mark('out'));