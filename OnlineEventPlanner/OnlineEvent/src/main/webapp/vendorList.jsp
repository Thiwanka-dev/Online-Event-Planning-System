<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>    
    
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Vendor List</title>
	<link rel="stylesheet" href="css/listVendor.css"></link>
	<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>
<body>
<main class="table">
	<section class ="table_header">
		<h1>Vendors' Details</h1>
		
		<div class="header-right">
			<a href="addVendor.jsp" class="add-button">
				<i class="fas fa-plus"></i> Add Vendor
			</a>
		
			<div class="input-group">
				<input type="search" id="serviceTypeSearch" placeholder="Search by Service Type"/>
				<img src="images/search.webp" alt="">
			</div>
			
		</div>
		
	</section>
	
	
	<section class="table_body">
		<table>
			<thead>
				<tr>
					<th>ID</th>
					<th>Name</th>
					<th>Email</th>
					<th>Service Type</th>
					<th>Phone</th>
					<th>Price</th>
					<th>Experience Level</th>
					<th>Action</th>
				</tr>
			</thead>
			
			<tbody>
				<c:forEach var="vendor" items="${allVendors}">
				<tr>
					<td><strong>${vendor.id}</strong></td>
					<td>${vendor.name}</td>
					<td>${vendor.email}</td>
					<td>${vendor.servicetype}</td>
					<td>${vendor.phone}</td>
					<td>${vendor.price}</td>
					<td>${vendor.experience}</td>
					
					<td>
						<div class="action-buttons">
							<a href="updateVendor.jsp?id=${vendor.id}&name=${vendor.name}&email=${vendor.email}&servicetype=${vendor.servicetype}&phone=${vendor.phone}&price=${vendor.price}&experience=${vendor.experience}">
								<button><i class="fas fa-edit"></i>Edit</button>
							</a>
							
							<form action="deleteVendorServlet" method="post">
								<input type="hidden" name="id" value="${vendor.id}"/>
								<button><i class="fas fa-trash-alt"></i> Delete</button>
							</form>
						</div>
					</td>
					
				</tr>
				</c:forEach>
			</tbody>
			
		</table>
	</section>
	
</main>

<script>
document.addEventListener("DOMContentLoaded", function () {
    document.getElementById("serviceTypeSearch").addEventListener("input", filterTable);

		function filterTable(){
			var input, filter, table, tr, td, i, txtValue;
			input = document.getElementById("serviceTypeSearch");
			filter = input.value.toUpperCase();
			table = document.querySelector("table");
			tr = table.getElementsByTagName("tr");
			
			
			
			for(i=1; i < tr.length; i++){
				td = tr[i].getElementsByTagName("td")[3];
				if(td){
					txtValue = td.textContent || td.innerText;
					if(txtValue.toUpperCase().indexOf(filter) > -1){
						tr[i].style.display = "";
					}else{
						tr[i].style.display = "none";
					}
				}
			}
		}
});
</script>

</body>
</html>