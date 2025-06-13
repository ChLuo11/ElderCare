package com.example.eldercare.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ElderlyListItemDTO {
    private Long id;
    private String name;
    private Integer gender;
    private Integer age;
    private Integer roomId;
    private Integer careLevel;
    private Integer status;
    private LocalDateTime createTime;
} 