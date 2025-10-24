<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%
    List<String> studentIds = (List<String>) request.getAttribute("studentIds");
    String message = (String) request.getAttribute("message");
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Upload Marks</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f5f6fa;
        }

        .header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 20px 40px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .header h1 {
            font-size: 24px;
        }

        .back-btn {
            background: white;
            color: #667eea;
            padding: 10px 20px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-weight: 600;
            text-decoration: none;
        }

        .container {
            max-width: 800px;
            margin: 30px auto;
            padding: 0 20px;
        }

        .form-card {
            background: white;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        .form-card h2 {
            color: #333;
            margin-bottom: 30px;
        }

        .form-group {
            margin-bottom: 20px;
        }

        label {
            display: block;
            margin-bottom: 8px;
            color: #555;
            font-weight: 500;
        }

        input[type="text"],
        input[type="number"],
        select {
            width: 100%;
            padding: 12px;
            border: 1px solid #ddd;
            border-radius: 5px;
            font-size: 14px;
        }

        input:focus,
        select:focus {
            outline: none;
            border-color: #667eea;
        }

        .btn-submit {
            width: 100%;
            padding: 12px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 16px;
            font-weight: 600;
            cursor: pointer;
            transition: transform 0.2s;
        }

        .btn-submit:hover {
            transform: translateY(-2px);
        }

        .message {
            padding: 15px;
            border-radius: 5px;
            margin-bottom: 20px;
            text-align: center;
            font-weight: 500;
        }

        .success {
            background: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }

        .error {
            background: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }

        .form-row {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
        }

        small {
            color: #999;
            font-size: 12px;
        }
    </style>
</head>
<body>
<div class="header">
    <h1>📝 Upload Marks</h1>
    <a href="<%= request.getContextPath() %>/teacher/dashboard" class="back-btn">← Back to Dashboard</a>
</div>

<div class="container">
    <div class="form-card">
        <h2>Enter Student Marks</h2>

        <% if (message != null) { %>
        <div class="message success"><%= message %></div>
        <% } %>

        <% if (error != null) { %>
        <div class="message error"><%= error %></div>
        <% } %>

        <form action="<%= request.getContextPath() %>/teacher/upload-marks" method="POST">
            <div class="form-group">
                <label for="studentId">Student ID:</label>
                <select id="studentId" name="studentId" required>
                    <option value="">-- Select Student --</option>
                    <% if (studentIds != null) {
                        for (String id : studentIds) { %>
                    <option value="<%= id %>"><%= id %></option>
                    <%  }
                    } %>
                </select>
            </div>

            <div class="form-group">
                <label for="subjectCode">Subject Code:</label>
                <select id="subjectCode" name="subjectCode" required>
                    <option value="">-- Select Subject --</option>
                    <option value="CS501">CS501 - Object Oriented Programming</option>
                    <option value="CS502">CS502 - Database Management Systems</option>
                    <option value="CS503">CS503 - Computer Networks</option>
                    <option value="CS504">CS504 - Software Engineering</option>
                    <option value="CS505">CS505 - Operating Systems</option>
                </select>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="internalMarks">Internal Marks:</label>
                    <input type="number" id="internalMarks" name="internalMarks"
                           min="0" max="40" step="0.5" required>
                    <small>Max: 40</small>
                </div>

                <div class="form-group">
                    <label for="externalMarks">External Marks:</label>
                    <input type="number" id="externalMarks" name="externalMarks"
                           min="0" max="60" step="0.5" required>
                    <small>Max: 60</small>
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="semester">Semester:</label>
                    <select id="semester" name="semester" required>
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
                    <label for="academicYear">Academic Year:</label>
                    <input type="text" id="academicYear" name="academicYear"
                           placeholder="e.g., 2024-25" required>
                </div>
            </div>

            <button type="submit" class="btn-submit">Upload Marks</button>
        </form>
    </div>
</div>
</body>
</html>