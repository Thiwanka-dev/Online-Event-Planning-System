package OnlineEventPackage;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/updateVendorServlet")
public class updateVendorServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String id= request.getParameter("id");
		String name= request.getParameter("name");
		String email= request.getParameter("email");
		String servicetype= request.getParameter("servicetype");
		String phone= request.getParameter("phone");
		BigDecimal price = new BigDecimal(request.getParameter("price"));
		String experience= request.getParameter("experience");
		
		boolean isTrue;
		isTrue = VendorController.upadatedata(id, name, email, servicetype, phone, price, experience);
		
		if(isTrue ==true) {
			List<VendorModel> vendordetails = VendorController.getById(id);
			request.setAttribute("vendordetails", vendordetails);
			
			String alertMessage = "Data Updated Successfully";
			response.getWriter().println("<script> alert('"+alertMessage+"'); window.location.href='vendorListServlet'</script>");
			
			
		}
		else {
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request, response);
		}
	}

}
