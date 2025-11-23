<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Guest update</title>
<style>
    body {
        margin: 0;
        padding: 0;
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background-color: #f5f5f5;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
    }

    form {
        background-color: #ffffff;
        padding: 30px 40px;
        border-radius: 15px;
        box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
        width: 100%;
        max-width: 500px;
    }

    h1 {
        text-align: center;
        margin-bottom: 25px;
        color: #1a2a38;
    }

    .form-group {
        margin-bottom: 20px;
    }

    label {
        font-weight: bold;
        display: block;
        margin-bottom: 6px;
        color: #333;
    }

    input[type="text"],
    input[type="email"],
    input[type="tel"] {
        width: 100%;
        padding: 12px;
        border: 1px solid #ccc;
        border-radius: 8px;
        box-sizing: border-box;
        font-size: 14px;
        background-color: #fafafa;
    }

    input[type="text"]:read-only {
        background-color: #e9ecef;
    }

    input[type="submit"] {
        width: 100%;
        background-color: #4CAF50;
        color: white;
        padding: 12px;
        border: none;
        border-radius: 8px;
        font-size: 16px;
        font-weight: bold;
        cursor: pointer;
        transition: background-color 0.3s ease;
    }

    input[type="submit"]:hover {
        background-color: #1976D2;
    }
</style>
</head>
<body>
    <%
         String id = request.getParameter("id");
         String name = request.getParameter("name");
         String email = request.getParameter("email");
         String phoneNo = request.getParameter("phoneNo");
         String event = request.getParameter("event");
     %>
     
     <form action="GuestUpdateServlet" method="post">
       <h1>Update</h1>
     
       <div class="form-group">
            <label for="name">Id:</label>
            <input type="text" id="id" name="id" value = <%=id%> readonly>
        </div>
    
        <div class="form-group">
            <label for="name">Full Name:</label>
            <input type="text" id="name" name="name" value = <%=name%> required>
        </div>
        
        <div class="form-group">
            <label for="email">Email Address:</label>
            <input type="email" id="email" name="email" value = <%=email%> required >
        </div>
        
        <div class="form-group">
            <label for="phone">Phone Number:</label>
            <input type="tel" id="phone" name="phoneNo" value = <%=phoneNo%> required>
        </div>
        
        <div class="form-group">
            <label for="event">Event Name:</label>
            <input type="text" id="event" name="event" value = <%=event%> required>
        </div>
        
        <input type="submit" value="Submit">
    </form>

</body>
</html>