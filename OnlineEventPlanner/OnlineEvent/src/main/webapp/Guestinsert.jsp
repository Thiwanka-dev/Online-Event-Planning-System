<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
    String errorMsg = request.getParameter("error");
    if (errorMsg != null && !errorMsg.isEmpty()) {
%>
    <script>alert("<%= errorMsg %>");</script>
<%
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Event Registration</title>
    <style>
    * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    }

    body {
        background-color: #f5f5f5;
        padding: 20px;
        display: flex;
        justify-content: center;
        align-items: center;
        min-height: 100vh;
    }

    h1 {
        color: #2c3e50;
        text-align: center;
        margin-bottom: 30px;
        font-size: 2.2rem;
    }

    form {
        background-color: white;
        padding: 30px;
        border-radius: 10px;
        box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
        width: 100%;
        max-width: 500px;
    }

    .form-group {
        margin-bottom: 20px;
    }

    label {
        display: block;
        margin-bottom: 8px;
        font-weight: 600;
        color: #34495e;
    }

    input[type="text"],
    input[type="email"],
    input[type="tel"] {
        width: 100%;
        padding: 12px;
        border: 1px solid #ddd;
        border-radius: 5px;
        font-size: 16px;
        transition: border-color 0.3s;
    }

    input[type="text"]:focus,
    input[type="email"]:focus,
    input[type="tel"]:focus {
        border-color: #3498db;
        outline: none;
        box-shadow: 0 0 0 3px rgba(52, 152, 219, 0.2);
    }

    input[type="submit"] {
        background-color: #3498db;
        color: white;
        border: none;
        padding: 12px 20px;
        font-size: 16px;
        border-radius: 5px;
        cursor: pointer;
        width: 100%;
        font-weight: 600;
        transition: background-color 0.3s;
    }

    input[type="submit"]:hover {
        background-color: #2980b9;
    }

    @media (max-width: 600px) {
        form {
            padding: 20px;
        }

        h1 {
            font-size: 1.8rem;
        }
    }
    
</style>

    <script>
        function validateForm() {
            const name = document.getElementById("name").value.trim();
            const email = document.getElementById("email").value.trim();
            const phone = document.getElementById("phoneNo").value.trim();
            const event = document.getElementById("event").value.trim();

            const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
            const phonePattern = /^\d{10}$/;

            if (name === "") {
                alert("❗ Full Name is required.");
                return false;
            }
            
            if (email === "") {
                alert("❗ Email is required.");
                return false;
            }
            
            if (phone === "") {
                alert("❗ Phone number is required.");
                return false;
            }

            if (!emailPattern.test(email)) {
                alert("❗ Please enter a valid email address. Example: user@example.com");
                return false;
            }

            if (!phonePattern.test(phone)) {
                alert("❗ Phone number must be exactly 10 digits. Example: 0712345678");
                return false;
            }

            if (event === "") {
                alert("❗ Event name is required.");
                return false;
            }

            return true;
        }

        function limitPhoneDigits(input) {
            input.value = input.value.replace(/\D/g, '').slice(0, 10);
        }
    </script>
</head>

<body>

    <form action="GuestinsertServlet" method="post" onsubmit="return validateForm()" novalidate>

        <h1>Event Registration Form</h1>

        <div class="form-group">
            <label for="name">Full Name:</label>
            <input type="text" id="name" name="name" required placeholder="e.g. Surantha Madhuranga">
        </div>

        <div class="form-group">
            <label for="email">Email Address:</label>
            <input type="email" id="email" name="email" required placeholder="e.g. sura@gmail.com">
        </div>

        <div class="form-group">
            <label for="phoneNo">Phone Number:</label>
            <input type="tel" id="phoneNo" name="phoneNo" required
                   oninput="limitPhoneDigits(this)" placeholder="e.g. 0712345678">
        </div>

        <div class="form-group">
            <label for="event">Event Name:</label>
            <input type="text" id="event" name="event" required placeholder="e.g. Birthday">
        </div>

        <input type="submit" value="Submit">
    </form>

</body>
</html>
