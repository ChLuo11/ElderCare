package com.example.eldercare.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class HealthCheck {
    
    /**
     * 记录ID
     */
    private String recordId;
    
    /**
     * 老人ID
     */
    private Long elderlyId;
    
    /**
     * 检测时间
     */
    private LocalDateTime checkTime;
    
    /**
     * 血压
     */
    private String bloodPressure;
    
    /**
     * 心率
     */
    private Integer heartRate;
    
    /**
     * 体温
     */
    private Double temperature;
    
    /**
     * 血糖
     */
    private Double bloodSugar;
    
    /**
     * 血氧
     */
    private Integer oxygenSaturation;
    
    /**
     * 状态（0：正常，1：异常）
     */
    private Integer status;
    
    /**
     * 备注
     */
    private String remarks;
    
    /**
     * 操作人ID
     */
    private Long operatorId;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
} 