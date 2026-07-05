package com.example.zhangmingyu.service.impl;

import com.example.zhangmingyu.dto.ReminderDTO;
import com.example.zhangmingyu.entity.ZMYDeworm;
import com.example.zhangmingyu.entity.ZMYMedicalRecord;
import com.example.zhangmingyu.entity.ZMYPet;
import com.example.zhangmingyu.entity.ZMYVaccine;
import com.example.zhangmingyu.mapper.ZMYDewormMapper;
import com.example.zhangmingyu.mapper.ZMYMedicalRecordMapper;
import com.example.zhangmingyu.mapper.ZMYVaccineMapper;
import com.example.zhangmingyu.service.ReminderService;
import com.example.zhangmingyu.service.ZMYPetService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class ReminderServiceImpl implements ReminderService {

    @Resource
    private ZMYPetService petService;
    @Resource
    private ZMYVaccineMapper vaccineMapper;
    @Resource
    private ZMYDewormMapper dewormMapper;
    @Resource
    private ZMYMedicalRecordMapper medicalMapper;

    private boolean withinDays(Date date, int days) {
        if (date == null) return false;
        long diff = date.getTime() - System.currentTimeMillis();
        return diff > 0 && diff <= days * 24L * 3600 * 1000;
    }

    @Override
    public List<ReminderDTO> getReminders(Integer userId) {
        List<ReminderDTO> reminders = new ArrayList<>();
        List<ZMYPet> pets = petService.findPetListByUser(userId, null, null, null);
        for (ZMYPet pet : pets) {
            // 疫苗提醒
            List<ZMYVaccine> vaccines = vaccineMapper.listVaccineByPetId(pet.getId());
            for (ZMYVaccine v : vaccines) {
                int days = v.getReminderDays() == null ? 7 : v.getReminderDays();
                if (withinDays(v.getNextDueDate(), days)) {
                    reminders.add(new ReminderDTO(pet.getName(), "疫苗到期", v.getNextDueDate(),
                            "疫苗：" + v.getVaccineName()));
                }
            }
            // 驱虫提醒
            List<ZMYDeworm> deworms = dewormMapper.listDewormByPetId(pet.getId());
            for (ZMYDeworm d : deworms) {
                if (withinDays(d.getNextDueDate(), 7)) {
                    reminders.add(new ReminderDTO(pet.getName(), "驱虫到期", d.getNextDueDate(),
                            "药品：" + d.getDrugName()));
                }
            }
            // 复诊提醒
            List<ZMYMedicalRecord> records = medicalMapper.listRecordByPetId(pet.getId());
            for (ZMYMedicalRecord r : records) {
                if (withinDays(r.getRevisitDate(), 7)) {
                    reminders.add(new ReminderDTO(pet.getName(), "复诊到期", r.getRevisitDate(),
                            "诊断：" + r.getDiagnosis()));
                }
            }
        }
        return reminders;
    }
}