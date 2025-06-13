package com.elderly.care.dto;

import lombok.Data;

@Data
public class FamilyElderlyDetailDTO {
    private Long id;
    private String name;
    private Integer gender;
    private Integer age;
    private String idCard;
    private String phone;
    private String emergencyContact;
    private String emergencyPhone;
    private String healthStatus;
    private Long roomId;
    private Integer careLevel;
    private Integer status;
} 