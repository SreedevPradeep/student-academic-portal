package com.academicportal.servlet;

import com.academicportal.dao.TeacherDAO;
import com.academicportal.model.Teacher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/teacher/dashboard")
public class TeacherDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Check if user is logged in
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        String userId = (String) session.getAttribute("userId");
        String role = (String) session.getAttribute("role");

        // Check if user is a teacher
        if (!"TEACHER".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        // Get teacher details
        TeacherDAO teacherDAO = new TeacherDAO();
        Teacher teacher = teacherDAO.getTeacherById(userId);

        // Set attributes for JSP
        request.setAttribute("teacher", teacher);

        // Forward to JSP
        request.getRequestDispatcher("/teacher/dashboard.jsp").forward(request, response);
    }
}
