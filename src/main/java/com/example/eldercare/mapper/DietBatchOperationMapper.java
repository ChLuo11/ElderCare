package com.example.eldercare.mapper;

import com.example.eldercare.entity.DietBatchOperation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface DietBatchOperationMapper {
    void insert(DietBatchOperation operation);
    
    DietBatchOperation getByBatchId(@Param("batchId") String batchId);
    
    void update(DietBatchOperation operation);
} 