package com.example.zhangmingyu.service;

import com.example.zhangmingyu.entity.ZMYUser;

public interface ZMYUserService {
    ZMYUser login(String username, String password);
    ZMYUser selectByUsername(String username);
    int register(String username, String password);
}