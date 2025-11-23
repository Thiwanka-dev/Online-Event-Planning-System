package OnlineEventPackage;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/GuestUpdateServlet")
public class GuestUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		 // Get form values
		    String id = request.getParameter("id");
		    String name = request.getParameter("name");
	        String email = request.getParameter("email");
	        String phoneNo = request.getParameter("phoneNo");
	        String event = request.getParameter("event");
	        
	        boolean isTrue;
	        // Call database update method
	        isTrue = GuestController.updateData(id, name, email, phoneNo, event);
	        
	        if (isTrue == true) 
	        {
	        	List<GuestModel> GuestDetails = GuestController.getById(id);
	        	request.setAttribute("GuestDetails", GuestDetails);
	            String alertMessage = "Data update Successful";
	            response.getWriter().println("<script>alert('" + alertMessage + "'); window.location.href='GuestGetAllServlet';</script>");
	        } 
	        
	        else 
	        {
	            RequestDispatcher dis2 = request.getRequestDispatcher("Guestinsert.jsp");
	            dis2.forward(request, response);
	        }
	        
	
		//doGet(request, response);
	}

}
