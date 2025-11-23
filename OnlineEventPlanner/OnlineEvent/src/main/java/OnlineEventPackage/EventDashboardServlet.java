package OnlineEventPackage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EventDashboardServlet")
public class EventDashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<EventModel> allEvents = EventController.getAllEvent();

        int totalEvents = allEvents.size();
        int upcomingEvents = 0;
        Map<String, Integer> venueFrequency = new HashMap<>();
        Map<String, Boolean> vendors = new HashMap<>();

        LocalDate today = LocalDate.now();

        for (EventModel event : allEvents) {
            try {
                LocalDate eventDate = LocalDate.parse(event.getDate()); 
                if (!eventDate.isBefore(today)) {
                    upcomingEvents++;
                }
            } catch (Exception e) {
                e.printStackTrace(); 
            }

            String venue = event.getVenue();
            venueFrequency.put(venue, venueFrequency.getOrDefault(venue, 0) + 1);

            vendors.put(event.getVendor(), true); 
        }

        int vendorCount = vendors.size();

        // Find most active venue
        String mostActiveVenue = "";
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : venueFrequency.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostActiveVenue = entry.getKey();
            }
        }

        // Log the values to check if data is being calculated correctly
        System.out.println("Total Events: " + totalEvents);
        System.out.println("Upcoming Events: " + upcomingEvents);
        System.out.println("Vendors: " + vendorCount);
        System.out.println("Most Active Venue: " + mostActiveVenue);

        // Set attributes to forward to JSP
        request.setAttribute("totalEvents", totalEvents);
        request.setAttribute("upcomingEvents", upcomingEvents);
        request.setAttribute("vendorCount", vendorCount);
        request.setAttribute("mostActiveVenue", mostActiveVenue);

        // Forward request to JSP
        RequestDispatcher dispatcher = request.getRequestDispatcher("EventDashboard.jsp");
        dispatcher.forward(request, response);
    }
}
