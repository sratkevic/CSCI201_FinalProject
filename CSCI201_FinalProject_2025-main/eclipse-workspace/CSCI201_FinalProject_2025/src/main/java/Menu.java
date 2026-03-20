import java.time.LocalDate;
import java.util.List;

public class Menu {
	private int menuID;
	private String menuType;
	private LocalDate menuDate;		// "Breakfast", "Lunch", "Dinner", "Brunch"
	private List<Food> foods;
	
	public Menu(int menuId, String menuType, LocalDate menuDate, List<Food> foods) {
		this.menuID = menuId;
		this.menuType = menuType;
		this.menuDate = menuDate;
		this.foods = foods;
	}
	
	// Getters
	public int getMenuID() {
		return menuID;
	}
	
	public String getMenuType() {
		return menuType;
	}
	
	public LocalDate getMenuDate() {
		return menuDate;
	}
	
	public List<Food> getFoods() {
		return foods;
	}
	
	// Setters
	public void setMenuID(int menuID) {
		this.menuID = menuID;
	}
	
	public void setMenuType(String menuType) {
		this.menuType = menuType;
	}
	
	public void setMenuDate(LocalDate menuDate) {
		this.menuDate = menuDate;
	}
	
	public void setFoods(List<Food> foods) {
		this.foods = foods;
	}
	
	// Helpers
	public void addFood(Food food) {
		this.foods.add(food);
	}
}
