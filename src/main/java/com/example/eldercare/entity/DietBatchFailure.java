package com.example.eldercare.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DietBatchFailure {
    private Long id;
    private String batchId;
    private Long elderlyId;
    private String errorCode;
    private String errorMessage;
    private LocalDateTime createTime;
} 