package com.example.eldercare.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DietTemplate {
    private Long id;
    private String templateName;
    private Integer mealType;
    private String foodItems;
    private Integer isDefault;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
} 