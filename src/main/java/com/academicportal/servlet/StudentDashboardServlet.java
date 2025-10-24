package com.academicportal.servlet;

import com.academicportal.dao.MarksDAO;
import com.academicportal.dao.StudentDAO;
import com.academicportal.model.Mark;
import com.academicportal.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/student/dashboard")
public class StudentDashboardServlet extends HttpServlet {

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

        // Check if user is a student
        if (!"STUDENT".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        // Get student details with CGPA
        StudentDAO studentDAO = new StudentDAO();
        Student student = studentDAO.getStudentWithCGPA(userId);

        // Get marks
        MarksDAO marksDAO = new MarksDAO();
        List<Mark> marks = marksDAO.getMarksByStudentId(userId);

        // Set attributes for JSP
        request.setAttribute("student", student);
        request.setAttribute("marks", marks);

        // Forward to JSP
        request.getRequestDispatcher("/student/dashboard.jsp").forward(request, response);
    }
}