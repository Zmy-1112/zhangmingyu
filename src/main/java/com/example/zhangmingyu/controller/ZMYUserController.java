package com.example.zhangmingyu.controller;

import com.example.zhangmingyu.entity.ZMYUser;
import com.example.zhangmingyu.service.ZMYUserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ZMYUserController {

    @Resource
    private ZMYUserService userService;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/doLogin")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session,
                          Model model) {
        ZMYUser user = userService.login(username, password);
        if (user != null) {
            System.out.println("登录成功：" + username + "，角色：" + user.getRole());
            session.setAttribute("loginUser", user);
            return "redirect:/";
        } else {
            model.addAttribute("errMsg", "用户名或密码错误");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/toRegister")
    public String toRegister() {
        return "register";
    }

    @PostMapping("/doRegister")
    public String doRegister(@RequestParam String username,
                             @RequestParam String password,
                             Model model) {
        if (userService.selectByUsername(username) != null) {
            model.addAttribute("errMsg", "用户名已存在");
            return "register";
        }
        userService.register(username, password);
        return "redirect:/login";
    }
}