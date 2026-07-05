package com.example.zhangmingyu.service;

import com.example.zhangmingyu.entity.ZMYPetHealth;
import java.util.List;

public interface ZMYPetHealthService {
    int addHealth(ZMYPetHealth health);
    List<ZMYPetHealth> getHealthList(Integer petId);
    ZMYPetHealth getHealthById(Integer id);
    int updateHealth(ZMYPetHealth health);
    int deleteHealth(Integer id);
}