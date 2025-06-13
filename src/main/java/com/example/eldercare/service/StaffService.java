package com.example.eldercare.service;

import com.example.eldercare.dto.StaffLoginRequest;
import com.example.eldercare.dto.StaffRegisterRequest;
import com.example.eldercare.dto.StaffUpdateRequest;
import com.example.eldercare.dto.StaffListRequest;
import com.example.eldercare.dto.StaffListItemDTO;
import com.example.eldercare.dto.PageResult;

public interface StaffService {
    void register(StaffRegisterRequest request);
    String login(StaffLoginRequest request);
    void update(StaffUpdateRequest request);
    PageResult<StaffListItemDTO> list(StaffListRequest request);
} 