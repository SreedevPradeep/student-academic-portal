<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.academicportal.model.Mark" %>
<%
    List<Mark> marks = (List<Mark>) request.getAttribute("marks");
    String teacherId = (String) request.getAttribute("teacherId");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View All Marks</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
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
        .header h1 { font-size: 24px; }
        .back-btn {
            background: white;
            color: #667eea;
            padding: 10px 20px;
            border: none;
            border-radius: 5px;
            text-decoration: none;
            font-weight: 600;
        }
        .container {
            max-width: 1400px;
            margin: 30px auto;
            padding: 0 20px;
        }
        .card {
            background: white;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        .card h2 {
            color: #333;
            margin-bottom: 20px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th {
            background: #f8f9fa;
            padding: 15px;
            text-align: left;
            font-weight: 600;
            color: #555;
            border-bottom: 2px solid #ddd;
            font-size: 14px;
        }
        td {
            padding: 15px;
            border-bottom: 1px solid #eee;
            color: #666;
            font-size: 14px;
        }
        tr:hover {
            background: #f8f9fa;
        }
        .grade {
            padding: 5px 15px;
            border-radius: 20px;
            font-weight: 600;
            display: inline-block;
            font-size: 13px;
        }
        .grade-a-plus { background: #d4edda; color: #155724; }
        .grade-a { background: #d1ecf1; color: #0c5460; }
        .grade-b-plus { background: #fff3cd; color: #856404; }
        .grade-b { background: #ffeaa7; color: #856404; }
        .grade-c { background: #f8d7da; color: #721c24; }
        .grade-fail { background: #f5c6cb; color: #721c24; }
        .empty-message {
            text-align: center;
            color: #999;
            padding: 60px 20px;
            font-size: 16px;
        }
        .stats {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 20px;
            margin-bottom: 30px;
        }
        .stat-box {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 20px;
            border-radius: 8px;
            text-align: center;
        }
        .stat-box h3 {
            font-size: 32px;
            margin-bottom: 5px;
        }
        .stat-box p {
            font-size: 14px;
            opacity: 0.9;
        }
    </style>
</head>
<body>
<div class="header">
    <h1>📊 View All Marks</h1>
    <a href="<%= request.getContextPath() %>/teacher/dashboard" class="back-btn">← Back to Dashboard</a>
</div>

<div class="container">
    <div class="card">
        <h2>All Uploaded Marks</h2>

        <% if (marks != null && !marks.isEmpty()) { %>
        <div class="stats">
            <div class="stat-box">
                <h3><%= marks.size() %></h3>
                <p>Total Records</p>
            </div>
        </div>

        <table>
            <thead>
            <tr>
                <th>Student ID</th>
                <th>Subject Code</th>
                <th>Subject Name</th>
                <th>Internal</th>
                <th>External</th>
                <th>Total</th>
                <th>Grade</th>
                <th>Semester</th>
                <th>Academic Year</th>
                <th>Uploaded By</th>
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
                <td><strong><%= mark.getStudentId() %></strong></td>
                <td><%= mark.getSubjectCode() %></td>
                <td><%= mark.getSubjectName() != null ? mark.getSubjectName() : "-" %></td>
                <td><%= String.format("%.1f", mark.getInternalMarks()) %></td>
                <td><%= String.format("%.1f", mark.getExternalMarks()) %></td>
                <td><strong><%= String.format("%.1f", mark.getTotalMarks()) %></strong></td>
                <td><span class="<%= gradeClass %>"><%= mark.getGrade() %></span></td>
                <td><%= mark.getSemester() %></td>
                <td><%= mark.getAcademicYear() %></td>
                <td><%= mark.getUploadedBy() %></td>
            </tr>
            <% } %>
            </tbody>
        </table>
        <% } else { %>
        <div class="empty-message">
            <p>📭 No marks have been uploaded yet.</p>
            <p style="margin-top: 10px; font-size: 14px;">
                <a href="<%= request.getContextPath() %>/teacher/upload-marks"
                   style="color: #667eea; text-decoration: none;">
                    Click here to upload marks
                </a>
            </p>
        </div>
        <% } %>
    </div>
</div>
</body>
</html>