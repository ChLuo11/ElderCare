package com.example.eldercare.service;

import com.example.eldercare.dto.FamilyLoginRequest;
import com.example.eldercare.dto.FamilyRegisterRequest;

public interface FamilyService {
    /**
     * 家属注册
     * @param request 注册请求
     */
    void register(FamilyRegisterRequest request);

    String login(FamilyLoginRequest request);
} 