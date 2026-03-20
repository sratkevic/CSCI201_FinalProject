

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class getUserVote
 */
@WebServlet("/getUserVote")
public class getUserVote extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public getUserVote() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String username = request.getParameter("username");
		int reviewID = Integer.parseInt(request.getParameter("reviewID"));
		
		String vote = "";
        
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
        	conn = DBConnection.getConnection();
            if (conn == null) {
                System.out.println("[HomePageServlet] ERROR: Connection is null inside getUserVote.");
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("Database connection failed inside getVote.");
                return;
            }
            stmt = conn.prepareStatement("SELECT UserID FROM Users WHERE Username = ? ");
            stmt.setString(1, username);
            rs = stmt.executeQuery();
            rs.next();
            int userID = rs.getInt("UserID");
            stmt.close();
            
            String sql = "SELECT VoteType FROM User_Vote WHERE ReviewID = ? AND UserID = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, reviewID);
            stmt.setInt(2, userID);

            rs = stmt.executeQuery();
            if (rs.next()) {
                vote = rs.getString("VoteType");
            }
        } catch (Exception e) {
            System.out.println("[HomePageServlet] ERROR during getVote: " + e.getMessage());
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
        System.out.println(vote);
        out.print("{\"VoteType\": \"" + vote + "\"}");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
