package com.example.zhangmingyu.util;

import lombok.Data;

@Data
public class ZMYResult {
    private Boolean success;
    private String msg;

    public static ZMYResult ok(String msg){
        ZMYResult r = new ZMYResult();
        r.setSuccess(true);
        r.setMsg(msg);
        return r;
    }

    public static ZMYResult fail(String msg){
        ZMYResult r = new ZMYResult();
        r.setSuccess(false);
        r.setMsg(msg);
        return r;
    }
}