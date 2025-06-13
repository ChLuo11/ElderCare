package com.example.eldercare.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RoomAddRequest {
    @NotBlank(message = "房间名称不能为空")
    private String name;
    
    @NotNull(message = "楼层不能为空")
    private Integer floor;
    
    @NotNull(message = "容量不能为空")
    private Integer capacity;
    
    private String remarks;
} 