package com.example.service;

import com.example.entity.User;
import com.example.mapper.UserMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Resource
    private UserMapper userMapper;

    public Integer login(String username, String password) {
        User user = userMapper.getByUsername(username);
        return (user != null && password.equals(user.getPassword())) ? user.getId() : null;
    }
}
