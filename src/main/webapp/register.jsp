<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String message = (String) request.getAttribute("message");
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register New User</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }
        .register-container {
            background: white;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 10px 40px rgba(0,0,0,0.2);
            width: 100%;
            max-width: 600px;
        }
        h1 {
            text-align: center;
            color: #333;
            margin-bottom: 10px;
        }
        .subtitle {
            text-align: center;
            color: #666;
            margin-bottom: 30px;
            font-size: 14px;
        }
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            color: #555;
            font-weight: 500;
        }
        input, select {
            width: 100%;
            padding: 12px;
            border: 1px solid #ddd;
            border-radius: 5px;
            font-size: 14px;
        }
        input:focus, select:focus {
            outline: none;
            border-color: #667eea;
        }
        .btn-register {
            width: 100%;
            padding: 12px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 16px;
            font-weight: 600;
            cursor: pointer;
            margin-top: 10px;
        }
        .btn-register:hover {
            transform: translateY(-2px);
        }
        .message {
            padding: 15px;
            border-radius: 5px;
            margin-bottom: 20px;
            text-align: center;
        }
        .success {
            background: #d4edda;
            color: #155724;
        }
        .error {
            background: #f8d7da;
            color: #721c24;
        }
        .dynamic-fields {
            display: none;
        }
        .back-link {
            text-align: center;
            margin-top: 20px;
        }
        .back-link a {
            color: #667eea;
            text-decoration: none;
        }
    </style>
    <script>
        function showRoleFields() {
            const role = document.getElementById('role').value;
            document.getElementById('studentFields').style.display = role === 'STUDENT' ? 'block' : 'none';
            document.getElementById('teacherFields').style.display = role === 'TEACHER' ? 'block' : 'none';
        }
    </script>
</head>
<body>
<div class="register-container">
    <h1>🎓 Register New User</h1>
    <p class="subtitle">Admin Registration Portal</p>

    <% if (message != null) { %>
    <div class="message success"><%= message %></div>
    <% } %>

    <% if (error != null) { %>
    <div class="message error"><%= error %></div>
    <% } %>

    <form action="register" method="POST">
        <div class="form-group">
            <label for="role">Register As:</label>
            <select id="role" name="role" onchange="showRoleFields()" required>
                <option value="">-- Select Role --</option>
                <option value="STUDENT">Student</option>
                <option value="TEACHER">Teacher</option>
            </select>
        </div>

        <div class="form-group">
            <label for="userId">User ID:</label>
            <input type="text" id="userId" name="userId" placeholder="e.g., STU2025001 or TCH001" required>
        </div>

        <div class="form-group">
            <label for="password">Password:</label>
            <input type="password" id="password" name="password" placeholder="Enter password" required>
        </div>

        <div class="form-group">
            <label for="name">Full Name:</label>
            <input type="text" id="name" name="name" placeholder="Enter full name" required>
        </div>

        <div class="form-group">
            <label for="email">Email:</label>
            <input type="email" id="email" name="email" placeholder="Enter email" required>
        </div>

        <div class="form-group">
            <label for="department">Department:</label>
            <input type="text" id="department" name="department" placeholder="e.g., Computer Science" required>
        </div>

        <!-- Student-specific fields -->
        <div id="studentFields" class="dynamic-fields">
            <div class="form-group">
                <label for="semester">Semester:</label>
                <select id="semester" name="semester">
                    <option value="">-- Select --</option>
                    <option value="1">Semester 1</option>
                    <option value="2">Semester 2</option>
                    <option value="3">Semester 3</option>
                    <option value="4">Semester 4</option>
                    <option value="5">Semester 5</option>
                    <option value="6">Semester 6</option>
                    <option value="7">Semester 7</option>
                    <option value="8">Semester 8</option>
                </select>
            </div>

            <div class="form-group">
                <label for="batchYear">Batch Year:</label>
                <input type="number" id="batchYear" name="batchYear" placeholder="e.g., 2023" min="2020" max="2030">
            </div>
        </div>

        <!-- Teacher-specific fields -->
        <div id="teacherFields" class="dynamic-fields">
            <div class="form-group">
                <label for="specialization">Specialization:</label>
                <input type="text" id="specialization" name="specialization" placeholder="e.g., Data Structures">
            </div>
        </div>

        <button type="submit" class="btn-register">Register User</button>
    </form>

    <div class="back-link">
        <a href="login.html">← Back to Login</a>
    </div>
</div>
</body>
</html>