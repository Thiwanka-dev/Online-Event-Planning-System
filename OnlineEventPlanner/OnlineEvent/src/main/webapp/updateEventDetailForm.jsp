<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Event</title>
<style>
  body {
  font-family: Arial, sans-serif;
  background-color: #f8f9fa;
  padding: 20px;
}

h2 {
  text-align: center;
  color: #333;
}

form {
  max-width: 500px;
  margin: 0 auto;
  background: #ffffff;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 0 10px rgba(0,0,0,0.1);
}

table {
  width: 100%;
}

td {
  padding: 10px;
}

input[type="text"], input[type="date"], input[type="time"] {
  width: 100%;
  padding: 8px;
  border: 1px solid #ccc;
  border-radius: 4px;
}

input[type="submit"] {
  background-color: #007BFF;
  color: white;
  padding: 10px 15px;
  border: none;
  border-radius: 5px;
  cursor: pointer;
}

input[type="submit"]:hover {
  background-color: #0056b3;
}

</style>

<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

</head>
<body>

<%
  String eventID = request.getParameter("eventID");
  String eventName = request.getParameter("eventName");
  String date = request.getParameter("date");
  String time = request.getParameter("time");
  String venue = request.getParameter("venue");
  String vendor = request.getParameter("vendor");
  
  String noChanges = (String) request.getAttribute("noChanges");
  if (noChanges != null && noChanges.equals("true")) {
%>
  <script>
    Swal.fire({
        title: 'No Changes Detected!',
        text: 'You did not update any values. Please make changes to update the event.',
        icon: 'info',
        confirmButtonText: 'OK',
        background: '#e6f7ff',
        color: '#004085'
    });
  </script>
<%
  }
%>

<h2>Update Event Details Form</h2>

  <form action="updateEventDetailsServlet" method="post">
    <table>
      <tr>
        <td><label for="eventID">ID:</label></td>
        <td><input type="text" id="eventID" name="eventID" value="<%=eventID%>" readonly></td>
      </tr>
      <tr>
        <td><label for="eventName">Event Name:</label></td>
        <td><input type="text" id="eventName" name="eventName" value="<%=eventName%>"></td>
      </tr>
      <tr>
        <td><label for="date">Date:</label></td>
        <td><input type="date" id="date" name="date" value="<%=date%>"></td>
      </tr>
      <tr>
        <td><label for="time">Time:</label></td>
        <td><input type="time" id="time" name="time" value="<%=time%>"></td>
      </tr>
      <tr>
        <td><label for="venue">Venue:</label></td>
        <td><input type="text" id="venue" name="venue" value="<%=venue%>"></td>
      </tr>
      <tr>
        <td><label for="vendor">Vendor:</label></td>
        <td><input type="text" id="vendor" name="vendor" value="<%=vendor%>"></td>
      </tr>
      <tr>
        <td colspan="2" style="text-align: center;">
          <input type="submit" value="Update">
        </td>
      </tr>
    </table>
  </form>
</body>
</html>
