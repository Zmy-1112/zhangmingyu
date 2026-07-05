package com.example.zhangmingyu.controller;

import com.example.zhangmingyu.entity.ZMYMedicalRecord;
import com.example.zhangmingyu.entity.ZMYPet;
import com.example.zhangmingyu.entity.ZMYUser;
import com.example.zhangmingyu.service.ZMYPetService;
import com.example.zhangmingyu.service.ZMYMedicalRecordService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Controller
@RequestMapping("/medical")
public class ZMYMedicalRecordController {

    @Resource
    private ZMYMedicalRecordService recordService;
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
        model.addAttribute("recordList", recordService.getRecordList(petId));
        model.addAttribute("petId", petId);
        return "medicalList";
    }

    @GetMapping("/toAdd/{petId}")
    public String toAdd(@PathVariable Integer petId, HttpSession session, Model model) {
        if (!isPetOwner(petId, session)) return "redirect:/";
        model.addAttribute("petId", petId);
        return "medicalAdd";
    }

    @PostMapping("/add")
    public String add(ZMYMedicalRecord record, @RequestParam(required = false) MultipartFile file) throws IOException {
        if (file != null && !file.isEmpty()) {
            String uploadDir = System.getProperty("user.dir") + "/uploads/pet/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();
            String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
            file.transferTo(new File(uploadDir + filename));
            record.setAttachmentPath("/uploads/pet/" + filename);
        }
        recordService.addRecord(record);
        return "redirect:/medical/list/" + record.getPetId();
    }

    @GetMapping("/toEdit/{id}")
    public String toEdit(@PathVariable Integer id, HttpSession session, Model model) {
        ZMYMedicalRecord record = recordService.getRecordById(id);
        if (record == null || !isPetOwner(record.getPetId(), session)) return "redirect:/";
        model.addAttribute("record", record);
        return "medicalEdit";
    }

    @PostMapping("/edit")
    public String edit(ZMYMedicalRecord record, @RequestParam(required = false) MultipartFile file) throws IOException {
        if (file != null && !file.isEmpty()) {
            String uploadDir = System.getProperty("user.dir") + "/uploads/pet/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();
            String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
            file.transferTo(new File(uploadDir + filename));
            record.setAttachmentPath("/uploads/pet/" + filename);
        }
        recordService.updateRecord(record);
        return "redirect:/medical/list/" + record.getPetId();
    }

    @PostMapping("/delete")
    public String delete(@RequestParam Integer id, @RequestParam Integer petId, HttpSession session) {
        if (!isPetOwner(petId, session)) return "redirect:/";
        recordService.deleteRecord(id);
        return "redirect:/medical/list/" + petId;
    }
}