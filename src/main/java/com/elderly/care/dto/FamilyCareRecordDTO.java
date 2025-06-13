package com.elderly.care.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class FamilyCareRecordDTO {
    private String taskId;
    private Integer careType;
    private LocalDateTime scheduledTime;
    private Integer status;
    private List<String> requiredActions;
    private String remarks;
} 