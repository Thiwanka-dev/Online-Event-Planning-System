<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Vendor</title>
<script  src="js/validation.js"></script>
<link rel="stylesheet" href="css/addVendor.css"></link>
</head>

<body>
<section class="container">
<header> Add Vendor Details</header>

	<form name="vendorForm" action="addVendorServlet" method="post" onsubmit=" return validateForm()" class="form">
			
			<div class ="input-box">
				<label>Full Name</label>
				<input type="text" name="name" placeholder="Enter full name" required>	
			</div>
			
			
			<div class ="input-box">
            	<label>Email</label>
            	<input type="email" name="email" placeholder="Enter your email" required>
        	</div>
        	
        	
        	 <div class ="column">
				<div class ="input-box">
					<label>ServiceType</label>
					<div class="select-box">
					
	                <select name="servicetype" required>
	                    <option value="Catering">Catering</option>
	                    <option value="Music">Music</option>
	                    <option value="Decoration">Decoration</option>
	                </select>
	                
	            	</div>       		
				</div>
				
				
				<div class ="input-box">
					<label>Phone</label>
					<input type="text" name="phone" maxlength="10" placeholder="Enter phone number" required>	
				</div>
			</div>
			
			
			<div class ="input-box">
				<label>Price</label>
				<input type="number" name="price" min="0.00" step="0.01" placeholder="Enter service price" required>
			</div>
			
			
			<div class ="experience-box">
            	<h3>Experience Level</h3>
            	<div class ="experience-option">
            	
            		<div class ="experience">
	                	<input type="radio" name="experience" value="Beginner" required> 
	                	<label for="check-beginner">Beginner</label>
	                </div>	
	                <div class ="experience">	
	                	<input type="radio" name="experience" value="Intermediate">
	                	<label for="check-intermediate">Intermediate</label>
	                </div>
	                <div class ="experience">
	                	<input type="radio" name="experience" value="Expert">
                		<label for="check-expert">Expert</label>
                	</div>
                	
            	</div>
        	</div>
        	
        	
			<div class="form-group submit-wrapper">
  			    <input type="submit" value="Add" class="submit-btn">
			</div>

	</form>
</section>	
</body>
</html>