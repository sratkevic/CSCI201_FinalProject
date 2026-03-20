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
 * Servlet implementation class Register
 */
@WebServlet("/Register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		PrintWriter out = response.getWriter(); 
		
		// receiving user input fields from the front-end 
		String username = request.getParameter("username");
		String email = request.getParameter("email"); 
		String password = request.getParameter("password"); 

		
		// checking all user input fields 
		boolean canregister = true;
		// making sure user name is not empty 
		if(empty(username)) {
			out.println("A username is required."); 
			canregister = false; 
		}
		// email is not empty 
		if(empty(email)) {
			out.println("A valid email is required."); 
			canregister = false; 	
		}
		// email is not empty and is formatted correctly 
		if(!empty(email) && !isvalidformat(email)) {
			out.println("Email is not valid.");
			canregister = false; 
		}
		// email is valid, checking database for existence 
		if(!empty(email) && isvalidformat(email) && emailexists(email)) {
			out.println("A user is already registered with this email."); 
			canregister = false; 
		}
		// checking that password field 
		if(empty(password)) {
			out.println("A password is required."); 
			canregister = false; 
		}
		// after all checks, seeing if the user can finally be registered 
		if(canregister) {
			// registering the user 
			if(Registeruser(username, password, email)) {
				System.out.println("User added to the database"); 
				// sending success message to the front-end 
				out.println("Success"); 
			}
			else {
				System.out.println("Problem encountered. User was not added"); 
			}
		}
		
	}
	boolean Registeruser(String username, String password, String email)  {
		Statement st = null; 
		Connection conn = null; 
		boolean registered = false; 
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DBConnection.getConnection(); 
			st = conn.createStatement(); 
			int result = st.executeUpdate("INSERT INTO Users(Username, Email, UserPassword) VALUES ('" + username + "', '" + email + "', '" + password + "')");
			if(result == 1) registered = true; 
		}
		catch(SQLException sqle) {
			System.out.println(sqle.getMessage());
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			if(st != null)
				try {
					st.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} 
		}
		
		
		return registered; 
	}
	boolean emailexists(String email) {
		Statement st = null; 
		ResultSet rs = null; 
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DBConnection.getConnection();
			st = conn.createStatement(); 
			rs = st.executeQuery("SELECT * FROM Users WHERE email='" + email + "'"); 
			if(rs.next()) {
				// email already exists in the database
				if(rs != null) rs.close(); 
				if(st != null) st.close(); 
				return true; 
			}
			else {
				if(rs != null) rs.close(); 
				if(st != null) st.close(); 
				return false; 
			}
			
		}
		catch(SQLException | ClassNotFoundException sqle) {
			System.out.println(sqle.getMessage()); 
		}	
		return false;
	
	}
	boolean empty(String value) {
		if(value != null && !value.equals("")) return false; 
		else return true; 
	}
	protected boolean isvalidformat(String email) {
		if(email == null) return false; 
		return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
	}
	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Register() {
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
