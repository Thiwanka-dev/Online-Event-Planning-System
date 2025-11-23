package OnlineEventPackage;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/InsertEventServlet")
public class InsertEventServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		String eventName = request.getParameter("eventName");
		String date = request.getParameter("date");
		String time = request.getParameter("time");
		String venue = request.getParameter("venue");
		String vendor = request.getParameter("vendor");
		
		boolean isTrue;
		
		isTrue = EventController.insertEvent(eventName, date, time, venue, vendor);
		
		response.setContentType("text/html");
		
		if (isTrue) {
			
			response.getWriter().println("<html><head>");
			response.getWriter().println("<script src='https://cdn.jsdelivr.net/npm/sweetalert2@11'></script>");
			response.getWriter().println("</head><body>");
			response.getWriter().println("<script>");
			response.getWriter().println("Swal.fire({"
					+ "title: 'Success!',"
					+ "text: 'Event inserted successfully.',"
					+ "confirmButtonText: 'OK',"
					+ "background: '#e6f7ff',"
					+ "color: '#004085'"
					+ "}).then(() => {"
					+ "window.location.href = 'GetAllEventsServlet';"
					+ "});");
			response.getWriter().println("</script></body></html>");
			
		} else {
			
			RequestDispatcher dis2 = request.getRequestDispatcher("EventForm.jsp");
			dis2.forward(request, response);
			
		}
	}
}
		
	


