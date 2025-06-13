package com.example.eldercare.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RoomUpdateRequest {
    @NotBlank(message = "房间号不能为空")
    private String roomNumber;
    
    @NotNull(message = "楼层不能为空")
    private Integer floor;
    
    @NotBlank(message = "房间类型不能为空")
    private String type;
    
    @NotNull(message = "床位数不能为空")
    private Integer bedCount;
    
    private String building;
    private String notes;
} 