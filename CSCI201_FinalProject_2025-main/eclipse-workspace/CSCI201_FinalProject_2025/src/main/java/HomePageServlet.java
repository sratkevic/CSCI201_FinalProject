import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/home")
public class HomePageServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
                            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("getReviews".equals(action)) {
            getReviews(request, response);
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("Invalid action parameter.");
        }
    }
    
    // Assumes FoodID must exist.
    private String getFoodInfo(int foodID) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
        	conn = DBConnection.getConnection();
        	stmt = conn.prepareStatement("SELECT FoodName, FoodDescription FROM Foods WHERE FoodID = ?");
        	stmt.setInt(1, foodID);
        	rs = stmt.executeQuery();
        	rs.next();
        	return "\"foodName\": \"" + rs.getString("FoodName") + "\", \"foodDescription\":\"" + rs.getString("FoodDescription")  + "\",";

        } catch (Exception e) {
            System.out.println("[HomePageServlet] ERROR during getReviews: " + e.getMessage());
            e.printStackTrace();
            return "bad";
        } finally {
        	
			try {
				if (rs != null) {
					rs.close();
				}
				if (stmt != null) {
					stmt.close();
				}

			} catch (SQLException sqle) {
				System.out.println(sqle.getMessage());
			}
        }
    }

    private void getReviews(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String diningHallName = request.getParameter("diningHall");
        String foodName = request.getParameter("food");

        System.out.println("[HomePageServlet] diningHallName = " + diningHallName);
        System.out.println("[HomePageServlet] foodName = " + foodName);

        List<Review> reviews = new ArrayList<>();
        
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
        	conn = DBConnection.getConnection();
            if (conn == null) {
                System.out.println("[HomePageServlet] ERROR: Connection is null inside getReviews.");
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("Database connection failed inside getReviews.");
                return;
            }

            String sql;
            // 		st.setString(2,  GlobalState.date);

            if (foodName != null && !foodName.isEmpty()) {
                sql = "SELECT * FROM Reviews WHERE foodID IN (SELECT foodID FROM Foods WHERE foodName = ?) " +
                      "AND foodID IN (SELECT foodID FROM Foods WHERE foodID IN " +
                      "(SELECT foodID FROM Menu_Food WHERE menuID IN " +
                      "(SELECT menuID FROM Menus WHERE diningHallID IN " +
                      "(SELECT diningHallID FROM DiningHalls WHERE diningHallName = ?))))" +
                      "AND diningHallID IN (SELECT diningHallID FROM DiningHalls WHERE diningHallName = ?)";
                stmt = conn.prepareStatement(sql);
                stmt.setString(1, foodName);
                stmt.setString(2, diningHallName);
                stmt.setString(3, diningHallName);
            } else {
                sql = "SELECT * FROM Reviews WHERE foodID IN " +
                      "(SELECT foodID FROM Foods WHERE foodID IN " +
                      "(SELECT foodID FROM Menu_Food WHERE menuID IN " +
                      "(SELECT menuID FROM Menus WHERE diningHallID IN " +
                      "(SELECT diningHallID FROM DiningHalls WHERE diningHallName = ?) AND MenuDate = ?)))" +
                      "AND diningHallID IN (SELECT diningHallID FROM DiningHalls WHERE diningHallName = ?)";
                stmt = conn.prepareStatement(sql);
                stmt.setString(1, diningHallName);
                stmt.setString(2,  GlobalState.date);
                stmt.setString(3, diningHallName);
            }

            System.out.println("[HomePageServlet] Running SQL: " + sql);

            rs = stmt.executeQuery();

            while (rs.next()) {
            	System.out.println("Review found!");
                Review review = new Review(
                    rs.getInt("reviewID"),
                    rs.getInt("userID"),
                    rs.getInt("foodID"),
                    rs.getInt("diningHallID"),
                    rs.getInt("rating"),
                    rs.getString("reviewComment"),
                    rs.getDate("reviewDate").toLocalDate(),
                    rs.getInt("upvotes"),
                    rs.getInt("downvotes")
                );
                reviews.add(review);
            }
        } catch (Exception e) {
            System.out.println("[HomePageServlet] ERROR during getReviews: " + e.getMessage());
            e.printStackTrace();
        } finally {
			try {
				if (rs != null) {
					rs.close();
				}
				if (stmt != null) {
					stmt.close();
				}
			} catch (SQLException sqle) {
				response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
				System.out.println(sqle.getMessage());
			}
        }

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.print("[");
        for (int i = 0; i < reviews.size(); i++) {
            Review r = reviews.get(i);
        	System.out.println(r.getReviewID());
            out.print("{");
            out.print("\"reviewID\":" + r.getReviewID() + ",");
            out.print("\"userID\":" + r.getUserID() + ",");
            out.print("\"foodID\":" + r.getFoodID() + ",");
            out.print("\"diningHallID\":" + r.getDiningHallID() + ",");
            out.print(getFoodInfo(r.getFoodID()));
            out.print("\"rating\":" + r.getRating() + ",");
            out.print("\"reviewComment\":\"" + escapeJson(r.getReviewComment()) + "\",");
            out.print("\"reviewDate\":\"" + r.getReviewDate().toString() + "\",");
            out.print("\"upvotes\":" + r.getUpvotes()  + ",");
            out.print("\"downvotes\":" + r.getDownvotes());
            out.print("}");
            if (i != reviews.size() - 1) {
                out.print(",");
            }
        }
        out.print("]");
    }

    // Helper function to escape special characters in JSON
    private String escapeJson(String text) {
        if (text == null) return "";
        return text.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
