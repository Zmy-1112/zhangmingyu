package com.example.zhangmingyu.util;

import com.example.zhangmingyu.entity.ZMYUser;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import jakarta.servlet.http.HttpSession;

public class UserContextUtil {

    public static ZMYUser getCurrentUser() {
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs == null) return null;
        HttpSession session = attrs.getRequest().getSession(false);
        if (session == null) return null;
        return (ZMYUser) session.getAttribute("loginUser");
    }

    public static Integer getCurrentUserId() {
        ZMYUser user = getCurrentUser();
        return user == null ? null : user.getId();
    }

    public static boolean isAdmin() {
        ZMYUser user = getCurrentUser();
        return user != null && "admin".equals(user.getRole());
    }
}