package OnlineEventPackage;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.sql.*;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	    String username = request.getParameter("username");
	    String password = request.getParameter("password");
	    String email = request.getParameter("email");
	    String role = "Guest"; 
	
	    try (Connection con = dbConnection.getConnection()) {
	    	
	      String checkQuery = "SELECT * FROM users WHERE username=?";
	      PreparedStatement checkStmt = con.prepareStatement(checkQuery);
	      checkStmt.setString(1, username);
	      ResultSet rs = checkStmt.executeQuery();
	
	      if (rs.next()) {
	    	  
	        response.sendRedirect("Register.jsp?error=Username already exists");
	        return;
	        
	      }
	
	      String query = "INSERT INTO users (username, password, email, role) VALUES (?, ?, ?, ?)";
	      PreparedStatement stmt = con.prepareStatement(query);
	      stmt.setString(1, username);
	      stmt.setString(2, password);
	      stmt.setString(3, email);
	      stmt.setString(4, role);
	
	      stmt.executeUpdate();
	      response.sendRedirect("Login.jsp?success=Registered successfully");
	      
	    }catch (Exception e) {
	    	
	      e.printStackTrace();
	      response.sendRedirect("Register.jsp?error=Server error");
	      
	    }
	}
	
}
