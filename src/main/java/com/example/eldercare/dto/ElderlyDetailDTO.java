package com.example.eldercare.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ElderlyDetailDTO {
    private Long id;
    private String name;
    private Integer gender;
    private Integer age;
    private String idCard;
    private String phone;
    private String emergencyContact;
    private String emergencyPhone;
    private String healthStatus;
    private Integer roomId;
    private Integer careLevel;
    private Integer status;
    private String createTime;
    private String updateTime;
} 