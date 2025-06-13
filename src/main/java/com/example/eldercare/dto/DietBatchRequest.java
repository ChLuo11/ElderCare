package com.example.eldercare.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class DietBatchRequest {
    @NotNull(message = "dailyRecordId不能为空")
    private Long dailyRecordId;

    @NotNull(message = "elderlyId不能为空")
    private Long elderlyId;

    @NotEmpty(message = "饮食记录列表不能为空")
    private List<SpecialRecord> records;

    @Data
    public static class SpecialRecord {
        @NotNull(message = "templateId不能为空")
        private Long templateId;

        @NotNull(message = "mealType不能为空")
        private Integer mealType;

        private String remarks;
    }
} 