package com.academicportal.dao;

import com.academicportal.model.Teacher;
import com.academicportal.model.User;
import com.academicportal.util.DatabaseConnection;

import java.sql.*;

public class TeacherDAO implements UserDAO {
    private Connection connection;

    public TeacherDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    @Override
    public User getUserById(String userId) {
        return getTeacherById(userId);
    }

    @Override
    public User login(String userId, String password) {
        String query = "SELECT t.*, u.password FROM teachers t " +
                "JOIN users u ON t.teacher_id = u.user_id " +
                "WHERE t.teacher_id = ? AND u.password = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, userId);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToTeacher(rs);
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

    public Teacher getTeacherById(String teacherId) {
        String query = "SELECT * FROM teachers WHERE teacher_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, teacherId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToTeacher(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private Teacher mapResultSetToTeacher(ResultSet rs) throws SQLException {
        Teacher teacher = new Teacher();
        teacher.setUserId(rs.getString("teacher_id"));
        teacher.setName(rs.getString("name"));
        teacher.setEmail(rs.getString("email"));
        teacher.setDepartment(rs.getString("department"));
        teacher.setSpecialization(rs.getString("specialization"));
        teacher.setRole("TEACHER");
        return teacher;
    }
}