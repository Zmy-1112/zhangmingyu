package com.example.zhangmingyu.service.impl;

import com.example.zhangmingyu.entity.ZMYMedicalRecord;
import com.example.zhangmingyu.mapper.ZMYMedicalRecordMapper;
import com.example.zhangmingyu.service.ZMYMedicalRecordService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ZMYMedicalRecordServiceImpl implements ZMYMedicalRecordService {
    @Resource
    private ZMYMedicalRecordMapper recordMapper;

    @Override
    public int addRecord(ZMYMedicalRecord record) {
        return recordMapper.insertRecord(record);
    }

    @Override
    public int deleteRecord(Integer id) {
        return recordMapper.deleteRecord(id);
    }

    @Override
    public int updateRecord(ZMYMedicalRecord record) {
        return recordMapper.updateRecord(record);
    }

    @Override
    public ZMYMedicalRecord getRecordById(Integer id) {
        return recordMapper.selectRecordById(id);
    }

    @Override
    public List<ZMYMedicalRecord> getRecordList(Integer petId) {
        return recordMapper.listRecordByPetId(petId);
    }
}