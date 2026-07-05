package com.example.zhangmingyu.service.impl;

import com.example.zhangmingyu.entity.ZMYPet;
import com.example.zhangmingyu.mapper.ZMYPetMapper;
import com.example.zhangmingyu.service.ZMYPetService;
import com.example.zhangmingyu.util.UserContextUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ZMYPetServiceImpl implements ZMYPetService {

    @Resource
    private ZMYPetMapper petMapper;

    // ===== 增删改操作：清除缓存 =====
    @Override
    @CacheEvict(value = "pets", allEntries = true)
    public int addPet(ZMYPet pet) {
        return petMapper.insertPet(pet);
    }

    @Override
    @CacheEvict(value = "pets", allEntries = true)
    public int delPet(Integer id) {
        return petMapper.deletePet(id);
    }

    @Override
    @CacheEvict(value = "pets", allEntries = true)
    public int editPet(ZMYPet pet) {
        return petMapper.updatePet(pet);
    }

    // ===== 单个查询不缓存（可自行决定） =====
    @Override
    public ZMYPet findPetById(Integer id) {
        return petMapper.selectPetById(id);
    }

    // ===== 列表查询（缓存） =====
    @Override
    public List<ZMYPet> findPetList() {
        Integer userId = UserContextUtil.getCurrentUserId();
        if (userId == null) return new ArrayList<>();
        if (UserContextUtil.isAdmin()) {
            return petMapper.selectAllPetList(null, null, null);
        } else {
            return petMapper.selectPetList(userId, null, null, null);
        }
    }

    @Override
    public List<ZMYPet> findPetListByUser(Integer userId, Integer id, String name, String owner) {
        if (UserContextUtil.isAdmin()) {
            return petMapper.selectAllPetList(id, name, owner);
        } else {
            Integer currentUserId = UserContextUtil.getCurrentUserId();
            if (currentUserId == null) return new ArrayList<>();
            return petMapper.selectPetList(currentUserId, id, name, owner);
        }
    }

    // ===== 分页查询：缓存结果 =====
    @Override
    @Cacheable(value = "pets", key = "#userId + '_' + (#id?:'null') + '_' + (#name?:'null') + '_' + (#owner?:'null') + '_' + #pageNum + '_' + #pageSize")
    public PageInfo<ZMYPet> findPetListByUserWithPage(Integer userId, Integer id, String name, String owner,
                                                      Integer pageNum, Integer pageSize) {
        if (pageNum == null || pageNum < 1) pageNum = 1;
        if (pageSize == null || pageSize < 1) pageSize = 10;
        PageHelper.startPage(pageNum, pageSize);

        List<ZMYPet> list = findPetListByUser(userId, id, name, owner);
        return new PageInfo<>(list);
    }
}