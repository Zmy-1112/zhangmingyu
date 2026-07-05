package com.example.zhangmingyu.controller;

import com.example.zhangmingyu.entity.ZMYPet;
import com.example.zhangmingyu.entity.ZMYUser;
import com.example.zhangmingyu.service.ReminderService;
import com.example.zhangmingyu.service.ZMYPetService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ZMYPetController {

    @Resource
    private ZMYPetService petService;
    @Resource
    private ReminderService reminderService;   // 新增

    private Integer getCurrentUserId(HttpSession session) {
        ZMYUser user = (ZMYUser) session.getAttribute("loginUser");
        return user == null ? null : user.getId();
    }

    @GetMapping("/")
    public String index(@RequestParam(required = false) Integer id,
                        @RequestParam(required = false) String name,
                        @RequestParam(required = false) String owner,
                        @RequestParam(defaultValue = "1") Integer pageNum,
                        @RequestParam(defaultValue = "10") Integer pageSize,
                        HttpSession session,
                        Model model) {
        Integer userId = getCurrentUserId(session);
        if (userId == null) return "redirect:/login";

        PageInfo<ZMYPet> pageInfo = petService.findPetListByUserWithPage(userId, id, name, owner, pageNum, pageSize);
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("searchId", id);
        model.addAttribute("searchName", name);
        model.addAttribute("searchOwner", owner);

        // 新增：预警提醒
        model.addAttribute("reminders", reminderService.getReminders(userId));

        return "index";
    }

    @GetMapping("/toAddPet")
    public String toAddPet() {
        return "addPet";
    }

    @PostMapping("/addPet")
    public String addPet(ZMYPet pet, HttpSession session) {
        Integer userId = getCurrentUserId(session);
        if (userId == null) return "redirect:/login";
        pet.setUserId(userId);
        petService.addPet(pet);
        return "redirect:/";
    }

    @GetMapping("/toEdit")
    public String toEdit(@RequestParam int id, Model model) {
        ZMYPet pet = petService.findPetById(id);
        model.addAttribute("pet", pet);
        return "edit";
    }

    @PostMapping("/editPet")
    public String editPet(ZMYPet pet) {
        petService.editPet(pet);
        return "redirect:/";
    }

    @PostMapping("/deletePet")
    public String deletePet(@RequestParam int id) {
        petService.delPet(id);
        return "redirect:/";
    }
}