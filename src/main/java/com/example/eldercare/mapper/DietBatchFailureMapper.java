package com.example.eldercare.mapper;

import com.example.eldercare.entity.DietBatchFailure;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DietBatchFailureMapper {
    void insert(DietBatchFailure failure);
    
    List<DietBatchFailure> getByBatchId(@Param("batchId") String batchId);
} 