package com.example.eldercare.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalTime;
import java.time.LocalDateTime;

@Data
@TableName("diet_record")
public class DietRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long dailyRecordId;
    private Long elderlyId;
    private Long templateId;
    private Integer isBatchRecord;
    private String batchGroupId;
    private Integer mealType;
    private LocalTime mealTime;
    private String foodItems;
    private Integer appetite;
    private String remarks;
    private Long operatorId;
    private String operatorName;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
} 