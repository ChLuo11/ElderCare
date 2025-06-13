package com.example.eldercare.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CheckoutDetailDTO {
    private String applyId;
    private ElderlyInfo elderlyInfo;
    private Integer type;
    private LocalDateTime checkoutTime;
    private String reason;
    private String remarks;
    private Integer status;
    private LocalDateTime createTime;
    private HandleResult handleResult;

    @Data
    public static class ElderlyInfo {
        private Long id;
        private String name;
        private String roomId;
        private String emergencyContact;
        private String emergencyPhone;
    }

    @Data
    public static class HandleResult {
        private LocalDateTime handleTime;
        private String handleOpinion;
        private Long operatorId;
        private String operatorName;
    }
} 