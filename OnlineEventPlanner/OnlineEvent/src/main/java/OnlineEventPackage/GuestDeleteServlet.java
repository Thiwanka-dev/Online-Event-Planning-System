package OnlineEventPackage;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/GuestDeleteServlet")
public class GuestDeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		
		String id = request.getParameter("id");
		boolean isTrue;
		isTrue = GuestController.deletedata(id);
				
		 if (isTrue == true) 
	        {
	            String alertMessage = "Data Delete Successful";
	            response.getWriter().println("<script>alert('" + alertMessage + "'); window.location.href='GuestGetAllServlet';</script>");
	        } 
	        
	        else 
	        {
	        	List<GuestModel> GuestDetails = GuestController.getById(id);
	        	request.setAttribute("GuestDetails", GuestDetails);
	            RequestDispatcher dis2 = request.getRequestDispatcher("Guestdisplay.jsp");
	            dis2.forward(request, response);
	        }
		
		//doGet(request, response);
	}

}
