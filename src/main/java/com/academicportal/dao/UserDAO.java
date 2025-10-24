package com.academicportal.dao;

import com.academicportal.model.User;

public interface UserDAO {
    User getUserById(String userId);
    User login(String userId, String password);
    boolean updatePassword(String userId, String newPassword);
}
