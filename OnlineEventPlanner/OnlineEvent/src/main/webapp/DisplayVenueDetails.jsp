<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #E6F2FF; 
        margin: 0;
        padding: 30px;
        display: flex;
        flex-direction: column;
        align-items: center;
    }

    h2 {
        color: #333;
        margin-bottom: 20px;
    }

    table {
        border-collapse: collapse;
        width: 90%;
        max-width: 1000px;
        background-color: white;
        box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }

    th, td {
        border: 1px solid #ccc;
        text-align: center;
        padding: 10px;
    }

    th {
        background-color: #4169E1;
        color: white;
    }

    tr:nth-child(even) {
        background-color: #f2f2f2;
    }

    button {
        padding: 5px 10px;
        margin: 2px;
        border: none;
        border-radius: 4px;
        cursor: pointer;
        font-size: 14px;
    }

    a button {
        background-color: #28a745;
        color: white;
    }

    form button {
        background-color: #dc3545;
        color: white;
    }

    a button:hover {
        background-color: #218838;
    }

    form button:hover {
        background-color: #c82333;
    }
    
    #searchInput {
    width: 300px;
    padding: 10px;
    margin-bottom: 20px;
    border: 1px solid #ccc;
    border-radius: 6px;
    font-size: 16px;
    box-shadow: 0 2px 5px rgba(0,0,0,0.1);
    transition: 0.3s;
}

    #searchInput:focus {
    border-color: #4169E1;
    outline: none;
    box-shadow: 0 0 8px rgba(65, 105, 225, 0.3);
}

td:last-child {
    display: flex;
    gap: 8px;
}

.add-Venue {
      text-align: center;
      margin-top: 30px;
    }

.add-Venue a {
      text-decoration: none;
      padding: 10px 20px;
      background-color: #007BFF;
      color: white;
      border-radius: 5px;
    }
    
.add-Venue a:hover {
      background-color: #0056b3;
    }
</style>

</head>
<body>
<h2>Venue Table</h2>

<input type = "text" id = "searchInput" placeholder="search..">

<table>
	<tr>
		<th>ID</th>
		<th>Venue</th>
		<th>Address</th>
		<th>Capacity</th>
		<th>Price</th>
		<th>Action</th>
	</tr>

<c:forEach var = "Nvenue" items ="${allVenues }">

	<tr>
		<td>${Nvenue.id}</td>
		<td>${Nvenue.venue}</td>
		<td>${Nvenue.address}</td>
		<td>${Nvenue.capacity}</td>
		<td>${Nvenue.price}</td>
		
		<td>
			<a href ="UpdateVenue.jsp?id=${Nvenue.id}&venue=${Nvenue.venue}&address=${Nvenue.address}&capacity=${Nvenue.capacity}&price=${Nvenue.price}">
			<button>Update</button>
			</a>
			
			<form action ="DeleteVenueServlet" method ="post">
			<input type ="hidden" name ="id" value="${Nvenue.id }"/>
			<button>Delete</button>
			
			</form>
		</td>
	
	
	</tr>
</c:forEach>


</table>
<div class="add-Venue">
    <a href="InsertVenue.jsp">+ Add Venue</a>
  </div>

<script>

function filterTable(){
	var input,filter,table,tr,td,i,txtValue;
	input=document.getElementById("searchInput");
	filter=input.value.toUpperCase();
	table=document.querySelector("table");
	tr=table.getElementsByTagName("tr");
	
	
			for(i=1;i<tr.length;i++){
				td=tr[i].getElementsByTagName("td");
				for(var j=0;j<td.length;j++){
					if(td[j]){
						txtValue=td[j].textContent || td[j].innerText;
						if(txtValue.toUpperCase().indexOf(filter)> -1){
							tr[i].style.display="";
							break;
						
						}else{
							tr[i].style.display="none";
					}
			
				}
	
 	 		}
		}
	
	}
	document.getElementById("searchInput").addEventListener("input",filterTable);
	

</script>



</body>

</html>