package com.example.zhangmingyu.config;

import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class ZMYGlobalExceptionHandler {

    @ExceptionHandler(BindException.class)
    public String validException(BindException e, RedirectAttributes ra) {
        String msg = e.getFieldError().getDefaultMessage();
        ra.addFlashAttribute("errMsg", msg);
        return "redirect:/login";
    }

    @ExceptionHandler(Exception.class)
    public String allException(Exception e, RedirectAttributes ra) {
        e.printStackTrace();
        ra.addFlashAttribute("errMsg", "系统异常：" + e.getMessage());
        return "redirect:/login";
    }
}