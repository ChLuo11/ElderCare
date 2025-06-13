package com.example.eldercare.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ElderlyCheckout {
    private Long id;
    private String applyId;
    private Long elderlyId;
    private LocalDateTime checkoutTime;
    private Integer type;
    private String reason;
    private String remarks;
    private Integer status;
    private String handleOpinion;
    private Long operatorId;
    private LocalDateTime handleTime;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
} 