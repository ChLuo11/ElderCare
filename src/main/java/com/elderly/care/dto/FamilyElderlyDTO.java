package com.elderly.care.dto;

import lombok.Data;

@Data
public class FamilyElderlyDTO {
    private Long id;
    private String name;
    private Integer gender;
    private Integer age;
    private Long roomId;
    private Integer careLevel;
    private String healthStatus;
    private String relationship;
} 