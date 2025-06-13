package com.example.eldercare.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RoomStatusUpdateRequest {
    @NotNull(message = "Status cannot be null")
    private Integer status;
} 