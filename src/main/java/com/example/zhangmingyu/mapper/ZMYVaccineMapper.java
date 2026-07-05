package com.example.zhangmingyu.mapper;

import com.example.zhangmingyu.entity.ZMYVaccine;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ZMYVaccineMapper {
    int insertVaccine(ZMYVaccine vaccine);
    int deleteVaccine(@Param("id") Integer id);
    int updateVaccine(ZMYVaccine vaccine);
    ZMYVaccine selectVaccineById(@Param("id") Integer id);
    List<ZMYVaccine> listVaccineByPetId(@Param("petId") Integer petId);
}