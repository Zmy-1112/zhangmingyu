package com.example.zhangmingyu.service.impl;

import org.springframework.stereotype.Service;
import com.example.zhangmingyu.entity.ZMYUser;
import com.example.zhangmingyu.mapper.ZMYUserMapper;
import com.example.zhangmingyu.service.ZMYUserService;
import jakarta.annotation.Resource;

@Service
public class ZMYUserServiceImpl implements ZMYUserService {

    @Resource
    private ZMYUserMapper userMapper;

    @Override
    public ZMYUser login(String username, String password) {
        return userMapper.selectUser(username, password);
    }

    @Override
    public ZMYUser selectByUsername(String username) {
        return userMapper.selectByUsername(username);
    }

    @Override
    public int register(String username, String password) {
        ZMYUser user = new ZMYUser();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole("user");   // 新增：默认普通用户
        return userMapper.insertUser(user);
    }
}