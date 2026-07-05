package com.example.zhangmingyu.entity;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import java.util.Date;

@Data
public class ZMYVaccine {
    private Integer id;
    private Integer petId;
    private String vaccineType;
    private String vaccineName;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date vaccinationDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date nextDueDate;

    private String manufacturer;
    private String batchNo;
    private Integer reminderDays;
    private Date createTime;
    private Date updateTime;
}