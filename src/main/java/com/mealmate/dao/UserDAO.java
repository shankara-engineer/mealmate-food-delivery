package com.mealmate.dao;

import java.util.List;

import com.mealmate.model.User;

public interface UserDAO {

    int addUser(User user);

    User getUserById(int userId);

    User getUserByEmail(String email);

    List<User> getAllUsers();

    int updateUser(User user);

    int deleteUser(int userId);

    User validateUser(String email, String password);
}