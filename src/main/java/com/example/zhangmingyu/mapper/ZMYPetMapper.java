package com.example.zhangmingyu.mapper;

import com.example.zhangmingyu.entity.ZMYPet;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ZMYPetMapper {
    int insertPet(ZMYPet pet);
    int deletePet(@Param("id") Integer id);
    int updatePet(ZMYPet pet);
    ZMYPet selectPetById(@Param("id") Integer id);

    // 普通用户：根据 userId + 可选 id, name, owner 查询
    List<ZMYPet> selectPetList(@Param("userId") Integer userId,
                               @Param("id") Integer id,
                               @Param("name") String name,
                               @Param("owner") String owner);

    // 管理员：查询所有宠物（可选 id, name, owner）
    List<ZMYPet> selectAllPetList(@Param("id") Integer id,
                                  @Param("name") String name,
                                  @Param("owner") String owner);
}