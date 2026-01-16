package com.andropov.spring.springboot.springbootapplic.dao;



import com.andropov.spring.springboot.springbootapplic.model.User;

import java.util.List;

public interface UserDao {
    void addUser(User user);

    List<User> listUsers();

    User getUserById(int id);

    void deleteUserById(int id);

}
