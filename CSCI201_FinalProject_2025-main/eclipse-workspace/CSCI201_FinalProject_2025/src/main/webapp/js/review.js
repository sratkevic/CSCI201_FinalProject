//star ratings
const stars = document.querySelectorAll('.star');
let currentRating = 0;

//hover effect
stars.forEach((star, index) => {
    star.addEventListener('mouseover', () => {
        resetStars();
        for (let i = 0; i <= index; i++) {
            stars[i].classList.add('hover');
        }
    });

    star.addEventListener('mouseout', resetStars);

    //click to lock rating (when i click a star every star before is clicked too)
    star.addEventListener('click', () => {
        currentRating = index + 1;
        stars.forEach((s, i) => {
            s.classList.toggle('selected', i < currentRating);
        });
    });
});

function resetStars() {
    stars.forEach(star => star.classList.remove('hover'));
}

//discard button
const discardButton = document.getElementById("discardButton");
discardButton.addEventListener("click", () => {
    document.querySelector(".reviewTextbox").value = ""; //clear textbox
    document.getElementById("foodSelect").selectedIndex = 0; //reset dropdown
    stars.forEach(s => s.classList.remove('selected', 'hover')); //clear stars
});


function cookie(username) {
	const value = `; ${document.cookie}`;
	const parts = value.split(`; ${username}=`);
	if (parts.length === 2) return parts.pop().split(';').shift();
	return null;
}

document.getElementById("diningHallSelect")
  .addEventListener("change", function() {
    const diningHallId = this.value;
    const foodSelect   = document.getElementById("foodSelect");

    foodSelect.innerHTML = '<option value="">Choose a food item</option>';
    if (!diningHallId) return;


    const params = new URLSearchParams();
    params.append("action",       "getFoods");
    params.append("diningHallID", diningHallId);

    fetch("reviewpage", {
      method: "POST",
      headers: { "Content-Type": "application/x-www-form-urlencoded" },
      body: params.toString()
    })
    .then(res => res.text())
    .then(text => {
      text.trim().split("\n").forEach(line => {
        const [id, name] = line.split("|");
        const opt = document.createElement("option");
        opt.value       = id;
        opt.textContent = name;
        foodSelect.appendChild(opt);
      });
    })
    .catch(err => console.error("Could not load foods:", err));
});


//post button
document.getElementById("postButton").addEventListener("click", function () {
    const selectedFood = document.getElementById("foodSelect").value;
    const reviewText = document.querySelector(".reviewTextbox").value.trim();
    const diningHallID = document.getElementById("diningHallSelect").value; 
    const username = cookie("username"); 
   

    if (!selectedFood || !reviewText || currentRating === 0) {
        alert("Please select a food item, give a rating, and write a review.");
        return;
    }

    // Prepare data to send
    const params = new URLSearchParams();
    params.append("foodId", selectedFood);
    params.append("reviewText", reviewText);
    params.append("rating", currentRating);
    params.append("foodId", selectedFood); 
    params.append("diningHallId", diningHallID); 
    params.append("username", username); 

    fetch("reviewpage", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: params.toString()
    })
    .then(response => response.text())
    .then(result => {
        console.log(result);
        alert("Review posted successfully!");
        window.location.href = "profile.html";
    })
    .catch(error => {
        console.error("Error submitting review:", error);
        alert("Failed to submit review.");
    });
});
