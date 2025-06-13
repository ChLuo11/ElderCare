package com.example.eldercare.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class HealthCheckHistoryItemDTO {
    
    private Long id;
    
    private String recordId;
    
    private Long elderlyId;
    
    private String elderlyName;
    
    private String roomId;
    
    private String roomName;
    
    private String status;
    
    private LocalDateTime checkTime;
    
    private String operatorName;
    
    private String bloodPressure;
    
    private String heartRate;
    
    private String temperature;
    
    private String bloodSugar;
    
    private String oxygenSaturation;
    
    private String remarks;
} 