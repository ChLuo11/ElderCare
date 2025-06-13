package com.example.eldercare.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RoomCreateRequest {
    @NotBlank(message = "Room number cannot be empty")
    private String roomNumber;
    
    @NotNull(message = "Floor number cannot be null")
    private Integer floorNumber;
    
    @NotNull(message = "Room type cannot be null")
    @Min(value = 1, message = "Room type must be between 1 and 4")
    private Integer roomType;
    
    @NotNull(message = "Max capacity cannot be null")
    @Min(value = 1, message = "Max capacity must be greater than 0")
    private Integer maxCapacity;
    
    @NotNull(message = "Gender restriction cannot be null")
    @Min(value = 0, message = "Gender restriction must be between 0 and 2")
    private Integer genderRestriction;
    
    @NotNull(message = "Care level cannot be null")
    @Min(value = 1, message = "Care level must be between 1 and 3")
    private Integer careLevel;
    
    @NotNull(message = "Monthly price cannot be null")
    @Min(value = 0, message = "Monthly price must be greater than or equal to 0")
    private Integer monthlyPrice;
    
    private String facilities;
} 