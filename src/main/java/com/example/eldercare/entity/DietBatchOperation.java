package com.example.eldercare.entity;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class DietBatchOperation {
    private Long id;
    private String batchId;
    private Integer operationType;
    private LocalDate recordDate;
    private Long dailyRecordId;
    private Long elderlyId;
    private Long templateId;
    private Integer totalCount;
    private Integer successCount;
    private Integer failedCount;
    private Long operatorId;
    private String operatorName;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
} 