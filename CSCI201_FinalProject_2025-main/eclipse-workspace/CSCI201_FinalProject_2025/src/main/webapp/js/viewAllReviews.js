function reviewCloseBtn() {
	window.location.href = "profile.html";
}

const reviewCloseButton = document.getElementById("review-close-btn");
reviewCloseButton.addEventListener("click", reviewCloseBtn);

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

document.addEventListener("DOMContentLoaded", function () {
    const username = getCookie("username");
    const reviewContainer = document.getElementById("all-reviews");

    fetch(`ViewAllReviewsServlet?username=${encodeURIComponent(username)}`)
		.then(response => {
		    if (!response.ok) {
		      throw new Error("network response error");
		    }
		    return response.json();
		  })
		  .then(reviews => {		      
		      // clear existing content
		      reviewContainer.innerHTML = "";

		      // create scrollable container
		      const scrollContainer = document.createElement("div");
		      scrollContainer.style.overflowY = "auto";
			  scrollContainer.style.maxHeight = "600px";
		      scrollContainer.style.padding = "30px 40px";
		      scrollContainer.style.width = "100%";
			  scrollContainer.style.backgroundColor = "#f4f4f4";

		      // append reviews
			  if (reviews.length === 0) {
			      const noReviewsMessage = document.createElement("p");
			      noReviewsMessage.textContent = "No reviews yet.";
			      noReviewsMessage.style.fontStyle = "italic";
			      noReviewsMessage.style.color = "gray";
			      noReviewsMessage.style.textAlign = "center";
			      scrollContainer.appendChild(noReviewsMessage);
			  } else {
			      reviews.forEach(review => {
			          const card = document.createElement("div");
			          card.className = "review-card";
			          card.innerHTML = `
					  		<div class="review">
					          <div class="review-stars">${renderStars(review.rating)}</div>
					          <div class="review-header">
					            <div class="review-title">${review.diningHall} | ${review.foodName}</div>
					            <div class="vote">
					            <span class="count">${Number(review.upvotes)}</span>
					              <button class="vote-btn">▲</button>
					             <span class="count">${Number(review.downvotes)}</span>
					              <button class="vote-btn">▼</button>
					            </div>
					          </div>
							  <div class="review-content">${review.reviewComment}</div>
					        </div>
			          `;
			          scrollContainer.appendChild(card);
			      });
			  }

		      reviewContainer.appendChild(scrollContainer);
		  })
		  .catch(error => {
		    console.error("failed to fetch reviews:", error);
			reviewContainer.innerHTML = "<p style='color: red;'>Error loading reviews.</p>";
		  });
});
