package com.example.eldercare.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.DecimalMax;

@Data
public class HealthCheckSubmitRequest {
    @NotNull(message = "老人ID不能为空")
    private Long elderlyId;
    
    @NotBlank(message = "检测时间不能为空")
    private String checkTime;
    
    @NotBlank(message = "血压不能为空")
    @Pattern(regexp = "^\\d{2,3}/\\d{2,3}$", message = "血压格式必须为'收缩压/舒张压'")
    private String bloodPressure;
    
    @NotNull(message = "心率不能为空")
    @Min(value = 40, message = "心率不能低于40次/分")
    @Max(value = 200, message = "心率不能高于200次/分")
    private Integer heartRate;
    
    @NotNull(message = "体温不能为空")
    @DecimalMin(value = "35.0", message = "体温不能低于35℃")
    @DecimalMax(value = "42.0", message = "体温不能高于42℃")
    private Double temperature;
    
    @NotNull(message = "血糖不能为空")
    @DecimalMin(value = "2.8", message = "血糖不能低于2.8mmol/L")
    @DecimalMax(value = "30.0", message = "血糖不能高于30mmol/L")
    private Double bloodSugar;
    
    @NotNull(message = "血氧不能为空")
    @Min(value = 80, message = "血氧不能低于80%")
    @Max(value = 100, message = "血氧不能高于100%")
    private Integer oxygenSaturation;
    
    @NotNull(message = "状态不能为空")
    private Integer status;  // 0-正常，1-异常
    
    private String remarks;
    
    @NotNull(message = "操作人ID不能为空")
    private Long operatorId;
} 