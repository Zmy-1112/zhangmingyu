package com.example.zhangmingyu.service.impl;

import org.springframework.stereotype.Service;
import com.example.zhangmingyu.entity.ZMYPetHealth;
import com.example.zhangmingyu.mapper.ZMYPetHealthMapper;
import com.example.zhangmingyu.service.ZMYPetHealthService;
import jakarta.annotation.Resource;
import java.util.List;

@Service
public class ZMYPetHealthServiceImpl implements ZMYPetHealthService {

    @Resource
    private ZMYPetHealthMapper healthMapper;

    @Override
    public int addHealth(ZMYPetHealth health) {
        return healthMapper.insertHealth(health);
    }

    @Override
    public List<ZMYPetHealth> getHealthList(Integer petId) {
        return healthMapper.listHealthByPetId(petId);
    }

    @Override
    public ZMYPetHealth getHealthById(Integer id) {
        return healthMapper.selectHealthById(id);
    }

    @Override
    public int updateHealth(ZMYPetHealth health) {
        return healthMapper.updateHealth(health);
    }

    @Override
    public int deleteHealth(Integer id) {
        return healthMapper.deleteHealthById(id);
    }
}