package com.example.zhangmingyu.entity;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import java.util.Date;

@Data
public class ZMYDeworm {
    private Integer id;
    private Integer petId;
    private String drugName;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dewormDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date nextDueDate;

    private String dosage;
    private String method;
    private Date createTime;
    private Date updateTime;
}