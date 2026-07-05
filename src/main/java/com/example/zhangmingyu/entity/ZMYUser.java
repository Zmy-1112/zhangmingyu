package com.example.zhangmingyu.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
public class ZMYUser implements Serializable {
    private static final long serialVersionUID = 1L;
    private Integer id;
    private String username;
    private String password;
    private Date createTime;
    private String role;
}