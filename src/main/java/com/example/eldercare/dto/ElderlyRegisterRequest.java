package com.example.eldercare.dto;

import lombok.Data;

@Data
public class ElderlyRegisterRequest {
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
} 