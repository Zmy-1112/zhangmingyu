package com.example.zhangmingyu.controller;

import com.example.zhangmingyu.entity.ZMYPet;
import com.example.zhangmingyu.entity.ZMYPetHealth;
import com.example.zhangmingyu.entity.ZMYUser;
import com.example.zhangmingyu.service.ZMYPetHealthService;
import com.example.zhangmingyu.service.ZMYPetService;
import com.example.zhangmingyu.util.UserContextUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class ZMYPetHealthController {

    @Resource
    private ZMYPetHealthService healthService;

    @Resource
    private ZMYPetService petService;

    private Integer getCurrentUserId(HttpSession session) {
        ZMYUser user = (ZMYUser) session.getAttribute("loginUser");
        return user == null ? null : user.getId();
    }

    private boolean isPetOwner(Integer petId, HttpSession session) {
        if (petId == null) return false;
        if (UserContextUtil.isAdmin()) return true;
        ZMYPet pet = petService.findPetById(petId);
        Integer currentUserId = getCurrentUserId(session);
        return pet != null && currentUserId != null && currentUserId.equals(pet.getUserId());
    }

    @GetMapping("/toHealthAdd/{petId}")
    public String toHealthAdd(@PathVariable Integer petId, HttpSession session, Model model) {
        if (!isPetOwner(petId, session)) return "redirect:/";
        model.addAttribute("petId", petId);
        return "healthAdd";
    }

    @PostMapping("/addHealth")
    public String addHealth(ZMYPetHealth health) {
        healthService.addHealth(health);
        return "redirect:/healthList/" + health.getPetId();
    }

    @GetMapping("/healthList/{petId}")
    public String getHealthList(@PathVariable Integer petId, HttpSession session, Model model) {
        if (!isPetOwner(petId, session)) return "redirect:/";
        List<ZMYPetHealth> healthList = healthService.getHealthList(petId);
        model.addAttribute("healthList", healthList == null ? new ArrayList<>() : healthList);
        model.addAttribute("petId", petId);
        return "healthList";
    }

    @GetMapping("/toHealthEdit/{id}")
    public String toHealthEdit(@PathVariable Integer id, HttpSession session, Model model) {
        ZMYPetHealth health = healthService.getHealthById(id);
        if (health == null || !isPetOwner(health.getPetId(), session)) return "redirect:/";
        model.addAttribute("health", health);
        return "healthEdit";
    }

    @PostMapping("/editHealth")
    public String editHealth(ZMYPetHealth health) {
        healthService.updateHealth(health);
        return "redirect:/healthList/" + health.getPetId();
    }

    @PostMapping("/deleteHealth")
    public String deleteHealth(@RequestParam Integer id, @RequestParam Integer petId, HttpSession session) {
        if (!isPetOwner(petId, session)) return "redirect:/";
        healthService.deleteHealth(id);
        return "redirect:/healthList/" + petId;
    }

    // ========== 关键：健康趋势接口（确保 @ResponseBody 存在） ==========
    @GetMapping("/healthTrend/{petId}")
    @ResponseBody
    public Map<String, Object> healthTrend(@PathVariable Integer petId, HttpSession session) {
        if (!isPetOwner(petId, session)) {
            throw new RuntimeException("无权访问");
        }
        List<ZMYPetHealth> list = healthService.getHealthList(petId);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        List<String> dates = list.stream()
                .map(h -> h.getRecordTime() == null ? "" : sdf.format(h.getRecordTime()))
                .collect(Collectors.toList());
        List<Double> weights = list.stream()
                .map(ZMYPetHealth::getWeight)
                .collect(Collectors.toList());
        Map<String, Object> result = new HashMap<>();
        result.put("dates", dates);
        result.put("weights", weights);
        return result;
    }
}