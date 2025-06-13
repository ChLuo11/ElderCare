package com.example.eldercare.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.eldercare.entity.DailyRecord;

import java.time.LocalDate;
import java.util.List;

public interface DailyRecordService extends IService<DailyRecord> {
    List<DailyRecord> getDailyRecordsByElderlyId(Long elderlyId);
    List<DailyRecord> getDailyRecordsByDate(LocalDate date);
    DailyRecord createDailyRecord(DailyRecord dailyRecord);
    void updateDailyRecordStatus(Long id, Integer status);
} 