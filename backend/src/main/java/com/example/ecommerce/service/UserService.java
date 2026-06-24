package com.example.ecommerce.service;

import com.example.ecommerce.entity.User;

public interface UserService {

    User login(String username, String password);

    User register(User user);

    User getUserByToken(String token);

    boolean logout(String token);

}
