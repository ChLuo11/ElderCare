package com.example.eldercare.dto;

import lombok.Data;

@Data
public class CareTaskDTO {
    private String taskId;
    private ElderInfo elderInfo;
    private Integer careType;
    private String scheduledTime;
    private Integer status;
    private String[] requiredActions;

    @Data
    public static class ElderInfo {
        private Long id;
        private String name;
        private String room;
        private Integer careLevel;
    }
} 