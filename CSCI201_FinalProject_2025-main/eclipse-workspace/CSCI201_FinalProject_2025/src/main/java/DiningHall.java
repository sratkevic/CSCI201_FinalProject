
public class DiningHall {
	private int diningHallID;
	private String diningHallName;
	
	private Menu breakfastMenu;
	private Menu lunchMenu;
	private Menu dinnerMenu;
	private Menu brunchMenu;
	
	public DiningHall(int diningHallID, String diningHallName) {
		this.diningHallID = diningHallID;
		this.diningHallName = diningHallName;
	}
	
	// Getters
	public int getDiningHallID() {
		return diningHallID;
	}
	
	public String getDiningHallName() {
		return diningHallName;
	}
	
	public Menu getBreakfastMenu() {
		return breakfastMenu;
	}
	
	public Menu getLunchMenu() {
		return lunchMenu;
	}
	
	public Menu getDinnerMenu() {
		return dinnerMenu;
	}
	
	public Menu getBrunchMenu() {
		return brunchMenu;
	}
	
	// Setters
	public void setBreakfastMenu(Menu breakfastMenu) {
		this.breakfastMenu = breakfastMenu;
	}
	
	public void setLunchMenu(Menu lunchMenu) {
		this.lunchMenu = lunchMenu;
	}
	
	public void setDinnerMenu(Menu dinnerMenu) {
		this.dinnerMenu = dinnerMenu;
	}
	
	public void setBrunchMenu(Menu brunchMenu) {
		this.brunchMenu = brunchMenu;
	}
}
