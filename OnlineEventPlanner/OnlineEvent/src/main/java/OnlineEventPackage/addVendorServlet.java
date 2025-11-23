package OnlineEventPackage;

import java.io.IOException;
import java.math.BigDecimal;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/addVendorServlet")
public class addVendorServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
     
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String name= request.getParameter("name");
		String email= request.getParameter("email");
		String servicetype= request.getParameter("servicetype");
		String phone= request.getParameter("phone");
		BigDecimal price = new BigDecimal(request.getParameter("price"));
		String experience= request.getParameter("experience");
		
		boolean isTrue;
		
		isTrue = VendorController.insertdata(name, email, servicetype, phone, price, experience);
		
		if(isTrue ==true) {
			String alertMessage = "Data Inserted Successfully";
			response.getWriter().println("<script> alert('"+alertMessage+"'); window.location.href='vendorListServlet'</script>");
			
		}
		else {
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request, response);
		}
	}

}
