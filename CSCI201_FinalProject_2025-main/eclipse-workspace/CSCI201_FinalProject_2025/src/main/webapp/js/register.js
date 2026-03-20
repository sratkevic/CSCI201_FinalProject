function hash(password) {
    let hash = 0;
    for (let i = 0; i < password.length; i++) {
        hash ^= password.charCodeAt(i);
    }
    return hash.toString(16);  
}
document.addEventListener('DOMContentLoaded', function() {
    const registerForm = document.getElementById('registerForm');
    const usernameInput = document.getElementById('username');
    const emailInput = document.getElementById('email');
    const passwordInput = document.getElementById('password');
    const usernameError = document.getElementById('usernameError');
    const emailError = document.getElementById('emailError');
    const passwordError = document.getElementById('passwordError');
    const successMessage = document.getElementById('successMessage');
	const alreadyAccount = document.getElementById('alreadyAccount');

    registerForm.addEventListener('submit', function(event) {
        event.preventDefault();

        // Hide error messages
		usernameError.style.display = 'none';
		emailError.style.display = 'none';
		passwordError.style.display = 'none';
			
        // Checking if username, email, and password is not empty and is valid
        let isValid = true;
        if (usernameInput.value.trim().length === 0) {
            usernameError.style.display = 'block';
            isValid = false;
        }
        if (emailInput.value.trim().length === 0) {
            emailError.textContent = 'Email is required';
            emailError.style.display = 'block';
            isValid = false;
        } else if (!emailInput.checkValidity()) {
            emailError.textContent = 'Invalid email format';
            emailError.style.display = 'block';
            isValid = false;
        } else if (!emailInput.value.trim().toLowerCase().endsWith('@usc.edu')) {
            emailError.textContent = 'Please enter a USC email';
            emailError.style.display = 'block';
            isValid = false;
		}
        if (passwordInput.value.trim().length === 0) {
            passwordError.style.display = 'block';
            isValid = false;
        }
        if (isValid) {
        	// hashing the user's password using CryptoJSLibrary 
        	const hashed = hash(passwordInput.value.trim()); 
            // Create URL parameters with username and password
            const params = new URLSearchParams();
            params.append('username', usernameInput.value.trim());
            params.append('email', emailInput.value.trim());
            params.append('password', hashed);

            fetch('Register', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded'
                },
                body: params.toString()
            })
            .then(response => response.text())
            .then(data => {
                if (data.trim().includes('Success')){
                console.log('success'); 
                
					// Set up all new messages
                    successMessage.style.display = 'block';
					alreadyAccount.style.display = 'none';
                    registerForm.style.display = 'none';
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