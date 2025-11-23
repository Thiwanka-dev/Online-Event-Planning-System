<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <title>Login</title>
  <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
  <style>
    body {
      font-family: Arial, sans-serif;
      background-color: #f0f2f5;
      margin: 0;
      padding: 20px;
    }

    .login-container {
      max-width: 400px;
      margin: 60px auto;
      background-color: white;
      padding: 30px;
      border-radius: 8px;
      box-shadow: 0 2px 8px rgba(0,0,0,0.1);
    }

    h2 {
      text-align: center;
      color: #007BFF;
    }

    label {
      display: block;
      margin-top: 15px;
      color: #333;
    }

    input, select, button {
      width: 100%;
      padding: 10px;
      margin-top: 5px;
      border: 1px solid #ccc;
      border-radius: 4px;
      box-sizing: border-box;
    }

    button {
      background-color: #007BFF;
      color: white;
      font-weight: bold;
      margin-top: 20px;
      border: none;
      cursor: pointer;
    }

    button:hover {
      background-color: #0056b3;
    }

    .register-link {
      text-align: center;
      margin-top: 20px;
    }

    .register-link a {
      color: #007BFF;
      text-decoration: none;
    }

    .register-link a:hover {
      text-decoration: underline;
    }
  </style>
</head>
<body>

<div class="login-container">
  <h2>Login</h2>
  <form action="LoginServlet" method="post">
    <label>Username:</label>
    <input type="text" name="username" required />

    <label>Password:</label>
    <input type="password" name="password" required />

    <label>Role:</label>
    <select name="role" required>
      <option value="">Select Role</option>
      <option value="Guest">Guest</option>
      <option value="Event Manager">Event Manager</option>
      <option value="Venue Manager">Venue Manager</option>
      <option value="Vendor Manager">Vendor Manager</option>
      <option value="Guest Manager">Guest Manager</option>
      <option value="Admin">Admin</option>
    </select>

    <button type="submit">Login</button>
  </form>

  <div class="register-link">
    <p>Not registered? <a href="Register.jsp">Register as Guest</a></p>
  </div>
</div>

<script> 
  const urlParams = new URLSearchParams(window.location.search);
  const error = urlParams.get('error');

  if (error) {
    Swal.fire({
      icon: 'error',
      title: 'Login Failed',
      text: decodeURIComponent(error),
      confirmButtonColor: '#007BFF'
    });
  }
</script>

</body>
</html>
