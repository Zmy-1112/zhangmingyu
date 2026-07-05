package com.example.zhangmingyu.mapper;

import com.example.zhangmingyu.entity.ZMYMedicalRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ZMYMedicalRecordMapper {
    int insertRecord(ZMYMedicalRecord record);
    int deleteRecord(@Param("id") Integer id);
    int updateRecord(ZMYMedicalRecord record);
    ZMYMedicalRecord selectRecordById(@Param("id") Integer id);
    List<ZMYMedicalRecord> listRecordByPetId(@Param("petId") Integer petId);
}