package com.example.zhangmingyu.service;

import com.example.zhangmingyu.entity.ZMYVaccine;
import java.util.List;

public interface ZMYVaccineService {
    int addVaccine(ZMYVaccine vaccine);
    int deleteVaccine(Integer id);
    int updateVaccine(ZMYVaccine vaccine);
    ZMYVaccine getVaccineById(Integer id);
    List<ZMYVaccine> getVaccineList(Integer petId);
}