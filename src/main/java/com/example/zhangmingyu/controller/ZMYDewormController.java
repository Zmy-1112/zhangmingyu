package com.example.zhangmingyu.controller;

import com.example.zhangmingyu.entity.ZMYDeworm;
import com.example.zhangmingyu.entity.ZMYPet;
import com.example.zhangmingyu.entity.ZMYUser;
import com.example.zhangmingyu.service.ZMYPetService;
import com.example.zhangmingyu.service.ZMYDewormService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/deworm")
public class ZMYDewormController {

    @Resource
    private ZMYDewormService dewormService;
    @Resource
    private ZMYPetService petService;

    private boolean isPetOwner(Integer petId, HttpSession session) {
        ZMYUser user = (ZMYUser) session.getAttribute("loginUser");
        if (user == null) return false;
        if ("admin".equals(user.getRole())) return true;
        ZMYPet pet = petService.findPetById(petId);
        return pet != null && pet.getUserId().equals(user.getId());
    }

    @GetMapping("/list/{petId}")
    public String list(@PathVariable Integer petId, HttpSession session, Model model) {
        if (!isPetOwner(petId, session)) return "redirect:/";
        model.addAttribute("dewormList", dewormService.getDewormList(petId));
        model.addAttribute("petId", petId);
        return "dewormList";
    }

    @GetMapping("/toAdd/{petId}")
    public String toAdd(@PathVariable Integer petId, HttpSession session, Model model) {
        if (!isPetOwner(petId, session)) return "redirect:/";
        model.addAttribute("petId", petId);
        return "dewormAdd";
    }

    @PostMapping("/add")
    public String add(ZMYDeworm deworm) {
        dewormService.addDeworm(deworm);
        return "redirect:/deworm/list/" + deworm.getPetId();
    }

    @GetMapping("/toEdit/{id}")
    public String toEdit(@PathVariable Integer id, HttpSession session, Model model) {
        ZMYDeworm deworm = dewormService.getDewormById(id);
        if (deworm == null || !isPetOwner(deworm.getPetId(), session)) return "redirect:/";
        model.addAttribute("deworm", deworm);
        return "dewormEdit";
    }

    @PostMapping("/edit")
    public String edit(ZMYDeworm deworm) {
        dewormService.updateDeworm(deworm);
        return "redirect:/deworm/list/" + deworm.getPetId();
    }

    @PostMapping("/delete")
    public String delete(@RequestParam Integer id, @RequestParam Integer petId, HttpSession session) {
        if (!isPetOwner(petId, session)) return "redirect:/";
        dewormService.deleteDeworm(id);
        return "redirect:/deworm/list/" + petId;
    }
}