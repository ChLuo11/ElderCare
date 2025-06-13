package com.example.eldercare.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("daily_record")
public class DailyRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long elderlyId;
    private LocalDate recordDate;
    private Integer recordType;
    private Long operatorId;
    private String operatorName;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
} 