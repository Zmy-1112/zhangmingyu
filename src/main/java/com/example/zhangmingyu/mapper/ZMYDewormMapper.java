package com.example.zhangmingyu.mapper;

import com.example.zhangmingyu.entity.ZMYDeworm;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ZMYDewormMapper {
    int insertDeworm(ZMYDeworm deworm);
    int deleteDeworm(@Param("id") Integer id);
    int updateDeworm(ZMYDeworm deworm);
    ZMYDeworm selectDewormById(@Param("id") Integer id);
    List<ZMYDeworm> listDewormByPetId(@Param("petId") Integer petId);
}