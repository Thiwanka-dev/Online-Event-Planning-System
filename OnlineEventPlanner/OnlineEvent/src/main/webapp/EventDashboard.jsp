<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <title>Event Manager Dashboard</title>
  <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
  <style>
    body {
      font-family: Arial, sans-serif;
      margin: 0;
      padding-top: 60px;*/
      background-color: #f4f4f4;
    }

    /* Top Bar */
    .top-bar {
      background-color: #007BFF;
      color: white;
      padding: 15px 20px;
      display: flex;
      justify-content: space-between;
      align-items: center;
      position: fixed;
      top: 0;
      width: 100%;
      z-index: 1000;
    }

    .top-bar h2 {
      margin: 0;
    }

    .top-bar form {
      margin: 0;
      margin-right: 20px;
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

    .sidebar {
      width: 200px;
      background-color: #0056b3;
      padding-top: 20px;
      position: fixed;
      top: 60px;
      left: 0;
      height: 100%;
      color: white;
    }

    .sidebar a {
      display: block;
      color: white;
      padding: 12px 20px;
      text-decoration: none;
    }

    .sidebar a:hover {
      background-color: #004494;
    }

    .main-content {
      margin-left: 220px;
      padding: 20px;
    }

    .card {
      background-color: white;
      padding: 20px;
      margin-bottom: 20px;
      border-radius: 8px;
      box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
    }

    .card h3 {
      margin: 0 0 10px 0;
    }
  </style>
</head>
<body>

  <!-- Top Bar-->
  <div class="top-bar">
    <h2>Event Manager Dashboard</h2>
    <form action="LogoutServlet" method="post">
      <button type="submit" class="logout-btn">Logout</button>
    </form>
  </div>

  <!-- Sidebar -->
  <div class="sidebar">
    <a href="EventDashboardServlet">Dashboard</a>
    <a href="GetAllEventsServlet">Manage Events</a>
  </div>

  <!-- Main Dashboard Content -->
  <div class="main-content">
    <div class="card">
      <h3>Total Events</h3>
      <p>${totalEvents}</p>
    </div>

    <div class="card">
      <h3>Upcoming Events</h3>
      <p>${upcomingEvents}</p>
    </div>

    <div class="card">
      <h3>Total Vendors</h3>
      <p>${vendorCount}</p>
    </div>

    <div class="card">
      <h3>Most Active Venue</h3>
      <p>${mostActiveVenue}</p>
    </div>
  </div>
  
  <script>
    const urlParams = new URLSearchParams(window.location.search);
    const loginSuccess = urlParams.get('loginSuccess');

    if (loginSuccess === 'true') {
      Swal.fire({
        icon: 'success',
        title: 'Login Successful',
        text: 'Welcome back!',
        confirmButtonColor: '#3085d6'
      }).then(() => {
        window.history.replaceState({}, document.title, window.location.pathname);
      });
    }
  </script>

</body>
</html>
