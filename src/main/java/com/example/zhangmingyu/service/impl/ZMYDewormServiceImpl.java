package com.example.zhangmingyu.service.impl;

import com.example.zhangmingyu.entity.ZMYDeworm;
import com.example.zhangmingyu.mapper.ZMYDewormMapper;
import com.example.zhangmingyu.service.ZMYDewormService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ZMYDewormServiceImpl implements ZMYDewormService {
    @Resource
    private ZMYDewormMapper dewormMapper;

    @Override
    public int addDeworm(ZMYDeworm deworm) {
        return dewormMapper.insertDeworm(deworm);
    }

    @Override
    public int deleteDeworm(Integer id) {
        return dewormMapper.deleteDeworm(id);
    }

    @Override
    public int updateDeworm(ZMYDeworm deworm) {
        return dewormMapper.updateDeworm(deworm);
    }

    @Override
    public ZMYDeworm getDewormById(Integer id) {
        return dewormMapper.selectDewormById(id);
    }

    @Override
    public List<ZMYDeworm> getDewormList(Integer petId) {
        return dewormMapper.listDewormByPetId(petId);
    }
}