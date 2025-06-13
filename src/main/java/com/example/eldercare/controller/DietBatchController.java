package com.example.eldercare.controller;

import com.example.eldercare.dto.BatchResult;
import com.example.eldercare.dto.DietBatchRequest;
import com.example.eldercare.dto.Result;
import com.example.eldercare.service.DietBatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/diet-records/batch")
public class DietBatchController {

    @Autowired
    private DietBatchService dietBatchService;

    @PostMapping
    public Result<BatchResult> batchCreate(@RequestBody DietBatchRequest request) {
        BatchResult result = dietBatchService.batchCreate(request);
        return Result.success(result);
    }

    @PutMapping
    public Result<BatchResult> batchUpdate(@RequestBody DietBatchRequest request) {
        BatchResult result = dietBatchService.batchUpdate(request);
        return Result.success(result);
    }

    @DeleteMapping
    public Result<BatchResult> batchDelete(@RequestBody DietBatchRequest request) {
        BatchResult result = dietBatchService.batchDelete(request);
        return Result.success(result);
    }
} 