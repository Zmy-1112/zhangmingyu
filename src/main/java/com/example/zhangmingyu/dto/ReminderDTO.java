package com.example.zhangmingyu.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

@Data
@AllArgsConstructor
public class ReminderDTO {
    private String petName;
    private String type;
    private Date dueDate;
    private String detail;
}