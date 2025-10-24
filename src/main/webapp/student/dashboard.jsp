<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.academicportal.model.Student" %>
<%@ page import="com.academicportal.model.Mark" %>
<%@ page import="java.util.List" %>
<%
    Student student = (Student) request.getAttribute("student");
    List<Mark> marks = (List<Mark>) request.getAttribute("marks");

    if (student == null) {
        response.sendRedirect(request.getContextPath() + "/login.html");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Dashboard</title>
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

        .profile-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 20px;
        }

        .profile-info h2 {
            color: #333;
            margin-bottom: 10px;
        }

        .profile-info p {
            color: #666;
            margin: 5px 0;
        }

        .cgpa-box {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 20px 30px;
            border-radius: 10px;
            text-align: center;
        }

        .cgpa-box h3 {
            font-size: 36px;
            margin-bottom: 5px;
        }

        .cgpa-box p {
            font-size: 14px;
        }

        .marks-table {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        .marks-table h2 {
            color: #333;
            margin-bottom: 20px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th {
            background: #f8f9fa;
            padding: 15px;
            text-align: left;
            font-weight: 600;
            color: #555;
            border-bottom: 2px solid #ddd;
        }

        td {
            padding: 15px;
            border-bottom: 1px solid #eee;
            color: #666;
        }

        tr:hover {
            background: #f8f9fa;
        }

        .grade {
            padding: 5px 15px;
            border-radius: 20px;
            font-weight: 600;
            display: inline-block;
        }

        .grade-a-plus { background: #d4edda; color: #155724; }
        .grade-a { background: #d1ecf1; color: #0c5460; }
        .grade-b-plus { background: #fff3cd; color: #856404; }
        .grade-b { background: #ffeaa7; color: #856404; }
        .grade-c { background: #f8d7da; color: #721c24; }
        .grade-fail { background: #f5c6cb; color: #721c24; }
    </style>
</head>
<body>
<div class="header">
    <h1>🎓 Student Dashboard</h1>
    <a href="<%= request.getContextPath() %>/logout" class="logout-btn">Logout</a>
</div>

<div class="container">
    <div class="profile-card">
        <div class="profile-header">
            <div class="profile-info">
                <h2><%= student.getName() %></h2>
                <p><strong>Student ID:</strong> <%= student.getUserId() %></p>
                <p><strong>Email:</strong> <%= student.getEmail() %></p>
                <p><strong>Department:</strong> <%= student.getDepartment() %></p>
                <p><strong>Semester:</strong> <%= student.getSemester() %> | <strong>Batch:</strong> <%= student.getBatchYear() %></p>
            </div>
            <div class="cgpa-box">
                <h3><%= String.format("%.2f", student.getCgpa()) %></h3>
                <p>CGPA</p>
            </div>
        </div>
    </div>

    <div class="marks-table">
        <h2>📊 Academic Performance</h2>
        <% if (marks != null && !marks.isEmpty()) { %>
        <table>
            <thead>
            <tr>
                <th>Subject Code</th>
                <th>Subject Name</th>
                <th>Internal</th>
                <th>External</th>
                <th>Total</th>
                <th>Grade</th>
                <th>Credits</th>
            </tr>
            </thead>
            <tbody>
            <% for (Mark mark : marks) {
                String gradeClass = "grade ";
                switch(mark.getGrade()) {
                    case "A+": gradeClass += "grade-a-plus"; break;
                    case "A": gradeClass += "grade-a"; break;
                    case "B+": gradeClass += "grade-b-plus"; break;
                    case "B": gradeClass += "grade-b"; break;
                    case "C": gradeClass += "grade-c"; break;
                    default: gradeClass += "grade-fail";
                }
            %>
            <tr>
                <td><%= mark.getSubjectCode() %></td>
                <td><%= mark.getSubjectName() %></td>
                <td><%= String.format("%.1f", mark.getInternalMarks()) %></td>
                <td><%= String.format("%.1f", mark.getExternalMarks()) %></td>
                <td><strong><%= String.format("%.1f", mark.getTotalMarks()) %></strong></td>
                <td><span class="<%= gradeClass %>"><%= mark.getGrade() %></span></td>
                <td><%= mark.getCredits() %></td>
            </tr>
            <% } %>
            </tbody>
        </table>
        <% } else { %>
        <p style="text-align: center; color: #999; padding: 40px;">No marks available yet.</p>
        <% } %>
    </div>
</div>
</body>
</html>