package com.example.eldercare.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.eldercare.entity.DietRecord;
import com.example.eldercare.mapper.DietRecordMapper;
import com.example.eldercare.service.DietRecordService;
import com.example.eldercare.dto.PageResult;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DietRecordServiceImpl extends ServiceImpl<DietRecordMapper, DietRecord> implements DietRecordService {

    @Autowired
    private DietRecordMapper dietRecordMapper;

    @Override
    public List<DietRecord> getDietRecordsByDailyRecordId(Long dailyRecordId) {
        return dietRecordMapper.getDietRecordsByDailyRecordId(dailyRecordId);
    }

    @Override
    public DietRecord createDietRecord(DietRecord dietRecord) {
        save(dietRecord);
        return dietRecord;
    }

    @Override
    public void updateDietRecord(DietRecord dietRecord) {
        updateById(dietRecord);
    }

    @Override
    public void deleteDietRecord(Long id) {
        removeById(id);
    }

    @Override
    public PageResult<DietRecord> listAll(Integer pageNum, Integer pageSize) {
        // 使用PageHelper进行分页
        PageHelper.startPage(pageNum, pageSize);
        // 查询所有记录
        List<DietRecord> records = list();
        // 获取分页信息
        Page<DietRecord> page = (Page<DietRecord>) records;
        // 返回分页结果
        return PageResult.of(page.getTotal(), page.getResult());
    }
} 