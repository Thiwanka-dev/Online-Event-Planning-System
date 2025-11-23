<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Home</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            background-color: #f9f9f9;
        }

        .navbar {
            background-color: #0D6EFD;
            overflow: hidden;
            padding: 10px 20px;
        }

        .navbar a {
            float: left;
            color: white;
            padding: 12px 16px;
            text-decoration: none;
            font-weight: bold;
        }

        .navbar a:hover {
            background-color: #0B5ED7;
            transition: background-color 0.3s ease;
        }

        .navbar .right {
            float: right;
        }

        .icon-button {
            color: white;
            font-size: 18px;
            text-decoration: none;
            padding: 12px 16px;
        }

        .content {
            padding: 50px;
            text-align: center;
        }

        .footer {
            background-color: #0D6EFD;
            color: white;
            text-align: center;
            padding: 15px 0;
            position: fixed;
            bottom: 0;
            width: 100%;
        }
    </style>
</head>
<body>

<div class="navbar">
    <a href="Home.jsp">Home</a>
    <a>Events</a>
    <a>Q&As</a>

    <div class="right">
        <a href="Login.jsp" class="icon-button">&#128100;</a>
    </div>
</div>

<div class="content">
    <h1>Welcome to Our Event Planning System</h1>
    <p>Explore and plan your events with ease!</p>
</div>


<div class="footer">
    &copy; 2025 Event Planner. All rights reserved.
</div>

</body>
</html>
