<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Manage Events</title>
  <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
  <style>
    body {
      margin: 0;
      font-family: Arial, sans-serif;
      background-color: #f7f7f7;
      display: flex;
      justify-content: center;
      padding: 40px 0;
    }

    .main-content {
      width: 90%;
      max-width: 1100px;
      padding: 20px;
      background-color: #ffffff;
      border-radius: 10px;
      box-shadow: 0 2px 8px rgba(0,0,0,0.1);
    }

    h2 {
      text-align: center;
      color: #333;
      margin-bottom: 20px;
    }

    input[type="text"] {
      display: block;
      margin: 0 auto 20px auto;
      width: 300px;
      padding: 8px;
      border-radius: 4px;
      border: 1px solid #aaa;
      font-size: 14px;
    }

    table {
      width: 100%;
      border-collapse: collapse;
      background-color: #fff;
    }

    th, td {
      padding: 10px;
      border: 1px solid #888;
      text-align: center;
    }

    th {
      background-color: #f2f2f2;
    }

    button {
      padding: 5px 10px;
      background-color: #1e90ff;
      color: white;
      border: none;
      cursor: pointer;
      border-radius: 5px;
    }

    button:hover {
      background-color: #0f6fc5;
    }

    .delete-btn {
      background-color: #d33;
    }

    .delete-btn:hover {
      background-color: #a00;
    }

    .badge {
      padding: 5px 10px;
      border-radius: 15px;
      color: white;
      font-weight: bold;
    }

    .upcoming {
      background-color: #dc3545;
    }

    .completed {
      background-color: #28a745;
    }

    .add-event-btn, .back-btn {
      display: block;
      margin: 20px auto 0 auto;
      padding: 10px 20px;
      border: none;
      color: white;
      font-size: 16px;
      border-radius: 5px;
      cursor: pointer;
      text-decoration: none;
      text-align: center;
      width: fit-content;
    }

    .add-event-btn {
      background-color: #28a745;
    }

    .add-event-btn:hover {
      background-color: #218838;
    }

    .back-btn {
      background-color: #6c757d;
    }

    .back-btn:hover {
      background-color: #5a6268;
    }
  </style>
</head>
<body>

<div class="main-content">
  <h2>Manage Events</h2>

  <!-- Search Bar -->
  <input type="text" id="searchInput" placeholder="Search by Event ID" onkeyup="filterByEventID()">

  <!-- Event Table -->
  <table id="eventTable">
    <tr>
      <th>Event Id</th>
      <th>Event Name</th>
      <th>Date</th>
      <th>Time</th>
      <th>Venue</th>
      <th>Vendor</th>
      <th>Status</th>
      <th>Action</th>
    </tr>

    <c:forEach var="event" items="${allEvents}">
      <tr>
        <td>${event.eventID}</td>
        <td>${event.eventName}</td>
        <td class="event-date">${event.date}</td>
        <td>${event.time}</td>
        <td>${event.venue}</td>
        <td>${event.vendor}</td>
        <td class="status-cell"></td>
        <td>
          <a href="updateEventDetailForm.jsp?eventID=${event.eventID}&eventName=${event.eventName}&date=${event.date}&time=${event.time}&venue=${event.venue}&vendor=${event.vendor}">
            <button>Update</button>
          </a>
          <button class="delete-btn" onclick="confirmDelete('${event.eventID}')">Delete</button>
        </td>
      </tr>
    </c:forEach>
  </table>

  <!-- Add New Event Button -->
  <a href="EventForm.jsp" class="add-event-btn">+ Add New Event</a>

  <!-- Go Back Button -->
  <a href="EventDashboardServlet" class="back-btn">← Go Back</a>

  <!-- Hidden Delete Form -->
  <form id="deleteForm" action="DeleteEventServlet" method="post" style="display: none;">
    <input type="hidden" name="eventID" id="deleteEventID">
  </form>
</div>

<!-- JavaScript -->
<script>
function confirmDelete(eventID) {
  Swal.fire({
    title: 'Are you sure?',
    text: 'Do you really want to delete this event?',
    showCancelButton: true,
    confirmButtonText: 'Yes, Delete',
    cancelButtonText: 'No, Cancel',
    confirmButtonColor: '#d33',
    cancelButtonColor: '#3085d6'
  }).then((result) => {
    if (result.isConfirmed) {
      document.getElementById('deleteEventID').value = eventID;
      document.getElementById('deleteForm').submit();
    }
  });
}

function filterByEventID() {
  let input = document.getElementById("searchInput");
  let filter = input.value.toUpperCase();
  let table = document.getElementById("eventTable");
  let tr = table.getElementsByTagName("tr");

  for (let i = 1; i < tr.length; i++) {
    let td = tr[i].getElementsByTagName("td")[0];
    if (td) {
      let txtValue = td.textContent || td.innerText;
      tr[i].style.display = txtValue.toUpperCase().includes(filter) ? "" : "none";
    }
  }
}

// Mark Event Status
document.addEventListener("DOMContentLoaded", function () {
  const today = new Date();
  const rows = document.querySelectorAll("#eventTable tr");

  for (let i = 1; i < rows.length; i++) {
    const dateCell = rows[i].querySelector(".event-date");
    const statusCell = rows[i].querySelector(".status-cell");

    if (dateCell && statusCell) {
      const eventDate = new Date(dateCell.textContent.trim());
      const badge = document.createElement("span");
      badge.classList.add("badge");

      if (eventDate >= today.setHours(0, 0, 0, 0)) {
        badge.classList.add("upcoming");
        badge.textContent = "Upcoming";
      } else {
        badge.classList.add("completed");
        badge.textContent = "Completed";
      }

      statusCell.appendChild(badge);
    }
  }
});
</script>

</body>
</html>
