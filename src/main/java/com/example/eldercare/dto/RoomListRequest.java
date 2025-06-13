package com.example.eldercare.dto;

import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class RoomListRequest {
    @Min(value = 1, message = "Page number must be greater than 0")
    private Integer pageNum = 1;
    
    @Min(value = 1, message = "Page size must be greater than 0")
    private Integer pageSize = 10;
    
    private Integer roomType;
    private Integer status;
    private Integer floorNumber;
} 