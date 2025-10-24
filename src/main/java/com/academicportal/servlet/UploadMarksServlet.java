package com.academicportal.servlet;

import com.academicportal.dao.MarksDAO;
import com.academicportal.model.Mark;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/teacher/upload-marks")
public class UploadMarksServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Check if user is logged in as teacher
        HttpSession session = request.getSession(false);
        if (session == null || !"TEACHER".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        // Get list of students
        MarksDAO marksDAO = new MarksDAO();
        List<String> studentIds = marksDAO.getAllStudentIds();

        request.setAttribute("studentIds", studentIds);
        request.getRequestDispatcher("/teacher/upload-marks.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Check if user is logged in as teacher
        HttpSession session = request.getSession(false);
        if (session == null || !"TEACHER".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        String teacherId = (String) session.getAttribute("userId");

        // Get form data
        String studentId = request.getParameter("studentId");
        String subjectCode = request.getParameter("subjectCode");
        double internalMarks = Double.parseDouble(request.getParameter("internalMarks"));
        double externalMarks = Double.parseDouble(request.getParameter("externalMarks"));
        int semester = Integer.parseInt(request.getParameter("semester"));
        String academicYear = request.getParameter("academicYear");

        // Create Mark object
        Mark mark = new Mark(studentId, subjectCode, internalMarks, externalMarks, semester, academicYear);
        mark.setUploadedBy(teacherId);

        // Save to database
        MarksDAO marksDAO = new MarksDAO();
        boolean success = marksDAO.addOrUpdateMarks(mark);

        if (success) {
            request.setAttribute("message", "Marks uploaded successfully!");
        } else {
            request.setAttribute("error", "Failed to upload marks. Please try again.");
        }

        // Reload the page with student list
        List<String> studentIds = marksDAO.getAllStudentIds();
        request.setAttribute("studentIds", studentIds);

        request.getRequestDispatcher("/teacher/upload-marks.jsp").forward(request, response);
    }
}