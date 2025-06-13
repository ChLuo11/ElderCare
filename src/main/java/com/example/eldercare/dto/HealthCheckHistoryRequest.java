package com.example.eldercare.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class HealthCheckHistoryRequest {
    
    @NotNull(message = "页码不能为空")
    private Integer pageNum = 1;
    
    @NotNull(message = "每页条数不能为空")
    private Integer pageSize = 10;
    
    private Long elderlyId;
    
    private String startDate;
    
    private String endDate;
    
    private String status;
} 