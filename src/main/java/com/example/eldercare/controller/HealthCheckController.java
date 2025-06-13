package com.example.eldercare.controller;

import com.example.eldercare.dto.HealthCheckListRequest;
import com.example.eldercare.dto.HealthCheckListItemDTO;
import com.example.eldercare.dto.HealthCheckSubmitRequest;
import com.example.eldercare.dto.HealthCheckSubmitResponse;
import com.example.eldercare.dto.HealthCheckHistoryRequest;
import com.example.eldercare.dto.HealthCheckHistoryItemDTO;
import com.example.eldercare.dto.PageResult;
import com.example.eldercare.dto.Result;
import com.example.eldercare.service.HealthCheckService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/elderly/health-check")
@Tag(name = "健康检测管理", description = "老人健康检测相关的API")
public class HealthCheckController {

    @Autowired
    private HealthCheckService healthCheckService;

    @GetMapping("/list")
    @Operation(summary = "查询健康检测列表", description = "分页查询健康检测记录列表")
    public Result<PageResult<HealthCheckListItemDTO>> list(@Valid @Parameter(description = "查询参数") HealthCheckListRequest request) {
        try {
            log.debug("接收到查询健康检测列表请求: {}", request);
            PageResult<HealthCheckListItemDTO> result = healthCheckService.list(request);
            return Result.success(result, "查询成功");
        } catch (Exception e) {
            log.error("查询健康检测列表失败", e);
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/submit")
    @Operation(summary = "提交健康检测记录", description = "提交新的健康检测记录")
    public Result<HealthCheckSubmitResponse> submit(@RequestBody @Valid @Parameter(description = "健康检测记录参数") HealthCheckSubmitRequest request) {
        try {
            log.debug("接收到提交健康检测记录请求: {}", request);
            HealthCheckSubmitResponse response = healthCheckService.submit(request);
            return Result.success(response, "提交成功");
        } catch (Exception e) {
            log.error("提交健康检测记录失败", e);
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/history")
    @Operation(summary = "查询健康检测历史记录", description = "分页查询老人健康检测历史记录")
    public Result<PageResult<HealthCheckHistoryItemDTO>> history(@Valid @Parameter(description = "查询参数") HealthCheckHistoryRequest request) {
        try {
            log.debug("接收到查询健康检测历史记录请求: {}", request);
            PageResult<HealthCheckHistoryItemDTO> result = healthCheckService.history(request);
            return Result.success(result, "查询成功");
        } catch (Exception e) {
            log.error("查询健康检测历史记录失败", e);
            return Result.error(e.getMessage());
        }
    }
} 