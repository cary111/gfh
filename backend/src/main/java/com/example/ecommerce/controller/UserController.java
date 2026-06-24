package com.example.ecommerce.controller;

import com.example.ecommerce.common.Result;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.exception.BusinessException;
import com.example.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user")
@Validated
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<User> login(@RequestBody User user) {
        if (user.getUsername() == null || user.getPassword() == null) {
            throw new BusinessException("用户名或密码不能为空");
        }
        User result = userService.login(user.getUsername(), user.getPassword());
        if (result != null) {
            return Result.success("登录成功", result);
        }
        throw new BusinessException("用户名或密码错误");
    }

    @PostMapping("/register")
    public Result<User> register(@Valid @RequestBody User user) {
        User result = userService.register(user);
        if (result != null) {
            return Result.success("注册成功", result);
        }
        throw new BusinessException("用户名已存在");
    }

    @PostMapping("/logout")
    public Result<Boolean> logout(@RequestHeader("Authorization") String token) {
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        boolean result = userService.logout(token);
        if (result) {
            return Result.success("退出成功", true);
        }
        throw new BusinessException("退出失败");
    }

    @GetMapping("/info")
    public Result<User> getUserInfo(@RequestHeader("Authorization") String token) {
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        User user = userService.getUserByToken(token);
        if (user != null) {
            user.setPassword(null);
            return Result.success(user);
        }
        throw new BusinessException(401, "未登录或登录已过期");
    }

}