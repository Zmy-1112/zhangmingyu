package com.example.zhangmingyu.service.impl;

import com.example.zhangmingyu.entity.ZMYVaccine;
import com.example.zhangmingyu.mapper.ZMYVaccineMapper;
import com.example.zhangmingyu.service.ZMYVaccineService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ZMYVaccineServiceImpl implements ZMYVaccineService {
    @Resource
    private ZMYVaccineMapper vaccineMapper;

    @Override
    public int addVaccine(ZMYVaccine vaccine) {
        return vaccineMapper.insertVaccine(vaccine);
    }

    @Override
    public int deleteVaccine(Integer id) {
        return vaccineMapper.deleteVaccine(id);
    }

    @Override
    public int updateVaccine(ZMYVaccine vaccine) {
        return vaccineMapper.updateVaccine(vaccine);
    }

    @Override
    public ZMYVaccine getVaccineById(Integer id) {
        return vaccineMapper.selectVaccineById(id);
    }

    @Override
    public List<ZMYVaccine> getVaccineList(Integer petId) {
        return vaccineMapper.listVaccineByPetId(petId);
    }
}