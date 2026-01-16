package com.andropov.spring.springboot.springbootapplic.service;


import com.andropov.spring.springboot.springbootapplic.model.User;

import java.util.List;

public interface UserService {
    List<User> listUsers();

    void addUserService(User user);

    User getUserById(int id);

    void deleteUserById(int id);
}
