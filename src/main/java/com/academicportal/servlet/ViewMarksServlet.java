package com.academicportal.servlet;

import com.academicportal.dao.MarksDAO;
import com.academicportal.model.Mark;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/teacher/view-marks")
public class ViewMarksServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || !"TEACHER".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        String teacherId = (String) session.getAttribute("userId");

        // Get all marks from database
        MarksDAO marksDAO = new MarksDAO();
        List<Mark> allMarks = marksDAO.getAllMarks();

        request.setAttribute("marks", allMarks);
        request.setAttribute("teacherId", teacherId);

        request.getRequestDispatcher("/teacher/view-marks.jsp").forward(request, response);
    }
}