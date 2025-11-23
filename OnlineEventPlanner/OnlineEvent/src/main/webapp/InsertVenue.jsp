<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add New Venue</title>
	<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f7f9fc;
        display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        height: 100vh;
        margin: 0;
    }

    h2 {
        margin-bottom: 20px;
        color: #333;
        text-align: center;
    }

    form {
        background-color: ADD8E6;
        padding: 30px 40px;
        border-radius: 10px;
        box-shadow: 0 0 15px rgba(0,0,0,0.1);
        width: 350px;
    }

    table {
        width: 100%;
    }

    td {
        padding: 10px;
    }

    input[type="text"] {
        width: 100%;
        padding: 8px 10px;
        border: 1px solid #ccc;
        border-radius: 5px;
        font-size: 14px;
    }

    input[type="submit"] {
        width: 100%;
        padding: 10px;
        background-color: #007BFF;
        color: white;
        border: none;
        border-radius: 5px;
        font-size: 16px;
        cursor: pointer;
        margin-top: 10px;
    }

    input[type="submit"]:hover {
        background-color: #0056b3;
    }
</style>

<script>
    // Client-side validation function for the form
    function validateForm() {
        var venue = document.forms["venueForm"]["venue"].value;
        var address = document.forms["venueForm"]["address"].value;
        var capacity = document.forms["venueForm"]["capacity"].value;
        var price = document.forms["venueForm"]["price"].value;
        
        // Check if all fields are filled out
        if (venue == "" || address == "" || capacity == "" || price == "") {
            alert("All fields must be filled out.");
            return false;
        }
        
        // Validate that capacity and price are numbers
        if (isNaN(capacity) || capacity <= 0) {
            alert("Capacity must be a positive number.");
            return false;
        }
        if (isNaN(price) || price <= 0) {
            alert("Price must be a positive number.");
            return false;
        }

        return true;
    }
</script>

	
</head>
<body>
<h2>Enter Venue Details</h2>
	<form name="venueForm" action="InsertVenueServlet" method="post" onsubmit="return validateForm()">
		<table>
				<tr>
					<td>Venue : </td>
					<td><input type ="text" name="venue" required></td>
				</tr>
				<tr>
					<td>Address : </td>
					<td><input type ="text" name="address" required></td>
				</tr>
				<tr>
					<td>Capacity : </td>
					<td><input type ="text" name="capacity" required></td>
				</tr>
				<tr>
					<td>Price : </td>
					<td><input type ="text" name="price" required></td>
				</tr>
				<tr>
					<td colspan="2" > <input type ="submit" value ="Submit"></td>
				</tr>
				
		</table>
	</form>
</body>

</html>