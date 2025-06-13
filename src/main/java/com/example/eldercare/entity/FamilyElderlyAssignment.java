package com.example.eldercare.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class FamilyElderlyAssignment {
    private Long id;
    private Long familyId;
    private Long elderlyId;
    private String relationship;
    private Boolean isPrimary;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
} 