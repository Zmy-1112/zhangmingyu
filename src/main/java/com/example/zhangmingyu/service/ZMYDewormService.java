package com.example.zhangmingyu.service;

import com.example.zhangmingyu.entity.ZMYDeworm;
import java.util.List;

public interface ZMYDewormService {
    int addDeworm(ZMYDeworm deworm);
    int deleteDeworm(Integer id);
    int updateDeworm(ZMYDeworm deworm);
    ZMYDeworm getDewormById(Integer id);
    List<ZMYDeworm> getDewormList(Integer petId);
}