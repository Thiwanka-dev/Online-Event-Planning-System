package OnlineEventPackage;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/DeleteEventServlet")
public class DeleteEventServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method not supported for deletion.");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String eventID = request.getParameter("eventID");
		boolean isTrue = EventController.deleteEvent(eventID);

		if (isTrue) {
			response.setContentType("text/html");
			response.getWriter().println("<html><head>");
			response.getWriter().println("<script src='https://cdn.jsdelivr.net/npm/sweetalert2@11'></script>");
			response.getWriter().println("</head><body>");
			response.getWriter().println("<script>");
			response.getWriter().println("Swal.fire({"
					+ "title: 'Deleted!',"
					+ "text: 'Event deleted successfully.',"
					+ "confirmButtonText: 'OK',"
					+ "background: '#fff3f3',"
					+ "color: '#721c24'"
					+ "}).then(() => {"
					+ "window.location.href = 'GetAllEventsServlet';"
					+ "});");
			response.getWriter().println("</script></body></html>");

		} else {
			List<EventModel> eventDetails = EventController.getEventById(eventID);
			request.setAttribute("eventDetails", eventDetails);
			RequestDispatcher dispatcher = request.getRequestDispatcher("EventTable.jsp");
			dispatcher.forward(request, response);
		}
	}
}
