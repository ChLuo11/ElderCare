package com.example.eldercare.dto;

import lombok.Data;

@Data
public class HealthCheckResultDTO {
    private String bloodPressure;
    private Integer heartRate;
    private Double temperature;
    private Double bloodSugar;
    private Integer oxygenSaturation;
    private Integer status;  // 0-正常，1-异常
    private String remarks;
} 