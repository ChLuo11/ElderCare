package com.example.eldercare.service;

import com.example.eldercare.dto.HealthCheckListRequest;
import com.example.eldercare.dto.HealthCheckSubmitRequest;
import com.example.eldercare.dto.HealthCheckSubmitResponse;
import com.example.eldercare.dto.HealthCheckHistoryRequest;
import com.example.eldercare.dto.PageResult;
import com.example.eldercare.dto.HealthCheckListItemDTO;
import com.example.eldercare.dto.HealthCheckHistoryItemDTO;

public interface HealthCheckService {
    /**
     * 获取今日健康检测列表
     * @param request 查询条件
     * @return 分页结果
     */
    PageResult<HealthCheckListItemDTO> list(HealthCheckListRequest request);
    
    /**
     * 提交健康检测记录
     * @param request 健康检测记录
     * @return 记录ID
     */
    HealthCheckSubmitResponse submit(HealthCheckSubmitRequest request);
    
    /**
     * 获取健康检测历史记录
     * @param request 查询条件
     * @return 分页结果
     */
    PageResult<HealthCheckHistoryItemDTO> history(HealthCheckHistoryRequest request);
    
    /**
     * 重置所有老人的健康检测状态
     * 每日00:00自动调用
     */
    void resetAllStatus();
} 