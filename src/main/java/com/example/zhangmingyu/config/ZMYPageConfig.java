package com.example.zhangmingyu.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ZMYPageConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new ZMYLoginInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns("/login", "/doLogin", "/toRegister", "/doRegister", "/css/**", "/js/**", "/error", "/uploads/**", "/pet/**");
    }

}