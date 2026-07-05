package com.example.zhangmingyu.service;

import com.example.zhangmingyu.dto.ReminderDTO;
import java.util.List;

public interface ReminderService {
    List<ReminderDTO> getReminders(Integer userId);
}