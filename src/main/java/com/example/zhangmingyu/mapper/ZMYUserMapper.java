package com.example.zhangmingyu.mapper;

import com.example.zhangmingyu.entity.ZMYUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ZMYUserMapper {
    ZMYUser selectUser(@Param("username") String username, @Param("password") String password);
    ZMYUser selectByUsername(@Param("username") String username);
    int insertUser(ZMYUser user);
}