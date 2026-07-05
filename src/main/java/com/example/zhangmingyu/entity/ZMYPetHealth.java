package com.example.zhangmingyu.entity;

import lombok.Data;
import java.util.Date;

@Data
public class ZMYPetHealth {
    private Integer id;
    private Integer petId;
    private Double weight;
    private Double temperature;
    private String mentalState;
    private String appetite;
    private String defecation;
    private String skinHair;
    private String healthLevel;
    private String description;
    private Date recordTime;
    private Date createTime;
    private Date updateTime;
}