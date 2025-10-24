package com.academicportal.servlet;

import com.academicportal.dao.StudentDAO;
import com.academicportal.dao.TeacherDAO;
import com.academicportal.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userId = request.getParameter("userId");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        User user = null;

        // Check role and authenticate
        if ("STUDENT".equals(role)) {
            StudentDAO studentDAO = new StudentDAO();
            user = studentDAO.login(userId, password);
        } else if ("TEACHER".equals(role)) {
            TeacherDAO teacherDAO = new TeacherDAO();
            user = teacherDAO.login(userId, password);
        }

        if (user != null) {
            // Login successful - create session
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("userId", user.getUserId());
            session.setAttribute("role", user.getRole());

            // Redirect to appropriate dashboard
            if ("STUDENT".equals(role)) {
                response.sendRedirect(request.getContextPath() + "/student/dashboard");
            } else {
                response.sendRedirect(request.getContextPath() + "/teacher/dashboard");
            }
        } else {
            // Login failed
            request.setAttribute("error", "Invalid credentials! Please try again.");
            request.getRequestDispatcher("/login.html").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect to login page
        response.sendRedirect(request.getContextPath() + "/login.html");
    }
}
