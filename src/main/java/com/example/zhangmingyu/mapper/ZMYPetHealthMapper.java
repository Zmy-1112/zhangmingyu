package com.example.zhangmingyu.mapper;

import com.example.zhangmingyu.entity.ZMYPetHealth;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ZMYPetHealthMapper {
    int insertHealth(ZMYPetHealth health);
    List<ZMYPetHealth> listHealthByPetId(@Param("petId") Integer petId);
    ZMYPetHealth selectHealthById(@Param("id") Integer id);
    int updateHealth(ZMYPetHealth health);
    int deleteHealthById(@Param("id") Integer id);
}