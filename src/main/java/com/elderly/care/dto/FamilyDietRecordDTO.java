package com.elderly.care.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class FamilyDietRecordDTO {
    private Long id;
    private Integer mealType;
    private LocalDateTime mealTime;
    private List<String> foodItems;
    private Integer appetite;
    private String remarks;
} 