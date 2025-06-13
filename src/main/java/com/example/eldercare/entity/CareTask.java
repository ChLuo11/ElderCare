package com.example.eldercare.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CareTask {
    private String taskId;
    private Long elderlyId;
    private Integer careType;
    private LocalDateTime scheduledTime;
    private Integer status;
    private String requiredActions;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
} 