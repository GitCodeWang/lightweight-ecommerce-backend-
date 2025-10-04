package com.example.controller;

import com.example.common.Result;
import com.example.entity.User;
import com.example.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Resource
    private UserService userService;

    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        Integer userId = userService.login(user.getUsername(), user.getPassword());
        return userId != null ? Result.success(userId) : Result.error("500", "登陆失败");
    }
}
