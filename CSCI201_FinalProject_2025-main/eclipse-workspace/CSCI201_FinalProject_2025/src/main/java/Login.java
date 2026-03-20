

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Login
 */
@WebServlet("/Login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		// receiving credentials from the front-end for verification 
		String username = request.getParameter("username"); 
		String password = request.getParameter("password"); 
		PrintWriter out = response.getWriter(); 
		
		// checking the database with the given user credentials 
		if(userexists(username, password)) {
			// correct user-name and password 
			out.println("success"); 
		}
		else {
			out.println("Incorrect username or password."); 
		}

		
	}
	boolean userexists(String username, String password) {
		Statement st = null; 
		Connection conn = null; 
		ResultSet rs = null; 
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DBConnection.getConnection();
			st = conn.createStatement();
			rs = st.executeQuery("SELECT * FROM Users WHERE Username='" + username + "' AND UserPassword='" + password + "'");
			if(rs.next()) {
				return true; 	
			}
			else {
				return false; 
			}
		} 
		catch (SQLException | ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			try {
			if(rs != null) rs.close(); 
			if(st != null) st.close(); 
			}
			catch(SQLException sqle) {
				sqle.printStackTrace();
			}
		}
		return false; 
		
	}
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Login() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
