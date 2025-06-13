package com.example.eldercare.controller;

import com.example.eldercare.dto.CareTaskDTO;
import com.example.eldercare.dto.PageResult;
import com.example.eldercare.dto.Result;
import com.example.eldercare.service.CareTaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/nurse")
@Tag(name = "护理管理", description = "护理任务相关的API")
public class NurseController {

    @Autowired
    private CareTaskService careTaskService;

    @GetMapping("/tasks")
    @Operation(summary = "查询护理任务列表", description = "分页查询护理任务列表，支持按状态和护理类型筛选")
    public Result<PageResult<CareTaskDTO>> listTasks(
            @Parameter(description = "页码，从1开始", example = "1") @RequestParam(defaultValue = "1") Integer page,
            @Parameter(description = "每页记录数", example = "10") @RequestParam(defaultValue = "10") Integer size,
            @Parameter(description = "任务状态", example = "1") @RequestParam(required = false) Integer status,
            @Parameter(description = "护理类型", example = "1") @RequestParam(required = false) Integer careType) {
        
        try {
            log.debug("获取护理任务列表: page={}, size={}, status={}, careType={}", 
                page, size, status, careType);

            Map<String, Object> params = new HashMap<>();
            params.put("offset", (page - 1) * size);
            params.put("size", size);
            params.put("status", status);
            params.put("careType", careType);

            PageResult<CareTaskDTO> result = careTaskService.listTasks(params);
            return Result.success(result, "查询成功");
        } catch (Exception e) {
            log.error("获取护理任务列表失败", e);
            return Result.error(e.getMessage());
        }
    }
} 