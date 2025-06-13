package com.example.eldercare.dto;

import lombok.Data;

@Data
public class StaffUpdateRequest {
    private Long id;
    private String username;
    private String realName;
    private String phone;
    private String role;
} 