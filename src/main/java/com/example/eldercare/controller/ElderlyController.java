package com.example.eldercare.controller;

import com.example.eldercare.dto.ElderlyRegisterRequest;
import com.example.eldercare.dto.Result;
import com.example.eldercare.dto.ElderlyListRequest;
import com.example.eldercare.dto.PageResult;
import com.example.eldercare.dto.ElderlyListItemDTO;
import com.example.eldercare.dto.ElderlyDetailDTO;
import com.example.eldercare.service.ElderlyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/elderly")
@Tag(name = "老人管理", description = "老人相关的API")
public class ElderlyController {

    @Autowired
    private ElderlyService elderlyService;

    @PostMapping("/register")
    @Operation(summary = "老人注册", description = "注册新老人信息")
    public Result<Void> register(@RequestBody @Parameter(description = "注册请求参数") ElderlyRegisterRequest request) {
        try {
            elderlyService.register(request);
            return Result.success(null);
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/list")
    @Operation(summary = "查询老人列表", description = "分页查询老人列表，支持按护理等级和状态筛选")
    public Result<PageResult<ElderlyListItemDTO>> list(@Parameter(description = "查询参数") ElderlyListRequest request) {
        try {
            log.debug("接收到查询请求: pageNum={}, pageSize={}, careLevel={}, status={}", 
                request.getPageNum(), request.getPageSize(), 
                request.getCareLevel(), request.getStatus());
                
            PageResult<ElderlyListItemDTO> result = elderlyService.list(request);
            return Result.success(result);
        } catch (Exception e) {
            log.error("查询老人列表失败", e);
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/detail")
    @Operation(summary = "查询老人详情", description = "根据ID查询老人详细信息")
    public Result<ElderlyDetailDTO> getDetail(@Parameter(description = "老人ID", example = "1") @RequestParam Long id) {
        try {
            log.debug("接收到查询老人详情请求: id={}", id);
            ElderlyDetailDTO detail = elderlyService.getDetail(id);
            return Result.success(detail);
        } catch (Exception e) {
            log.error("查询老人详情失败", e);
            return Result.error(e.getMessage());
        }
    }
} 