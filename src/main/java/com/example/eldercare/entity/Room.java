package com.example.eldercare.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Room {
    private Long id;
    private String roomNumber;
    private Integer floorNumber;
    private Integer roomType;  // 1-单人间，2-双人间，3-三人间，4-四人间
    private Integer maxCapacity;
    private Integer currentOccupancy;  // 当前入住人数
    private Integer monthlyPrice;
    private String facilities;
    private Integer status;  // 0-不可用，1-可用，2-已满
    private Integer careLevel;
    private Integer genderRestriction;  // 0-不限，1-女，2-男
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
} 