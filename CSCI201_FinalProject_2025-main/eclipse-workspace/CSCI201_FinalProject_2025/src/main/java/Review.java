import java.time.LocalDate;

public class Review {
	private int reviewID;
	private int userID;
	private int foodID;
	private int diningHallID;
	private int rating;
	private String reviewComment;
	private LocalDate reviewDate;
	private int upvotes;
	private int downvotes;
	
	public Review(int reviewID, int userID, int foodID, int diningHallID, int rating,
				  String reviewComment, LocalDate reviewDate, int upvotes, int downvotes) {
		this.reviewID = reviewID;
		this.userID = userID;
		this.foodID = foodID;
		this.diningHallID = diningHallID;
		this.rating = rating;
		this.reviewComment = reviewComment;
		this.reviewDate = reviewDate;
		this.upvotes = upvotes;
		this.downvotes = downvotes;
	}
	
	// Getters
	public int getReviewID() {
		return reviewID;
	}
	
	public int getUserID() {
        return userID;
    }
	
	public int getFoodID() {
        return foodID;
    }
	
	public int getDiningHallID() {
        return diningHallID;
    }
	
	public int getRating() {
        return rating;
    }
	
	public String getReviewComment() {
        return reviewComment;
    }
	
	public LocalDate getReviewDate() {
        return reviewDate;
    }
	
	public int getUpvotes() {
        return upvotes;
    }
	
	
	public int getDownvotes() {
        return downvotes;
    }
	
	// Setters
	public void setReviewID(int reviewID) {
        this.reviewID = reviewID;
    }
	
	public void setUserID(int userID) {
        this.userID = userID;
    }
	
	public void setFoodID(int foodID) {
        this.foodID = foodID;
    }
	
	public void setDiningHallID(int diningHallID) {
        this.diningHallID = diningHallID;
    }
	
	public void setRating(int rating) {
        this.rating = rating;
    }
	
	public void setReviewComment(String reviewComment) {
        this.reviewComment = reviewComment;
    }
	
	public void setReviewDate(LocalDate reviewDate) {
        this.reviewDate = reviewDate;
    }
	
	public void setUpvotes(int upvotes) {
        this.upvotes = upvotes;
    }
	public void setDownvotes(int downvotes) {
        this.downvotes = downvotes;
    }
}
