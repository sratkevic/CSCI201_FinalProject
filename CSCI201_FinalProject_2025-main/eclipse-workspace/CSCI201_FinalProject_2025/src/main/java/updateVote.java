

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.concurrent.locks.ReentrantLock;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/*
 * 
 * MUST USE vote=up or vote=down
* home/updateVote?vote=up&reviewId=abc&username=abc&voteType=up
* 		Will reverse existing upvote. If the user has already upvoted, it will subtract the upvote.
*		WLOG, let's assume the user has not upvoted. It does these tasks: 		
* 		Adds upvote for a review. 
* 		Also adds review in list of upvoted reviews for the user.
* 		Returns new upvote value.
* 
* 		If user has downvoted, this will remove the downvote and add an upvote. 
* 		ex.
* 		{
* 			"upvotes": 67,
* 			"downvotes": 13
* 		}
* 		Please note this may not be the upvote before + 1, 
* 		as upvotes could occur in between.
* 
* home?vote=down&reviewId=abc&userId=abc
* 		Does the same thing as listed above, except for downvotes.
*/
@WebServlet("/updateVote")
public class updateVote extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private final ReentrantLock lock = new ReentrantLock();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public updateVote() {
        super();
        // TODO Auto-generated constructor stub
    }
    
    private int getUpvote(Connection conn, PreparedStatement st, ResultSet rs, int reviewId) throws SQLException {
    	System.out.println("getUpvote called for: " + reviewId);
    	st = conn.prepareStatement("SELECT Upvotes FROM Reviews WHERE ReviewID = ?");
		st.setInt(1, reviewId);
		rs = st.executeQuery();
		if (rs.next()) {
			return rs.getInt("Upvotes");
		} else {
			return 0;
		}
    }
    
    private int getDownvote(Connection conn, PreparedStatement st, ResultSet rs, int reviewId) throws SQLException {
    	st = conn.prepareStatement("SELECT Downvotes FROM Reviews WHERE ReviewID = ?");
    	System.out.println("getDownvote called for: " + reviewId);
		st.setInt(1, reviewId);
		rs = st.executeQuery();
		if (rs.next()) {
			return rs.getInt("Downvotes");
		} else {
			return 0;
		}
    }
    
    private void upvote(Connection conn, PreparedStatement st, int val, int reviewId) throws SQLException {
    	System.out.println("upvote called for: " + reviewId);
    	st = conn.prepareStatement("UPDATE Reviews SET Upvotes = Upvotes + ? WHERE ReviewId = ?");
		st.setInt(1,  val);
		st.setInt(2, reviewId);
		st.executeUpdate();
    }
    
    private void downvote(Connection conn, PreparedStatement st, int val, int reviewId) throws SQLException {
    	System.out.println("downvote called for: " + reviewId);
    	st = conn.prepareStatement("UPDATE Reviews SET Downvotes = Downvotes + ? WHERE ReviewID = ?");
		st.setInt(1,  val);
		st.setInt(2, reviewId);
		st.executeUpdate();
    }
    
    private void insertVote(Connection conn, PreparedStatement st, int uid, int rid, String v) throws SQLException {
    	if (uid == -1) return;
    	System.out.println("insertVote called for: " + rid);
    	st = conn.prepareStatement("INSERT INTO User_Vote (UserID, ReviewID, VoteType) VALUES (?, ?, ?)");
		st.setInt(1, uid);
		st.setInt(2, rid);
		st.setString(3, v);
		st.executeUpdate();
    }
    
    private void removeVote(Connection conn, PreparedStatement st, int uid, int rid) throws SQLException {
    	if (uid == -1) return;
    	System.out.println("removeVote called for: " + rid);
    	st = conn.prepareStatement("DELETE FROM User_Vote WHERE ReviewID = ? AND UserID = ?");
		st.setInt(1, rid);
		st.setInt(2, uid);
		st.executeUpdate();
    }
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String vote = request.getParameter("vote");
		int reviewId = Integer.parseInt(request.getParameter("reviewId"));
		String username = request.getParameter("username");
		String voteType = request.getParameter("voteType");
		System.out.println("updateVote for review #" + reviewId + ". The user voteType is " + voteType);
		int userId = -1;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		PrintWriter wr = response.getWriter();
		response.setContentType("application/json");

		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			conn = DBConnection.getConnection();
			
			if (!username.equals("")) {
	            st = conn.prepareStatement("SELECT UserID FROM Users WHERE Username = ? ");
	            st.setString(1, username);
	            rs = st.executeQuery();
	            rs.next();
	            userId = rs.getInt("UserID");
	            st.close();
			}
            /*
			st = conn.prepareStatement("SELECT VoteType\n"
					+ "FROM User_Vote r\n"
					+ "WHERE UserID = ? AND ReviewID = ?\n");
			st.setInt(1, userId);
			st.setInt(2, reviewId);
			rs = st.executeQuery();
			String voteType = "";
			*/
			lock.lock();
			try {
				if (vote.equals("up")) {
					if (voteType.equals("up")) {
							System.out.println("Upvote => remove upvote.");
							// There is an upvote. Remove upvote.
							removeVote(conn, st, userId, reviewId);
							upvote(conn, st, -1, reviewId);
					}
					else if (voteType.equals("down")) {
							// Remove downvote.
							System.out.println("Downvote => remove downvote and add upvote.");
							removeVote(conn, st, userId, reviewId);
							downvote(conn, st, -1, reviewId);
							
							// Add upvote.
							insertVote(conn, st, userId, reviewId, "up");
							upvote(conn, st, 1, reviewId);
					}	
					else {
						// No vote has occurred. Add upvote.
						//.close();
						System.out.println("No vote => add upvote.");
						insertVote(conn, st, userId, reviewId, "up");
						upvote(conn, st, 1, reviewId);
					}
				} else if (vote.equals("down")) {
						
						if (voteType.equals("up")) {
							// Remove upvote.
							removeVote(conn, st, userId, reviewId);
							upvote(conn, st, -1, reviewId);
							
							// Add downvote.
							insertVote(conn, st, userId, reviewId, "down");
							downvote(conn, st, 1, reviewId);
						}
						else if (voteType.equals("down")) {
							// There is a downvote. Remove downvote.
							removeVote(conn, st, userId, reviewId);
							downvote(conn, st, -1, reviewId);
						}
						else {
						// No vote has occurred. Add downvote.
						//st.close();
						
						insertVote(conn, st, userId, reviewId, "down");
						downvote(conn, st, 1, reviewId);
					}
				}
				else {
					wr.write("Vote must be up or down.");
					wr.flush();
					return;
				}
			} finally {
				lock.unlock();
			}
			
			int upvote = getUpvote(conn, st, rs, reviewId);
			int downvote = getDownvote(conn, st, rs, reviewId);
			wr.write("{ \"upvotes\": " + upvote + ", \"downvotes\": " + downvote + " }");
			wr.flush();
			
		} catch (SQLException sqle) {
			System.out.println(sqle.getMessage());
		} finally {
			try {
				if (st != null) {
					st.close();
				}
				if (rs != null) {
					rs.close();
				}
			} catch (SQLException sqle) {
				response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
				System.out.println(sqle.getMessage());
			}
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
