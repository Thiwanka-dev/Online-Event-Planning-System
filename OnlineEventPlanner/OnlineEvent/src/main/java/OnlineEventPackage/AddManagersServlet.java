package OnlineEventPackage;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AddManagersServlet")
public class AddManagersServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get form data
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String role = request.getParameter("role");

        // Validate fields
        if (username == null || password == null || email == null || role == null ||
            username.isEmpty() || password.isEmpty() || email.isEmpty() || role.isEmpty()) {
            
            request.setAttribute("error", "All fields are required.");
            request.getRequestDispatcher("AdminDashboard.jsp").forward(request, response);
            return;
        }

        // Check for duplicate username
        if (UserController.usernameExists(username)) {
            request.setAttribute("error", "Username already exists. Please choose another one.");
            request.getRequestDispatcher("AdminDashboard.jsp").forward(request, response);
            return;
        }

        // Try to add manager
        boolean success = UserController.addManager(username, password, email, role);

        if (success) {
            // Optionally refresh manager list in session here
            response.sendRedirect("AdminDashboardServlet"); 
        } else {
            request.setAttribute("error", "Failed to add manager. Please try again.");
            request.getRequestDispatcher("AdminDashboard.jsp").forward(request, response);
        }
    }
}
