<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.academicportal.model.Teacher" %>
<%
    Teacher teacher = (Teacher) request.getAttribute("teacher");

    if (teacher == null) {
        response.sendRedirect(request.getContextPath() + "/login.html");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Teacher Dashboard</title>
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

        .logout-btn {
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
            max-width: 1200px;
            margin: 30px auto;
            padding: 0 20px;
        }

        .profile-card {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            margin-bottom: 30px;
        }

        .profile-card h2 {
            color: #333;
            margin-bottom: 15px;
        }

        .profile-card p {
            color: #666;
            margin: 8px 0;
        }

        .actions-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 20px;
        }

        .action-card {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            text-align: center;
            transition: transform 0.3s, box-shadow 0.3s;
            cursor: pointer;
            text-decoration: none;
            color: inherit;
            display: block;
        }

        .action-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 5px 20px rgba(0,0,0,0.2);
        }

        .action-icon {
            font-size: 48px;
            margin-bottom: 15px;
        }

        .action-card h3 {
            color: #333;
            margin-bottom: 10px;
        }

        .action-card p {
            color: #999;
            font-size: 14px;
        }

        .card-upload {
            border-top: 4px solid #667eea;
        }

        .card-view {
            border-top: 4px solid #764ba2;
        }

        .card-students {
            border-top: 4px solid #f093fb;
        }
    </style>
</head>
<body>
<div class="header">
    <h1>👨‍🏫 Teacher Dashboard</h1>
    <a href="<%= request.getContextPath() %>/logout" class="logout-btn">Logout</a>
</div>

<div class="container">
    <div class="profile-card">
        <h2>Welcome, <%= teacher.getName() %>!</h2>
        <p><strong>Teacher ID:</strong> <%= teacher.getUserId() %></p>
        <p><strong>Email:</strong> <%= teacher.getEmail() %></p>
        <p><strong>Department:</strong> <%= teacher.getDepartment() %></p>
        <p><strong>Specialization:</strong> <%= teacher.getSpecialization() %></p>
    </div>

    <div class="actions-grid">
        <a href="<%= request.getContextPath() %>/teacher/upload-marks" class="action-card card-upload">
            <div class="action-icon">📝</div>
            <h3>Upload Marks</h3>
            <p>Add or update student marks</p>
        </a>

        <a href="<%= request.getContextPath() %>/teacher/view-marks" class="action-card card-view">
            <div class="action-icon">📊</div>
            <h3>View All Marks</h3>
            <p>View marks uploaded by you</p>
        </a>

        <a href="<%= request.getContextPath() %>/teacher/students" class="action-card card-students">
            <div class="action-icon">👥</div>
            <h3>Student List</h3>
            <p>View all students</p>
        </a>
    </div>
</div>
</body>
</html>