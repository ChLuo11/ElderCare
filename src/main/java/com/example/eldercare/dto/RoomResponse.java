package com.example.eldercare.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class RoomResponse {
    private Long id;
    private String roomNumber;
    private Integer floorNumber;
    private Integer roomType;
    private Integer maxCapacity;
    private Integer monthlyPrice;
    private String facilities;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
} 