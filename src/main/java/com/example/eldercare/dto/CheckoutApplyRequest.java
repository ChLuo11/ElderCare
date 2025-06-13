package com.example.eldercare.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Future;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

@Data
public class CheckoutApplyRequest {
    @NotNull(message = "老人ID不能为空")
    private Long elderlyId;
    
    @NotNull(message = "预计退住时间不能为空")
    @Future(message = "预计退住时间必须是将来时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime checkoutTime;
    
    @NotNull(message = "退住类型不能为空")
    private Integer type;
    
    @NotBlank(message = "退住原因不能为空")
    private String reason;
    
    private String remarks;
} 