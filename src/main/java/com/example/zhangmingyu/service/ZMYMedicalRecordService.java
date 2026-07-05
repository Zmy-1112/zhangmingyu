package com.example.zhangmingyu.service;

import com.example.zhangmingyu.entity.ZMYMedicalRecord;
import java.util.List;

public interface ZMYMedicalRecordService {
    int addRecord(ZMYMedicalRecord record);
    int deleteRecord(Integer id);
    int updateRecord(ZMYMedicalRecord record);
    ZMYMedicalRecord getRecordById(Integer id);
    List<ZMYMedicalRecord> getRecordList(Integer petId);
}