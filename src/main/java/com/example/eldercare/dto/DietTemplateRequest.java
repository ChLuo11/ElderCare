package com.example.eldercare.dto;

import lombok.Data;
import java.util.List;

@Data
public class DietTemplateRequest {
    private String templateName;
    private Integer mealType;
    private List<String> foodItems;
    private Integer isDefault;
} 