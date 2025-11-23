package OnlineEventPackage;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/updateEventDetailsServlet")
public class updateEventDetailsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String eventID = request.getParameter("eventID");
        String eventName = request.getParameter("eventName");
        String date = request.getParameter("date");
        String time = request.getParameter("time");
        String venue = request.getParameter("venue");
        String vendor = request.getParameter("vendor");

        // Get current event details
        List<EventModel> currentEventDetails = EventController.getEventById(eventID);
        EventModel currentEvent = currentEventDetails.get(0);

        // Check if any data has changed
        boolean hasChanged = !eventName.equals(currentEvent.getEventName()) || 
                             !date.equals(currentEvent.getDate()) || 
                             !time.equals(currentEvent.getTime()) || 
                             !venue.equals(currentEvent.getVenue()) || 
                             !vendor.equals(currentEvent.getVendor());

        if (hasChanged) {

            boolean isTrue = EventController.updateEventDetails(eventID, eventName, date, time, venue, vendor);

            if (isTrue) {
                List<EventModel> updateEventDetails = EventController.getEventById(eventID);
                request.setAttribute("updateEventDetails", updateEventDetails);

                response.setContentType("text/html");
                response.getWriter().println("<html><head>");
                response.getWriter().println("<script src='https://cdn.jsdelivr.net/npm/sweetalert2@11'></script>");
                response.getWriter().println("</head><body>");
                response.getWriter().println("<script>");
                response.getWriter().println("Swal.fire({");
                response.getWriter().println("  title: 'Success!',");
                response.getWriter().println("  text: 'Event updated successfully.',");
                response.getWriter().println("  confirmButtonText: 'OK',");
                response.getWriter().println("  background: '#e6f7ff',");
                response.getWriter().println("  color: '#004085'");
                response.getWriter().println("}).then(() => {");
                response.getWriter().println("  window.location.href = 'GetAllEventsServlet';");
                response.getWriter().println("});");
                response.getWriter().println("</script>");
                response.getWriter().println("</body></html>");
            } else {
                RequestDispatcher dis2 = request.getRequestDispatcher("updateEventDetailForm.jsp");
                dis2.forward(request, response);
            }
        } else {
            // If no changes were made, set a flag and forward back to the form
            request.setAttribute("noChanges", "true");
            request.setAttribute("eventID", eventID);
            request.setAttribute("eventName", currentEvent.getEventName());
            request.setAttribute("date", currentEvent.getDate());
            request.setAttribute("time", currentEvent.getTime());
            request.setAttribute("venue", currentEvent.getVenue());
            request.setAttribute("vendor", currentEvent.getVendor());

            // Send the user back to the update form
            RequestDispatcher dispatcher = request.getRequestDispatcher("updateEventDetailForm.jsp");
            dispatcher.forward(request, response);
        }
    }
}
