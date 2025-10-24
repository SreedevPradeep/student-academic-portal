
package com.academicportal.dao;

import com.academicportal.model.Mark;
import com.academicportal.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MarksDAO {
    private Connection connection;

    public MarksDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public List<Mark> getMarksByStudentId(String studentId) {
        List<Mark> marks = new ArrayList<>();
        String query = "SELECT m.*, s.subject_name, s.credits " +
                "FROM marks m " +
                "JOIN subjects s ON m.subject_code = s.subject_code " +
                "WHERE m.student_id = ? " +
                "ORDER BY m.semester, s.subject_code";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, studentId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                marks.add(mapResultSetToMark(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return marks;
    }

    public List<Mark> getMarksByStudentAndSemester(String studentId, int semester) {
        List<Mark> marks = new ArrayList<>();
        String query = "SELECT m.*, s.subject_name, s.credits " +
                "FROM marks m " +
                "JOIN subjects s ON m.subject_code = s.subject_code " +
                "WHERE m.student_id = ? AND m.semester = ? " +
                "ORDER BY s.subject_code";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, studentId);
            pstmt.setInt(2, semester);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                marks.add(mapResultSetToMark(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return marks;
    }

    public boolean addOrUpdateMarks(Mark mark) {
        String query = "INSERT INTO marks (student_id, subject_code, internal_marks, " +
                "external_marks, grade, semester, academic_year, uploaded_by) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE " +
                "internal_marks = VALUES(internal_marks), " +
                "external_marks = VALUES(external_marks), " +
                "grade = VALUES(grade), " +
                "uploaded_by = VALUES(uploaded_by)";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, mark.getStudentId());
            pstmt.setString(2, mark.getSubjectCode());
            pstmt.setDouble(3, mark.getInternalMarks());
            pstmt.setDouble(4, mark.getExternalMarks());
            pstmt.setString(5, mark.getGrade());
            pstmt.setInt(6, mark.getSemester());
            pstmt.setString(7, mark.getAcademicYear());
            pstmt.setString(8, mark.getUploadedBy());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<String> getAllStudentIds() {
        List<String> studentIds = new ArrayList<>();
        String query = "SELECT student_id FROM students ORDER BY student_id";

        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                studentIds.add(rs.getString("student_id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return studentIds;
    }

    private Mark mapResultSetToMark(ResultSet rs) throws SQLException {
        Mark mark = new Mark();
        mark.setMarkId(rs.getInt("mark_id"));
        mark.setStudentId(rs.getString("student_id"));
        mark.setSubjectCode(rs.getString("subject_code"));
        mark.setInternalMarks(rs.getDouble("internal_marks"));
        mark.setExternalMarks(rs.getDouble("external_marks"));
        mark.setTotalMarks(rs.getDouble("total_marks"));
        mark.setGrade(rs.getString("grade"));
        mark.setSemester(rs.getInt("semester"));
        mark.setAcademicYear(rs.getString("academic_year"));
        mark.setUploadedBy(rs.getString("uploaded_by"));
        mark.setUploadedAt(rs.getTimestamp("uploaded_at"));

        try {
            mark.setSubjectName(rs.getString("subject_name"));
            mark.setCredits(rs.getInt("credits"));
        } catch (SQLException e) {
            // Subject details might not be in result set
        }

        return mark;
    }
    // Get all marks from database
    public List<Mark> getAllMarks() {
        List<Mark> marks = new ArrayList<>();
        String query = "SELECT m.*, s.subject_name, s.credits, st.name as student_name " +
                "FROM marks m " +
                "JOIN subjects s ON m.subject_code = s.subject_code " +
                "JOIN students st ON m.student_id = st.student_id " +
                "ORDER BY m.uploaded_at DESC";

        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Mark mark = mapResultSetToMark(rs);
                // Add student name for display
                try {
                    mark.setSubjectName(rs.getString("subject_name"));
                    mark.setCredits(rs.getInt("credits"));
                } catch (SQLException e) {
                    // Ignore if columns not found
                }
                marks.add(mark);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return marks;
    }
}