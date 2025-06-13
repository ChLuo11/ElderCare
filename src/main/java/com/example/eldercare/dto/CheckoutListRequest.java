package com.example.eldercare.dto;

import lombok.Data;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@Data
public class CheckoutListRequest {
    @NotNull(message = "页码不能为空")
    @Min(value = 1, message = "页码必须大于0")
    private Integer pageNum;

    @NotNull(message = "每页条数不能为空")
    @Min(value = 1, message = "每页条数必须大于0")
    private Integer pageSize;
    
    private String name;
    private String roomId;
    private Integer status;
    private Integer type;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startTime;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endTime;
} 