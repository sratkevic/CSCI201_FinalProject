import java.util.List;

public class Food {
	private int foodID;
	private String foodName;
	private String foodDescription;
	private List<Category> categories; // Ex: Vegan, Halal, etc.
	private List<Review> reviews;
	
	public Food(int foodID, String foodName, String foodDescription) {
		this.foodID = foodID;
		this.foodName = foodName;
		this.foodDescription = foodDescription;
	}
	
	// Getters
	public int getFoodID() {
		return foodID;
	}
	
	public String getFoodName() {
		return foodName;
	}
	
	public String getFoodDescription() {
		return foodDescription;
	}
	
	public List<Category> getCategories() {
		return categories;
	}
	
	public List<Review> getReviews() {
		return reviews;
	}
	
	// Setters
	public void setFoodID(int foodID) {
		this.foodID = foodID;
	}

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public void setFoodDescription(String foodDescription) {
        this.foodDescription = foodDescription;
    }

    public void setCategories(List<Category> categories) {
        this.categories = categories;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }
}
