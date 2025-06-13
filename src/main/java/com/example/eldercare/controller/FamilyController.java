package com.example.eldercare.controller;

import com.example.eldercare.dto.FamilyLoginRequest;
import com.example.eldercare.dto.FamilyRegisterRequest;
import com.example.eldercare.dto.Result;
import com.example.eldercare.service.FamilyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/user")
@Tag(name = "家属管理", description = "家属相关的API")
public class FamilyController {

    @Autowired
    private FamilyService familyService;

    @PostMapping("/register")
    @Operation(summary = "家属注册", description = "家属用户注册并关联老人")
    public Result<Void> register(@RequestBody @Parameter(description = "注册请求参数") FamilyRegisterRequest request) {
        try {
            log.debug("接收到家属注册请求: {}", request);
            familyService.register(request);
            return Result.success(null, "注册成功");
        } catch (RuntimeException e) {
            log.error("家属注册失败", e);
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/login")
    @Operation(summary = "家属登录", description = "家属用户登录系统")
    public Result<String> login(@RequestBody @Valid @Parameter(description = "登录请求参数") FamilyLoginRequest request) {
        try {
            log.debug("接收到家属登录请求: {}", request);
            String token = familyService.login(request);
            return Result.success(token, "登录成功");
        } catch (RuntimeException e) {
            log.error("家属登录失败", e);
            return Result.error(e.getMessage());
        }
    }
} 