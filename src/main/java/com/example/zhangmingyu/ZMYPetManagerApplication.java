package com.example.zhangmingyu;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@MapperScan("com.example.zhangmingyu.mapper")
@EnableCaching
public class ZMYPetManagerApplication {
    public static void main(String[] args) {
        SpringApplication.run(ZMYPetManagerApplication.class, args);
    }
}