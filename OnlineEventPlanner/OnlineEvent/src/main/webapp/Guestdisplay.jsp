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
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    background-color: #f9f9f9;
    margin: 0;
    padding: 20px;
}

h1 {
    color: #333;
    margin-bottom: 20px;
    font-size: 26px;
    font-weight: 72s0;
    text-align: center;
}

table {
    width: 100%;
    border-collapse: collapse;
    background-color: white;s
    box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
    border-radius: 6px;
    overflow: hidden;
}

thead {
    background-color: #808080; /* Grey header */
}

th {
    padding: 12px 15px;
    text-align: left;
    font-weight: 600;
    color: white; /* White text for contrast */
    border-bottom: 2px solid #707070;
}

/* Completely remove select dropdown styling in header */
th select {
    display: none; /* Hide select elements in header */
}

td {
    padding: 12px 15px;
    border-bottom: 1px solid #e0e0e0;
    color: #333;
    background-color: #f0f0f0; /* Light grey data columns */
}

tr:hover td {
    background-color: #e8e8e8; /* Slightly darker on hover */
}

button {
    padding: 6px 12px;
    border: none;
    border-radius: 4px;
    cursor: pointer;
    font-size: 14px;
    margin-right: 5px;
    transition: background-color 0.2s;
}

a button {
    background-color: #4a6baf;
    color: white;
}

a button:hover {
    background-color: #3a5a9f;
}

form {
    display: inline-block;
    margin: 0;
}

form button {
    background-color: #af4a4a;
    color: white;
}

form button:hover {
    background-color: #9f3a3a;
}

/* Action buttons container */
td:last-child {
    display: flex;
    gap: 8px;
}

.add-guest {
      text-align: center;
      margin-top: 30px;
    }

.add-guest a {
      text-decoration: none;
      padding: 10px 20px;
      background-color: #007BFF;
      color: white;
      border-radius: 5px;
    }
    
.add-guest a:hover {
      background-color: #0056b3;
    }
</style>
<script>
document.addEventListener("DOMContentLoaded", function () {
    const deleteForms = document.querySelectorAll(".delete-form");

    deleteForms.forEach(function(form) {
        form.addEventListener("submit", function(e) {
            e.preventDefault();
            if (confirm("Are you sure you want to delete this guest?")) {
                form.submit();
            }
        });
    });
});
</script>
</head>
<body>
<h1>Guest Dashboard</h1>
    <table>
    
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>PhoneNo</th>
                <th>Event</th>
                <th>Action</th>
            </tr>
        </thead>
        
        <tbody>
            <c:forEach items="${allguest}" var="guest1">
                <tr>
                    <td>${guest1.id}</td>
                    <td>${guest1.name}</td>
                    <td>${guest1.email}</td>
                    <td>${guest1.phoneNo}</td>
                    <td>${guest1.event}</td>
                    
                    <td>
                       <a href = "Guestupdate.jsp?id=${guest1.id}&name=${guest1.name}&email=${guest1.email}&phoneNo=${guest1.phoneNo}&event=${guest1.event}">
                          <button>Update</button>
                       </a>
                       
                       <form action="GuestDeleteServlet" method="post" class="delete-form">
                         <input type = "hidden" name = "id" value = "${guest1.id}">
                          <button>Delete</button>
                       </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
        
    </table>
    
    <div class="add-guest">
    <a href="Guestinsert.jsp">+ Add New Guest</a>
  </div>

</body>
</html>