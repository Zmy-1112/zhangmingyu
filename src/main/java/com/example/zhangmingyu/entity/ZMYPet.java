package com.example.zhangmingyu.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.Date;

/**
 * 宠物实体类
 */
@Data
public class ZMYPet {
    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 宠物名称
     */
    @NotBlank(message = "宠物名称不能为空")
    private String name;

    /**
     * 品种
     */
    @NotBlank(message = "品种不能为空")
    private String variety;

    /**
     * 年龄（单位：岁）
     */
    @NotNull(message = "年龄不能为空")
    private Integer age;

    /**
     * 性别（公/母）
     */
    @NotBlank(message = "性别不能为空")
    private String gender;

    /**
     * 主人姓名
     */
    @NotBlank(message = "主人姓名不能为空")
    private String owner;
    private Integer userId;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间（可选，很多项目会加）
     */
    private Date updateTime;
}