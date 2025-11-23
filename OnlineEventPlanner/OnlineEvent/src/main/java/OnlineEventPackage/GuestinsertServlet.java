package OnlineEventPackage;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/GuestinsertServlet")
public class GuestinsertServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        // Get form values
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phoneNo = request.getParameter("phoneNo");
        String event = request.getParameter("event");

        // Validate on server side (optional, useful for security)
        if (name == null || name.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            phoneNo == null || !phoneNo.matches("\\d{10}") ||
            event == null || event.trim().isEmpty()) {

            // Redirect back to form with error
            response.sendRedirect("Guestinsert.jsp?error=❌%20Please%20fill%20all%20fields%20correctly");
            return;
        }

        // Call database insert method
        boolean isTrue = GuestController.insertData(name, email, phoneNo, event);

        if (isTrue) {
            // Show success alert and redirect to GetAllServlet
            response.setContentType("text/html");
            response.getWriter().println("<script type='text/javascript'>");
            response.getWriter().println("alert(' Data Insert Successful');");
            response.getWriter().println("window.location.href='GuestGetAllServlet';");
            response.getWriter().println("</script>");
        } else {
            // Redirect back to form with failure message
            response.sendRedirect("Guestinsert.jsp?error=❌%20Data%20Insert%20Failed");
        }
    }
}
