package OnlineEventPackage;

import java.io.IOException;
import javax.servlet.http.*;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        try (Connection con = dbConnection.getConnection()) {

            String query = "SELECT * FROM users WHERE username=? AND password=? AND role=?";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, role);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                HttpSession session = request.getSession();
                session.setAttribute("username", username);
                session.setAttribute("role", role);

                // Redirect to corresponding dashboards with loginSuccess flag
                switch (role) {
                    case "Admin":
                        response.sendRedirect("AdminDashboardServlet?loginSuccess=true");
                        break;
                    case "Event Manager":
                        response.sendRedirect("EventDashboardServlet?loginSuccess=true");
                        break;
                    case "Venue Manager":
                        response.sendRedirect("GetAllVenuesServlet?loginSuccess=true");
                        break;
                    case "Vendor Manager":
                        response.sendRedirect("vendorListServlet?loginSuccess=true");
                        break;
                    case "Guest Manager":
                        response.sendRedirect("GuestGetAllServlet?loginSuccess=true");
                        break;
                    case "Guest":
                        response.sendRedirect("Home.jsp?loginSuccess=true");
                        break;
                    default:
                        response.sendRedirect("Login.jsp?error=Invalid+role");
                }

            } else {
                // Login failed
                response.sendRedirect("Login.jsp?error=Invalid+credentials");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("Login.jsp?error=Server+error");
        }
    }
}
