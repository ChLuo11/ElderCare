package com.example.eldercare.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Elderly {
    private Long id;
    private String name;
    private Integer gender;  // 0-女，1-男
    private Integer age;
    private String idCard;
    private String phone;
    private String emergencyContact;
    private String emergencyPhone;
    private String healthStatus;
    private Integer roomId;
    private Integer careLevel;  // 1-轻度，2-中度，3-重度
    private Integer status;     // 0-已退住，1-在住
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
} 