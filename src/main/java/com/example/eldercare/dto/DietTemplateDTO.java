package com.example.eldercare.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class DietTemplateDTO {
    private Long id;
    private String templateName;
    private Integer mealType;
    private List<String> foodItems;
    private Integer isDefault;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
} 