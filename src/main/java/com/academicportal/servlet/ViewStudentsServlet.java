package com.academicportal.servlet;

import com.academicportal.dao.StudentDAO;
import com.academicportal.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import com.academicportal.util.DatabaseConnection;

@WebServlet("/teacher/students")
public class ViewStudentsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || !"TEACHER".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        List<Student> students = new ArrayList<>();

        try {
            Connection conn = DatabaseConnection.getInstance().getConnection();
            Statement stmt = conn.createStatement();
            String query = "SELECT * FROM students ORDER BY student_id";
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Student student = new Student();
                student.setUserId(rs.getString("student_id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setDepartment(rs.getString("department"));
                student.setSemester(rs.getInt("semester"));
                student.setBatchYear(rs.getInt("batch_year"));
                students.add(student);
            }

            rs.close();
            stmt.close();

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error loading students: " + e.getMessage());
        }

        request.setAttribute("students", students);
        request.getRequestDispatcher("/teacher/students.jsp").forward(request, response);
    }
}
