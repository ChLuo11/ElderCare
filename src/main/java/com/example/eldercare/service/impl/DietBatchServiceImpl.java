package com.example.eldercare.service.impl;

import com.example.eldercare.dto.BatchResult;
import com.example.eldercare.dto.DietBatchRequest;
import com.example.eldercare.entity.DietBatchFailure;
import com.example.eldercare.entity.DietBatchOperation;
import com.example.eldercare.entity.DietRecord;
import com.example.eldercare.entity.DietTemplate;
import com.example.eldercare.mapper.DietBatchFailureMapper;
import com.example.eldercare.mapper.DietBatchOperationMapper;
import com.example.eldercare.mapper.DietRecordMapper;
import com.example.eldercare.mapper.DietTemplateMapper;
import com.example.eldercare.service.DietBatchService;
import com.example.eldercare.service.DietRecordService;
import com.example.eldercare.service.DietTemplateService;
import com.example.eldercare.util.IdGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class DietBatchServiceImpl implements DietBatchService {

    @Autowired
    private DietRecordService dietRecordService;
    
    @Autowired
    private DietTemplateService dietTemplateService;
    
    @Autowired
    private DietBatchOperationMapper batchOperationMapper;
    
    @Autowired
    private DietBatchFailureMapper batchFailureMapper;
    
    @Autowired
    private DietRecordMapper dietRecordMapper;
    
    @Autowired
    private DietTemplateMapper dietTemplateMapper;
    
    @Override
    @Transactional
    public BatchResult batchCreate(DietBatchRequest request) {
        String batchId = IdGenerator.generateBatchId();
        
        // 创建批量操作记录
        DietBatchOperation operation = new DietBatchOperation();
        operation.setBatchId(batchId);
        operation.setOperationType(1);
        operation.setDailyRecordId(request.getDailyRecordId());
        operation.setElderlyId(request.getElderlyId());
        operation.setTotalCount(request.getRecords().size());
        operation.setSuccessCount(0);
        operation.setFailedCount(0);
        operation.setOperatorId(1L); // TODO: 从当前登录用户获取
        operation.setOperatorName("admin"); // TODO: 从当前登录用户获取
        operation.setCreateTime(LocalDateTime.now());
        operation.setUpdateTime(LocalDateTime.now());
        batchOperationMapper.insert(operation);
        
        // 执行批量创建
        List<BatchResult.FailedDetail> failedDetails = new ArrayList<>();
        int successCount = 0;
        
        for (DietBatchRequest.SpecialRecord record : request.getRecords()) {
            try {
                DietRecord dietRecord = new DietRecord();
                dietRecord.setDailyRecordId(request.getDailyRecordId());
                dietRecord.setElderlyId(request.getElderlyId());
                dietRecord.setTemplateId(record.getTemplateId());
                dietRecord.setMealType(record.getMealType());
                dietRecord.setRemarks(record.getRemarks());
                dietRecord.setCreateTime(LocalDateTime.now());
                dietRecord.setUpdateTime(LocalDateTime.now());
                
                dietRecordMapper.insert(dietRecord);
                successCount++;
            } catch (Exception e) {
                // 记录失败信息
                DietBatchFailure failure = new DietBatchFailure();
                failure.setBatchId(batchId);
                failure.setElderlyId(request.getElderlyId());
                failure.setErrorCode("CREATE_FAILED");
                failure.setErrorMessage(e.getMessage());
                failure.setCreateTime(LocalDateTime.now());
                batchFailureMapper.insert(failure);
                
                BatchResult.FailedDetail detail = new BatchResult.FailedDetail();
                detail.setElderId(request.getElderlyId());
                detail.setErrorCode("CREATE_FAILED");
                detail.setErrorMessage(e.getMessage());
                failedDetails.add(detail);
            }
        }
        
        // 更新批量操作记录
        operation.setSuccessCount(successCount);
        operation.setFailedCount(failedDetails.size());
        operation.setUpdateTime(LocalDateTime.now());
        batchOperationMapper.update(operation);
        
        // 返回结果
        BatchResult result = new BatchResult();
        result.setTotal(request.getRecords().size());
        result.setSuccess(successCount);
        result.setFailed(failedDetails.size());
        result.setFailedDetails(failedDetails);
        return result;
    }
    
    @Override
    @Transactional
    public BatchResult batchUpdate(DietBatchRequest request) {
        // 实现批量更新逻辑
        return null;
    }
    
    @Override
    @Transactional
    public BatchResult batchDelete(DietBatchRequest request) {
        // 实现批量删除逻辑
        return null;
    }
} 