package com.example.zhangmingyu.entity;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import java.util.Date;

@Data
public class ZMYMedicalRecord {
    private Integer id;
    private Integer petId;
    private String symptom;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date onsetDate;

    private String diagnosis;
    private String doctorAdvice;
    private String medicineName;
    private String dosage;
    private String treatmentMethod;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date revisitDate;

    private String attachmentPath;
    private Date createTime;
    private Date updateTime;
}