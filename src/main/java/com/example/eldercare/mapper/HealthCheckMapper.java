package com.example.eldercare.mapper;

import com.example.eldercare.entity.HealthCheck;
import com.example.eldercare.dto.HealthCheckListRequest;
import com.example.eldercare.dto.HealthCheckHistoryRequest;
import com.example.eldercare.dto.HealthCheckHistoryItemDTO;
import com.example.eldercare.dto.HealthCheckListItemDTO;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface HealthCheckMapper {
    // 查询今日需要健康检测的老人列表
    Long countByCondition(HealthCheckListRequest request);
    Page<HealthCheckListItemDTO> findByCondition(HealthCheckListRequest request);
    
    // 查询健康检测历史记录
    Long countHistoryByCondition(HealthCheckHistoryRequest request);
    List<HealthCheckHistoryItemDTO> findHistoryByCondition(HealthCheckHistoryRequest request);
    
    // 插入健康检测记录
    void insert(HealthCheck healthCheck);
    
    // 根据记录ID查询健康检测记录
    HealthCheck findByRecordId(String recordId);
    
    // 根据老人ID查询今日是否已检测
    HealthCheck findTodayByElderlyId(Long elderlyId);
    
    // 重置所有老人的健康检测状态
    void resetAllStatus();
    
    // 根据日期前缀查询最大序号
    Integer findMaxSeqByDate(String datePrefix);

    HealthCheck findById(Long id);
    List<HealthCheck> findByElderlyId(Long elderlyId);
    void updateStatus(@Param("elderlyId") Long elderlyId, @Param("status") Integer status);
} 