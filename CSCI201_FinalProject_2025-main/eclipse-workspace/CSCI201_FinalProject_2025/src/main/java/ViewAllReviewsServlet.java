

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ViewAllReviewsServlet
 */
@WebServlet("/ViewAllReviewsServlet")
public class ViewAllReviewsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewAllReviewsServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	String username = request.getParameter("username");
	System.out.println("username param received: " + username);
	
	List<Map<String, Object>> reviews = new ArrayList<>();
	
	Connection conn = null;
	try {
	conn = DBConnection.getConnection();
	
	if (conn.isClosed()) {
		java.lang.reflect.Field connect = DBConnection.class.getDeclaredField("connection");
		connect.setAccessible(true);
		connect.set(null, null);      
		conn = DBConnection.getConnection();
	}

	String sql =
	"SELECT r.ReviewID, r.Rating, r.ReviewComment, r.ReviewDate, " +
	"       r.Upvotes, r.Downvotes, f.FoodName, dh.DiningHallName " +
	"  FROM Reviews r " +
	"  JOIN Users u ON r.UserID = u.UserID " +
	"  JOIN Foods f ON r.FoodID = f.FoodID " +
	"  JOIN DiningHalls dh ON r.DiningHallID = dh.DiningHallID " +
	" WHERE u.Username = ?";
	
	try (PreparedStatement stmt = conn.prepareStatement(sql)) {
		stmt.setString(1, username);
		try (ResultSet rs = stmt.executeQuery()) {
			while (rs.next()) {
			 Map<String, Object> r = new HashMap<>();
			 r.put("reviewID",   rs.getInt   ("ReviewID"));
			 r.put("rating",     rs.getInt   ("Rating"));
			 r.put("comment",    rs.getString("ReviewComment"));
			 Date d = rs.getDate("ReviewDate");
			 r.put("date", d != null ? d.toString() : "");
			 r.put("upvotes",    rs.getInt   ("Upvotes"));
			 r.put("downvotes",  rs.getInt   ("Downvotes"));
			 r.put("foodName",   rs.getString("FoodName"));
			 r.put("diningHall", rs.getString("DiningHallName"));
			 reviews.add(r);
			}
		}
	}
	
	} 
	catch (Exception e) {
		e.printStackTrace();
		response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
	return;
	}
	
	response.setContentType("application/json");
	try (PrintWriter out = response.getWriter()) {
		out.print("[");
		for (int i = 0; i < reviews.size(); i++) {
			Map<String,Object> r = reviews.get(i);
			out.printf(
			"{\"reviewID\":%s,\"rating\":%s,\"reviewComment\":\"%s\"," +
			"\"reviewDate\":\"%s\",\"upvotes\":%s,\"downvotes\":%s," +
			"\"foodName\":\"%s\",\"diningHall\":\"%s\"}",
			r.get("reviewID"),
			r.get("rating"),
			escapeJson((String)r.get("comment")),
			escapeJson((String)r.get("date")),
			r.get("upvotes"),
			r.get("downvotes"),
			escapeJson((String)r.get("foodName")),
			escapeJson((String)r.get("diningHall"))
			);
			if (i < reviews.size() - 1) out.print(",");
		}
		out.print("]");
	}
}

    
private String escapeJson(String s) {
	if (s == null) return "";
	return s.replace("\\","\\\\")
	 .replace("\"","\\\"")
	 .replace("\n","\\n")
	 .replace("\r","\\r")
	 .replace("\t","\\t");
}


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
