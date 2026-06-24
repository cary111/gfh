package com.example.ecommerce.service.impl;

import com.example.ecommerce.entity.User;
import com.example.ecommerce.mapper.UserMapper;
import com.example.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if (user != null && user.getStatus() == 1) {
            String encryptedPassword = DigestUtils.md5DigestAsHex(password.getBytes());
            if (encryptedPassword.equals(user.getPassword())) {
                String token = UUID.randomUUID().toString().replace("-", "");
                long expireTime = System.currentTimeMillis() + 24 * 60 * 60 * 1000;
                user.setToken(token);
                user.setTokenExpireTime(expireTime);
                user.setUpdatedAt(System.currentTimeMillis());
                userMapper.update(user);
                user.setPassword(null);
                return user;
            }
        }
        return null;
    }

    @Override
    public User register(User user) {
        User existingUser = userMapper.selectByUsername(user.getUsername());
        if (existingUser != null) {
            return null;
        }
        long now = System.currentTimeMillis();
        user.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
        user.setStatus(1);
        user.setCreatedAt(now);
        user.setUpdatedAt(now);
        userMapper.insert(user);
        user.setPassword(null);
        return user;
    }

    @Override
    public User getUserByToken(String token) {
        if (token == null || token.isEmpty()) {
            return null;
        }
        return userMapper.selectByToken(token, System.currentTimeMillis());
    }

    @Override
    public boolean logout(String token) {
        User user = userMapper.selectByToken(token, System.currentTimeMillis());
        if (user != null) {
            user.setToken(null);
            user.setTokenExpireTime(null);
            user.setUpdatedAt(System.currentTimeMillis());
            userMapper.update(user);
            return true;
        }
        return false;
    }

}