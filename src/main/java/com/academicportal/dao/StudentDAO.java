package com.academicportal.dao;

import com.academicportal.model.Student;
import com.academicportal.model.User;
import com.academicportal.util.DatabaseConnection;

import java.sql.*;

public class StudentDAO implements UserDAO {
    private Connection connection;

    public StudentDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    @Override
    public User getUserById(String userId) {
        return getStudentById(userId);
    }

    @Override
    public User login(String userId, String password) {
        String query = "SELECT s.*, u.password FROM students s " +
                "JOIN users u ON s.student_id = u.user_id " +
                "WHERE s.student_id = ? AND u.password = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, userId);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToStudent(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean updatePassword(String userId, String newPassword) {
        String query = "UPDATE users SET password = ? WHERE user_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, newPassword);
            pstmt.setString(2, userId);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Student getStudentById(String studentId) {
        String query = "SELECT * FROM students WHERE student_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, studentId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToStudent(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Student getStudentWithCGPA(String studentId) {
        Student student = getStudentById(studentId);
        if (student != null) {
            double cgpa = calculateCGPA(studentId);
            student.setCgpa(cgpa);
        }
        return student;
    }

    public double calculateCGPA(String studentId) {
        String query = "SELECT m.grade, s.credits FROM marks m " +
                "JOIN subjects s ON m.subject_code = s.subject_code " +
                "WHERE m.student_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, studentId);
            ResultSet rs = pstmt.executeQuery();

            double totalGradePoints = 0;
            int totalCredits = 0;

            while (rs.next()) {
                String grade = rs.getString("grade");
                int credits = rs.getInt("credits");

                double gradePoint = convertGradeToPoint(grade);
                totalGradePoints += gradePoint * credits;
                totalCredits += credits;
            }

            if (totalCredits > 0) {
                return totalGradePoints / totalCredits;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    private double convertGradeToPoint(String grade) {
        switch (grade) {
            case "A+": return 10.0;
            case "A": return 9.0;
            case "B+": return 8.0;
            case "B": return 7.0;
            case "C": return 6.0;
            case "D": return 5.0;
            default: return 0.0;
        }
    }

    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        Student student = new Student();
        student.setUserId(rs.getString("student_id"));
        student.setName(rs.getString("name"));
        student.setEmail(rs.getString("email"));
        student.setDepartment(rs.getString("department"));
        student.setSemester(rs.getInt("semester"));
        student.setBatchYear(rs.getInt("batch_year"));
        student.setRole("STUDENT");
        return student;
    }
}
