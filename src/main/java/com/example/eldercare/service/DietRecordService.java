package com.example.eldercare.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.eldercare.dto.PageResult;
import com.example.eldercare.entity.DietRecord;

import java.util.List;

public interface DietRecordService extends IService<DietRecord> {
    List<DietRecord> getDietRecordsByDailyRecordId(Long dailyRecordId);
    DietRecord createDietRecord(DietRecord dietRecord);
    void updateDietRecord(DietRecord dietRecord);
    void deleteDietRecord(Long id);

    PageResult<DietRecord> listAll(Integer pageNum, Integer pageSize);
}