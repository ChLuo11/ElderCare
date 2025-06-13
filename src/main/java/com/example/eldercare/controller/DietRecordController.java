package com.example.eldercare.controller;

import com.example.eldercare.service.DietRecordService;
import com.example.eldercare.entity.DietRecord;
import com.example.eldercare.dto.PageResult;
import com.example.eldercare.dto.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/diet-records")
@Tag(name = "饮食记录管理")
public class DietRecordController {

    private static final Logger log = LoggerFactory.getLogger(DietRecordController.class);

    private final DietRecordService dietRecordService;

    public DietRecordController(DietRecordService dietRecordService) {
        this.dietRecordService = dietRecordService;
    }

    @GetMapping("/list")
    @Operation(summary = "查询所有饮食记录", description = "分页查询所有老人的饮食记录")
    public Result<PageResult<DietRecord>> listAll(
            @Parameter(description = "页码，从1开始", example = "1") 
            @RequestParam(defaultValue = "1") Integer pageNum,
            
            @Parameter(description = "每页记录数", example = "10") 
            @RequestParam(defaultValue = "10") Integer pageSize) {
        
        try {
            log.debug("获取饮食记录列表: pageNum={}, pageSize={}", pageNum, pageSize);
            PageResult<DietRecord> result = dietRecordService.listAll(pageNum, pageSize);
            return Result.success(result, "查询成功");
        } catch (Exception e) {
            log.error("获取饮食记录列表失败", e);
            return Result.error(e.getMessage());
        }
    }
} 