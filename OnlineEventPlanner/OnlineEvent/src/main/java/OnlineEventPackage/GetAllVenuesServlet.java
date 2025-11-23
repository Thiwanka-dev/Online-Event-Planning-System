package OnlineEventPackage;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/GetAllVenuesServlet")
public class GetAllVenuesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public GetAllVenuesServlet() {
        super();
    }

	

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List <VenueModel> allVenues = VenueController.getAllVenue();
		request.setAttribute("allVenues", allVenues);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("DisplayVenueDetails.jsp");
		dispatcher.forward(request, response);
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request,response);
	}

}
