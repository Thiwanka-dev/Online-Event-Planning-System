package OnlineEventPackage;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/UpdateVenueServlet")
public class UpdateVenueServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String id= request.getParameter("id");
		String venue= request.getParameter("venue");
		String address= request.getParameter("address");
		String capacity = request.getParameter("capacity");
		String price= request.getParameter("price");
		
		boolean isTrue;
		isTrue= VenueController.updatedata(id, venue, address, capacity, price);
		
		if(isTrue == true) {
			List<VenueModel> VenueDetails= VenueController.getById(id);
			request.setAttribute("VenueDetails",VenueDetails);
			String alertMessage = "Updated Venue Successfuly !";
			response.getWriter().println("<script> alert ('"+alertMessage+"');window.location.href='GetAllVenuesServlet'</script>");
		}
		
		else {
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request, response);
		}
	}

}
