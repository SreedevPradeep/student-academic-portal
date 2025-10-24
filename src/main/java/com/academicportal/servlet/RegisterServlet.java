package com.academicportal.servlet;

import com.academicportal.util.DatabaseConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String role = request.getParameter("role");
        String userId = request.getParameter("userId");
        String password = request.getParameter("password");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String department = request.getParameter("department");

        try {
            Connection conn = DatabaseConnection.getInstance().getConnection();

            // Insert into users table
            String userSql = "INSERT INTO users (user_id, password, role) VALUES (?, ?, ?)";
            PreparedStatement userStmt = conn.prepareStatement(userSql);
            userStmt.setString(1, userId);
            userStmt.setString(2, password);
            userStmt.setString(3, role);
            userStmt.executeUpdate();

            // Insert into student or teacher table
            if ("STUDENT".equals(role)) {
                int semester = Integer.parseInt(request.getParameter("semester"));
                int batchYear = Integer.parseInt(request.getParameter("batchYear"));

                String studentSql = "INSERT INTO students (student_id, name, email, department, semester, batch_year) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement studentStmt = conn.prepareStatement(studentSql);
                studentStmt.setString(1, userId);
                studentStmt.setString(2, name);
                studentStmt.setString(3, email);
                studentStmt.setString(4, department);
                studentStmt.setInt(5, semester);
                studentStmt.setInt(6, batchYear);
                studentStmt.executeUpdate();
            } else if ("TEACHER".equals(role)) {
                String specialization = request.getParameter("specialization");

                String teacherSql = "INSERT INTO teachers (teacher_id, name, email, department, specialization) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement teacherStmt = conn.prepareStatement(teacherSql);
                teacherStmt.setString(1, userId);
                teacherStmt.setString(2, name);
                teacherStmt.setString(3, email);
                teacherStmt.setString(4, department);
                teacherStmt.setString(5, specialization);
                teacherStmt.executeUpdate();
            }

            request.setAttribute("message", "Registration successful! User ID: " + userId);
            request.getRequestDispatcher("/register.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Registration failed: " + e.getMessage());
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }
}
