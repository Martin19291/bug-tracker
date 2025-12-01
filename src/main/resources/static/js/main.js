// confirm before status change to closed
document.addEventListener('DOMContentLoaded', function() {
    var statusForms = document.querySelectorAll('form[action*="/status"]');
    statusForms.forEach(function(form) {
        form.addEventListener('submit', function(e) {
            var select = form.querySelector('select[name="status"]');
            if (select && select.value === 'CLOSED') {
                if (!confirm('Close this ticket?')) {
                    e.preventDefault();
                }
            }
        });
    });
});
