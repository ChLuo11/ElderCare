package com.example.eldercare.service.impl;

import com.example.eldercare.dto.HealthCheckListRequest;
import com.example.eldercare.dto.HealthCheckSubmitRequest;
import com.example.eldercare.dto.HealthCheckSubmitResponse;
import com.example.eldercare.dto.HealthCheckHistoryRequest;
import com.example.eldercare.dto.PageResult;
import com.example.eldercare.dto.HealthCheckListItemDTO;
import com.example.eldercare.dto.HealthCheckHistoryItemDTO;
import com.example.eldercare.entity.HealthCheck;
import com.example.eldercare.entity.Elderly;
import com.example.eldercare.mapper.HealthCheckMapper;
import com.example.eldercare.mapper.ElderlyMapper;
import com.example.eldercare.service.HealthCheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Slf4j
@Service
public class HealthCheckServiceImpl implements HealthCheckService {

    @Autowired
    private HealthCheckMapper healthCheckMapper;
    
    @Autowired
    private ElderlyMapper elderlyMapper;

    @Override
    public PageResult<HealthCheckListItemDTO> list(HealthCheckListRequest request) {
        try {
            // 设置分页
            PageHelper.startPage(request.getPageNum(), request.getPageSize());
            
            // 执行查询
            Page<HealthCheckListItemDTO> page = healthCheckMapper.findByCondition(request);
            
            // 返回结果
            return PageResult.of(page.getTotal(), page.getResult());
        } catch (Exception e) {
            log.error("查询健康检测列表失败", e);
            throw new RuntimeException("查询健康检测列表失败: " + e.getMessage());
        }
    }

    @Override
    public HealthCheckSubmitResponse submit(HealthCheckSubmitRequest request) {
        // 1. 校验老人是否存在
        Elderly elderly = elderlyMapper.findById(request.getElderlyId());
        if (elderly == null) {
            throw new RuntimeException("老人不存在");
        }
        
        // 2. 校验老人是否在住
        if (elderly.getStatus() != 1) {
            throw new RuntimeException("老人已退住，无法提交健康检测记录");
        }
        
        // 3. 校验数据
        validateHealthCheckData(request);
        
        // 4. 生成记录编号
        String recordId = generateRecordId();
        
        // 5. 创建健康检测记录
        HealthCheck healthCheck = new HealthCheck();
        healthCheck.setRecordId(recordId);
        healthCheck.setElderlyId(request.getElderlyId());
        healthCheck.setCheckTime(LocalDateTime.parse(request.getCheckTime(), 
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        healthCheck.setBloodPressure(request.getBloodPressure());
        healthCheck.setHeartRate(request.getHeartRate());
        healthCheck.setTemperature(request.getTemperature());
        healthCheck.setBloodSugar(request.getBloodSugar());
        healthCheck.setOxygenSaturation(request.getOxygenSaturation());
        healthCheck.setStatus(request.getStatus());
        healthCheck.setRemarks(request.getRemarks());
        healthCheck.setOperatorId(request.getOperatorId());
        healthCheck.setCreateTime(LocalDateTime.now());
        healthCheck.setUpdateTime(LocalDateTime.now());
        
        // 6. 保存记录
        healthCheckMapper.insert(healthCheck);
        
        // 7. 返回记录编号
        HealthCheckSubmitResponse response = new HealthCheckSubmitResponse();
        response.setRecordId(recordId);
        return response;
    }
    
    private void validateHealthCheckData(HealthCheckSubmitRequest request) {
        // 血压格式校验
        if (request.getBloodPressure() == null || 
            !request.getBloodPressure().matches("^\\d{2,3}/\\d{2,3}$")) {
            throw new RuntimeException("血压格式必须为:收缩压/舒张压,如120/80");
        }
        
        // 心率范围校验
        if (request.getHeartRate() == null || 
            request.getHeartRate() < 40 || request.getHeartRate() > 200) {
            throw new RuntimeException("心率必须在40-200次/分之间");
        }
        
        // 体温范围校验
        if (request.getTemperature() == null || 
            request.getTemperature() < 35 || request.getTemperature() > 42) {
            throw new RuntimeException("体温必须在35-42℃之间");
        }
        
        // 血糖范围校验
        if (request.getBloodSugar() == null || 
            request.getBloodSugar() < 2.8 || request.getBloodSugar() > 30) {
            throw new RuntimeException("血糖必须在2.8-30mmol/L之间");
        }
        
        // 血氧范围校验
        if (request.getOxygenSaturation() == null || 
            request.getOxygenSaturation() < 80 || request.getOxygenSaturation() > 100) {
            throw new RuntimeException("血氧必须在80-100%之间");
        }
    }
    
    private String generateRecordId() {
        LocalDateTime now = LocalDateTime.now();
        String datePrefix = "HC" + now.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        
        // 获取当天最大序号
        Integer maxSeq = healthCheckMapper.findMaxSeqByDate(datePrefix);
        int nextSeq = (maxSeq == null ? 0 : maxSeq) + 1;
        
        // 格式化为3位数字
        String sequence = String.format("%03d", nextSeq);
        return datePrefix + sequence;
    }

    @Override
    public PageResult<HealthCheckHistoryItemDTO> history(HealthCheckHistoryRequest request) {
        // 设置分页
        PageHelper.startPage(request.getPageNum(), request.getPageSize());
        
        // 查询总数
        long total = healthCheckMapper.countHistoryByCondition(request);
        
        // 查询列表
        List<HealthCheckHistoryItemDTO> list = healthCheckMapper.findHistoryByCondition(request);
        
        // 返回分页结果
        return new PageResult<>(total, list);
    }

    @Override
    public void resetAllStatus() {
        try {
            healthCheckMapper.resetAllStatus();
            log.info("已重置所有老人的健康检测状态");
        } catch (Exception e) {
            log.error("重置健康检测状态失败", e);
            throw new RuntimeException("重置健康检测状态失败: " + e.getMessage());
        }
    }
} 