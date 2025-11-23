<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.math.BigDecimal" %>

<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>Update Vendor</title>
<script  src="js/validation.js"></script>
<link rel="stylesheet" href="css/updateVendor.css"></link>
</head>

<body>
	<%
	
		String id = request.getParameter("id");
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String servicetype = request.getParameter("servicetype");
		String phone = request.getParameter("phone");
		BigDecimal price = null;
	    try {
	        price = new BigDecimal(request.getParameter("price"));
	    } catch (Exception e) {
	        price = BigDecimal.ZERO;
	    }
	    String experience = request.getParameter("experience");
	    
	%>
	
	<section class="container">
	<header>Update Vendor Details</header>
	
	<form name="vendorForm" action="updateVendorServlet" method="post" onsubmit=" return validateForm()" class="form">
		
			<div class ="input-box">
				<label>ID</label>
				<input type="text" name="id" value="<%=id%>" readonly>	
			</div>
			
			
			<div class ="input-box">
				<label>Full Name</label>
				<input type="text" name="name" value="<%=name%>" placeholder="Enter full name" required>		
			</div>
			
			
			<div class ="input-box">
            	<label>Email</label>
            	<input type="email" name="email" value="<%=email %>" placeholder="Enter your email" required>
        	</div>
        	
        	
			<div class="column">
				<div class ="input-box">
					<label>ServiceType</label>
					<div class="select-box">
					
                	<select name="servicetype" required>
                    	<option value="Catering" <%= "Catering".equals(servicetype) ? "selected" : "" %>>Catering</option>
    					<option value="Music" <%= "Music".equals(servicetype) ? "selected" : "" %>>Music</option>
    					<option value="Decoration" <%= "Decoration".equals(servicetype) ? "selected" : "" %>>Decoration</option>
                	</select>
                	
            		</div>      		
				</div>
			
				<div class ="input-box">
					<label>Phone</label>
					<input type="text" name="phone" maxlength="10" value="<%=phone%>" placeholder="Enter phone number" required>	
				</div>
			</div>	
			
			
			<div class ="input-box">
				<label>Price</label>
				<input type="number" name="price" min="0.00" step="0.01" value="<%=price%>" placeholder="Enter service price" required>		
			</div>
			
			
			<div class ="experience-box">
            	<h3>Experience Level</h3>
            	<div class ="experience-option">
            	
            		<div class ="experience">
                		<input type="radio" name="experience" value="Beginner" <%= "Beginner".equals(experience) ? "checked" : "" %>> 
                		<label for="check-beginner">Beginner</label>
                	</div>
                	<div class ="experience">
						<input type="radio" name="experience" value="Intermediate" <%= "Intermediate".equals(experience) ? "checked" : "" %>>
						<label for="check-intermediate">Intermediate</label>	
            		</div>
            		<div class ="experience">
            			<input type="radio" name="experience" value="Expert" <%= "Expert".equals(experience) ? "checked" : "" %>>
            			<label for="check-expert">Expert</label>
            		</div>
            	</div>	
        	</div>
        	
        	
			<div class="form-group submit-wrapper">
				<input type="submit" value="Update" class="submit-btn">		
			</div>
		
	</form>
	</section>

</body>
</html>