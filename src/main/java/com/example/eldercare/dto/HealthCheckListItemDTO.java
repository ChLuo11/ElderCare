package com.example.eldercare.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class HealthCheckListItemDTO {
    private Long id;
    private String name;
    private String roomId;
    private String roomName;
    private Integer status;  // 0-未检测，1-已检测
    private LocalDateTime checkTime;
    private CheckResult checkResult;
    
    @Data
    public static class CheckResult {
        private String bloodPressure;
        private Integer heartRate;
        private Double temperature;
        private Double bloodSugar;
        private Integer oxygenSaturation;
        private Integer status;  // 0-正常，1-异常
        private String remarks;
    }
} 