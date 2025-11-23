<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <title>Admin Dashboard</title>
  <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script> 
  <style>
    body {
      font-family: Arial, sans-serif;
      margin: 0;
      background-color: #f9f9f9;
    }

    .top-bar {
      background-color: #007BFF;
      color: white;
      padding: 10px 20px;
      display: flex;
      justify-content: space-between;
      align-items: center;
    }

    .top-bar h2 {
      margin: 0;
    }

    .logout-btn {
      background-color: #e74c3c;
      color: white;
      padding: 8px 15px;
      border: none;
      cursor: pointer;
      border-radius: 5px;
    }

    .logout-btn:hover {
      background-color: #c0392b;
    }

    .form-container, .table-container {
      max-width: 800px;
      margin: 30px auto;
      padding: 20px;
      background-color: #ffffff;
      border-radius: 8px;
      box-shadow: 0 2px 5px rgba(0,0,0,0.1);
    }

    .form-container input, .form-container select {
      padding: 8px;
      margin: 10px 0;
      width: 100%;
      box-sizing: border-box;
    }

    .form-container button {
      padding: 10px;
      background-color: #007BFF;
      border: none;
      color: white;
      cursor: pointer;
      width: 100%;
      border-radius: 4px;
    }

    .form-container button:hover {
      background-color: #0056b3;
    }

    table {
      width: 100%;
      border-collapse: collapse;
      margin-top: 20px;
    }

    table, th, td {
      border: 1px solid #ddd;
    }

    th, td {
      text-align: left;
      padding: 12px;
    }

    th {
      background-color: #007BFF;
      color: white;
    }
  </style>
</head>
<body>

  <!-- Top Bar with Logout -->
  <div class="top-bar">
    <h2>Admin Dashboard</h2>
    <form action="LogoutServlet" method="post" style="margin: 0;">
      <button type="submit" class="logout-btn">Logout</button>
    </form>
  </div>

  <!-- Manager Add Form -->
  <div class="form-container">
    <h3>Add New Manager</h3>
    
    <form id="managerForm" action="AddManagersServlet" method="post" onsubmit="return validateEmail();">
      <label>Username:</label>
      <input type="text" name="username" required />

      <label>Password:</label>
      <input type="password" name="password" required />

      <label>Email:</label>
      <input type="email" name="email" id="emailInput" required />

      <label>Manager Role:</label>
      <select name="role" required>
        <option value="">Select Role</option>
        <option value="Event Manager">Event Manager</option>
        <option value="Venue Manager">Venue Manager</option>
        <option value="Vendor Manager">Vendor Manager</option>
        <option value="Guest Manager">Guest Manager</option>
      </select>

      <button type="submit">Add Manager</button>
    </form>
  </div>

  <!-- Existing Managers Table -->
  <div class="table-container">
    <h3>Current Managers</h3>
    <table>
      <thead>
        <tr>
          <th>ID</th>
          <th>Username</th>
          <th>Email</th>
          <th>Role</th>
        </tr>
      </thead>
      <tbody>
        <c:forEach var="manager" items="${managerList}">
          <tr>
            <td>${manager.id}</td>
            <td>${manager.username}</td>
            <td>${manager.email}</td>
            <td>${manager.role}</td>
          </tr>
        </c:forEach>
      </tbody>
    </table>
  </div>

  <!-- SweetAlert Login Success -->
  <script>
    const params = new URLSearchParams(window.location.search);
    if (params.get('loginSuccess') === 'true') {
      Swal.fire({
        icon: 'success',
        title: 'Login Successful',
        text: 'Welcome to the Admin Dashboard!',
        confirmButtonColor: '#3085d6'
      }).then(() => {
        window.history.replaceState({}, document.title, window.location.pathname);
      });
    }

    // Email validation using SweetAlert2
    function validateEmail() {
      const email = document.getElementById('emailInput').value;
      const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

      if (!emailPattern.test(email)) {
        Swal.fire({
          icon: 'error',
          title: 'Invalid Email',
          text: 'Please enter a valid email address.',
          confirmButtonColor: '#e74c3c'
        });
        return false;
      }
      return true;
    }
  </script>

</body>
</html>
