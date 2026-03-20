function getCookie(name) {
	const value = `; ${document.cookie}`;
	const parts = value.split(`; ${name}=`);
	if (parts.length === 2) return parts.pop().split(';').shift();
	return null;
}

function renderStars(rating) {
  const rounded = Math.round(rating);
  return "★".repeat(rounded) + "☆".repeat(5 - rounded);
}

document.addEventListener("DOMContentLoaded", function() {
	const username = getCookie("username");
	
	if (username) {
		fetch(`GetUserInfoServlet?username=${encodeURIComponent(username)}`)
		.then(response => response.json())
		.then(user => {
			document.getElementById("display-username").textContent = user.username;
			document.getElementById("display-email").textContent = user.email;
		})
		.catch(error => {
			console.log("Failed to get username/email");
		});
	}
	
	// closeBtn directs user --> home.html when "x" is clicked
	function closeBtn() {
		window.location.href = "homepage.html";
	}
	
	const closeButton = document.getElementById("close-btn");
	closeButton.addEventListener("click", closeBtn);
	
	//*------------------------------------------------------------------------------------------------------*//
	
	// viewBtn directs user --> viewAllReviews.html when "View All" is clicked"
	function viewAllBtn() {
		window.location.href = "viewAllReviews.html";
	}
	
	const viewAllButton = document.getElementById("view-all-btn");
	viewAllButton.addEventListener("click", viewAllBtn);
	
	//*------------------------------------------------------------------------------------------------------*//
	
	// logoutBtn clears cookies to log user out when "Log Out" is clicked"
	function logoutBtn() {
		document.cookie = "username="
		console.log("user logged out");
		window.location.href = "homepage.html";
	}
	
	const logoutButton = document.getElementById("action-btn");
	logoutButton.addEventListener("click", logoutBtn);
	
	//*------------------------------------------------------------------------------------------------------*//

});