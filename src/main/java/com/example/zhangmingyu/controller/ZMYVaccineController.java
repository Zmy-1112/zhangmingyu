package com.example.zhangmingyu.controller;

import com.example.zhangmingyu.entity.ZMYVaccine;
import com.example.zhangmingyu.entity.ZMYPet;
import com.example.zhangmingyu.entity.ZMYUser;
import com.example.zhangmingyu.service.ZMYPetService;
import com.example.zhangmingyu.service.ZMYVaccineService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/vaccine")
public class ZMYVaccineController {

    @Resource
    private ZMYVaccineService vaccineService;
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
        model.addAttribute("vaccineList", vaccineService.getVaccineList(petId));
        model.addAttribute("petId", petId);
        return "vaccineList";
    }

    @GetMapping("/toAdd/{petId}")
    public String toAdd(@PathVariable Integer petId, HttpSession session, Model model) {
        if (!isPetOwner(petId, session)) return "redirect:/";
        model.addAttribute("petId", petId);
        return "vaccineAdd";
    }

    @PostMapping("/add")
    public String add(ZMYVaccine vaccine) {
        vaccineService.addVaccine(vaccine);
        return "redirect:/vaccine/list/" + vaccine.getPetId();
    }

    @GetMapping("/toEdit/{id}")
    public String toEdit(@PathVariable Integer id, HttpSession session, Model model) {
        ZMYVaccine vaccine = vaccineService.getVaccineById(id);
        if (vaccine == null || !isPetOwner(vaccine.getPetId(), session)) return "redirect:/";
        model.addAttribute("vaccine", vaccine);
        return "vaccineEdit";
    }

    @PostMapping("/edit")
    public String edit(ZMYVaccine vaccine) {
        vaccineService.updateVaccine(vaccine);
        return "redirect:/vaccine/list/" + vaccine.getPetId();
    }

    @PostMapping("/delete")
    public String delete(@RequestParam Integer id, @RequestParam Integer petId, HttpSession session) {
        if (!isPetOwner(petId, session)) return "redirect:/";
        vaccineService.deleteVaccine(id);
        return "redirect:/vaccine/list/" + petId;
    }
}