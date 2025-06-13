package com.example.eldercare.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;

@Data
public class CheckoutHandleRequest {
    @NotNull(message = "处理结果不能为空")
    private Integer status;  // 1-通过，2-驳回
    
    @NotBlank(message = "处理意见不能为空")
    private String handleOpinion;
    
    @NotNull(message = "处理人ID不能为空")
    @Min(value = 1, message = "处理人ID必须大于0")
    private Long operatorId;
} 