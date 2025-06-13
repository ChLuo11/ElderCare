package com.example.eldercare.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CheckoutListItemDTO {
    private String applyId;
    private String elderlyName;
    private String roomId;
    private Integer type;
    private LocalDateTime checkoutTime;
    private String reason;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime handleTime;
    private String handleOpinion;
    private String operatorName;
} 