package com.example.zhangmingyu.service;

import com.example.zhangmingyu.entity.ZMYPet;
import com.github.pagehelper.PageInfo;
import java.util.List;

public interface ZMYPetService {
    int addPet(ZMYPet pet);
    int delPet(Integer id);
    int editPet(ZMYPet pet);
    ZMYPet findPetById(Integer id);

    List<ZMYPet> findPetList();
    List<ZMYPet> findPetListByUser(Integer userId, Integer id, String name, String owner);

    // 分页版本
    PageInfo<ZMYPet> findPetListByUserWithPage(Integer userId, Integer id, String name, String owner,
                                               Integer pageNum, Integer pageSize);
}