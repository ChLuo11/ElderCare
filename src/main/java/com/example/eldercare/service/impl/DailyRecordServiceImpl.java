package com.example.eldercare.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.eldercare.entity.DailyRecord;
import com.example.eldercare.mapper.DailyRecordMapper;
import com.example.eldercare.service.DailyRecordService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DailyRecordServiceImpl extends ServiceImpl<DailyRecordMapper, DailyRecord> implements DailyRecordService {

    @Override
    public List<DailyRecord> getDailyRecordsByElderlyId(Long elderlyId) {
        LambdaQueryWrapper<DailyRecord> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(DailyRecord::getElderlyId, elderlyId);
        return list(queryWrapper);
    }

    @Override
    public List<DailyRecord> getDailyRecordsByDate(LocalDate date) {
        LambdaQueryWrapper<DailyRecord> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(DailyRecord::getRecordDate, date);
        return list(queryWrapper);
    }

    @Override
    public DailyRecord createDailyRecord(DailyRecord dailyRecord) {
        save(dailyRecord);
        return dailyRecord;
    }

    @Override
    public void updateDailyRecordStatus(Long id, Integer status) {
        DailyRecord dailyRecord = new DailyRecord();
        dailyRecord.setId(id);
        dailyRecord.setStatus(status);
        updateById(dailyRecord);
    }
} 