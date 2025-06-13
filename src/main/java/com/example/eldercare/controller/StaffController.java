package com.example.eldercare.controller;

import com.example.eldercare.dto.Result;
import com.example.eldercare.dto.StaffLoginRequest;
import com.example.eldercare.dto.StaffRegisterRequest;
import com.example.eldercare.dto.StaffUpdateRequest;
import com.example.eldercare.dto.StaffListRequest;
import com.example.eldercare.dto.StaffListItemDTO;
import com.example.eldercare.dto.PageResult;
import com.example.eldercare.service.StaffService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/staff")
@Tag(name = "员工管理接口", description = "员工管理相关接口")
public class StaffController {

    @Autowired
    private StaffService staffService;

    @PostMapping("/register")
    @Operation(summary = "员工注册", description = "注册新员工账号")
    public Result<Void> register(@RequestBody @Valid @Parameter(description = "注册请求参数") StaffRegisterRequest request) {
        try {
            staffService.register(request);
            return Result.success(null, "注册成功");
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/login")
    @Operation(summary = "员工登录", description = "员工登录系统")
    public Result<String> login(@RequestBody @Valid @Parameter(description = "登录请求参数") StaffLoginRequest request) {
        try {
            String token = staffService.login(request);
            return Result.success(token, "登录成功");
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/update")
    @Operation(summary = "更新员工信息", description = "更新员工基本信息")
    public Result<Void> update(@RequestBody @Parameter(description = "更新请求参数") StaffUpdateRequest request) {
        staffService.update(request);
        return Result.success(null);
    }

    @GetMapping("/list")
    @Operation(summary = "查询员工列表", description = "分页查询员工列表")
    public Result<PageResult<StaffListItemDTO>> list(@Parameter(description = "查询参数") StaffListRequest request) {
        try {
            log.debug("接收到护工查询请求: pageNum={}, pageSize={}, realName={}, phone={}, role={}", 
                request.getPageNum(), request.getPageSize(), 
                request.getRealName(), request.getPhone(), request.getRole());
                
            PageResult<StaffListItemDTO> result = staffService.list(request);
            return Result.success(result);
        } catch (Exception e) {
            log.error("查询护工列表失败", e);
            return Result.error(e.getMessage());
        }
    }
} 