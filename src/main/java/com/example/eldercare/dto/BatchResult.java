package com.example.eldercare.dto;

import lombok.Data;
import java.util.List;

@Data
public class BatchResult {
    private int total;
    private int success;
    private int failed;
    private List<FailedDetail> failedDetails;
    
    @Data
    public static class FailedDetail {
        private Long elderId;
        private String errorMessage;
        private String errorCode;
    }
} 