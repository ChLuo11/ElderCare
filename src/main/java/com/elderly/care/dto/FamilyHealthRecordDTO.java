package com.elderly.care.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class FamilyHealthRecordDTO {
    private String recordId;
    private LocalDateTime checkTime;
    private String bloodPressure;
    private Integer heartRate;
    private Double temperature;
    private Double bloodSugar;
    private Double oxygenSaturation;
    private Integer status;
    private String remarks;
} 