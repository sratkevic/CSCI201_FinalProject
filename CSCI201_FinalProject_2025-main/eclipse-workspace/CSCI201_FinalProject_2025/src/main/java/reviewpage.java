import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Servlet implementation class reviewpage
 */
@WebServlet("/reviewpage")
public class reviewpage extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public reviewpage() {
        super();
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String reviewText = request.getParameter("reviewText");
        String ratingStr = request.getParameter("rating");
        String foodId = request.getParameter("foodId");
        String diningHallIdStr = request.getParameter("diningHallId");
        String username = request.getParameter("username"); 
        System.out.println("review text: " + reviewText); 
        System.out.println("rating str : " + ratingStr); 
        System.out.println("foodname: " + foodId); 
        System.out.println("dining hall str: " + diningHallIdStr); 
        System.out.println("username: " + username); 

        PrintWriter out = response.getWriter();
        
        if (reviewText == null || ratingStr == null || foodId == null || diningHallIdStr == null || username == null) {
            out.println("Missing parameters.");
            return;
        }

        int rating = 0;
        int diningHallId = 0;
        int userId = 0;

        try {
            rating = Integer.parseInt(ratingStr);
            diningHallId = Integer.parseInt(diningHallIdStr);
        } catch (NumberFormatException e) {
            out.println("Invalid number format.");
            return;
        }
        try {
            userId = getUserIdByUsername(username);
            if (userId == -1) {
                out.println("Username not found.");
                return;
            }

            int Id = Integer.parseInt(foodId); 
            if (Id == -1) {
                out.println("Food not found.");
                return;
            }
            if (insertReview(reviewText, rating, Id, diningHallId, userId)) {
                out.println("Review submitted successfully!");
            } else {
                out.println("Failed to submit the review.");
            }
        } catch (SQLException e) {
            out.println("Database error: " + e.getMessage());
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
}
 private int getUserIdByUsername(String username) throws SQLException, ClassNotFoundException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();  

            String query = "SELECT userID FROM Users WHERE username = ?";
            stmt = conn.prepareStatement(query);
            stmt.setString(1, username);

            rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("userID");
            } else {
                return -1;  
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        }
    }
private boolean insertReview(String reviewText, int rating, int foodId, int diningHallId, int userId) throws SQLException, ClassNotFoundException {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBConnection.getConnection();  

            String insertReviewQuery = "INSERT INTO Reviews (UserID, FoodID, DiningHallID, Rating, ReviewComment) VALUES (?, ?, ?, ?, ?)";
            stmt = conn.prepareStatement(insertReviewQuery);
            stmt.setInt(1, userId);
            stmt.setInt(2, foodId);
            stmt.setInt(3, diningHallId);
            stmt.setInt(4, rating);
            stmt.setString(5, reviewText);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0; 
        } finally {
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        }
}

private void getFoodItems(HttpServletRequest req, HttpServletResponse resp) throws IOException {
	String idStr = req.getParameter("diningHallID");
	if (idStr == null) {
		resp.sendError(400, "Missing diningHallID");
		return;
	}
	int hallId = Integer.parseInt(idStr);
	
	String sql = """
		SELECT DISTINCT f.foodID, f.foodName
		FROM Foods f
		JOIN Menu_Food mf ON f.foodID = mf.foodID
		JOIN Menus m     ON mf.menuID = m.menuID
		WHERE m.diningHallID = ? """;
	
	resp.setContentType("text/plain");
	try ( Connection conn = DBConnection.getConnection();
		PreparedStatement ps = conn.prepareStatement(sql) ) {
		ps.setInt(1, hallId);
		ResultSet rs = ps.executeQuery();
		PrintWriter out = resp.getWriter();
		while (rs.next()) {
			out.println(rs.getInt("foodID") + "|" + rs.getString("foodName"));
		}
	
	} 
	catch (Exception e) {
		resp.sendError(500, e.getMessage());
	}
}


    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
  
        String action = request.getParameter("action");
        if ("getFoods".equals(action)) {
            getFoodItems(request, response);
            return;
        } else {
            doGet(request, response); 
        }
    }
}
