function hash(password) {
    let hash = 0;
    for (let i = 0; i < password.length; i++) {
        hash ^= password.charCodeAt(i);
    }
    return hash.toString(16);  
}
document.addEventListener('DOMContentLoaded', function() {
    const loginForm = document.getElementById('loginForm');
    const usernameInput = document.getElementById('username');
    const passwordInput = document.getElementById('password');
    const usernameError = document.getElementById('usernameError');
    const passwordError = document.getElementById('passwordError');

    loginForm.addEventListener('submit', function(event) {
        event.preventDefault();
        
        // Hide error messages
        usernameError.style.display = 'none';
        passwordError.style.display = 'none';
        
		// Checking if username and password is not empty and is valid
		let isValid = true;
        if (usernameInput.value.trim().length === 0) {
            usernameError.style.display = 'block';
            isValid = false;
        }  
        if (passwordInput.value.trim().length === 0) {
            passwordError.style.display = 'block';
            isValid = false;
        }
        if (isValid) {
        	// hashing the password to be sent to the backend 
        	const hashed = hash(passwordInput.value.trim());

			// Create URL parameters with username and password
			const params = new URLSearchParams();
			params.append('username', usernameInput.value.trim());
			params.append('password', hashed);

			fetch('Login', {
			    method: 'POST',
			    headers: {
			        'Content-Type': 'application/x-www-form-urlencoded'
			    },
			    body: params.toString()
			})
            .then(response => response.text())
            .then(data => {
                if (data.trim() === 'success') {
                	// resetting the cookie to empty 
                	document.cookie = "username="; 
                	console.log(document.cookie); 
                	// setting a cookie to hold the logged in state of the user 
                	document.cookie = "username=" + usernameInput.value.trim(); 
                	console.log('user logged in'); 
                	console.log('cookie set'); 
                	console.log(document.cookie); 
                
                    // Redirect to homepage when successful
                    window.location.href = 'homepage.html';
                } 
				else {
                    alert(data);
                }
            })
            .catch(error => {
                console.error(error);
                alert('An error occurred');
            });
        }
    });
});