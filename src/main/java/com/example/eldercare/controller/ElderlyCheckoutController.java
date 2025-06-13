package com.example.eldercare.controller;

import com.example.eldercare.dto.*;
import com.example.eldercare.service.ElderlyCheckoutService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/elderly/checkout")
@Tag(name = "老人退住管理", description = "老人退住相关的API")
public class ElderlyCheckoutController {

    @Autowired
    private ElderlyCheckoutService checkoutService;

    @PostMapping("/apply")
    @Operation(summary = "提交退住申请", description = "提交老人退住申请")
    public Result<CheckoutApplyResponse> apply(@RequestBody @Valid @Parameter(description = "退住申请参数") CheckoutApplyRequest request) {
        try {
            log.debug("接收到退住申请: {}", request);
            CheckoutApplyResponse response = checkoutService.apply(request);
            return Result.success(response, "申请提交成功");
        } catch (Exception e) {
            log.error("提交退住申请失败", e);
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/list")
    @Operation(summary = "查询退住申请列表", description = "分页查询退住申请列表")
    public Result<PageResult<CheckoutListItemDTO>> list(@Valid @Parameter(description = "查询参数") CheckoutListRequest request) {
        try {
            log.debug("接收到查询退住申请列表请求: {}", request);
            PageResult<CheckoutListItemDTO> result = checkoutService.list(request);
            return Result.success(result, "查询成功");
        } catch (Exception e) {
            log.error("查询退住申请列表失败", e);
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/{applyId}/handle")
    @Operation(summary = "处理退住申请", description = "处理老人退住申请")
    public Result<Void> handle(
            @Parameter(description = "申请ID", example = "CO202404280001") @PathVariable String applyId, 
            @RequestBody @Valid @Parameter(description = "处理参数") CheckoutHandleRequest request) {
        try {
            log.debug("接收到处理退住申请请求: applyId={}, request={}", applyId, request);
            checkoutService.handle(applyId, request);
            return Result.success(null, "处理成功");
        } catch (Exception e) {
            log.error("处理退住申请失败", e);
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/{applyId}")
    @Operation(summary = "查询退住申请详情", description = "根据ID查询退住申请详细信息")
    public Result<CheckoutDetailDTO> getDetail(
            @Parameter(description = "申请ID", example = "CO202404280001") @PathVariable String applyId) {
        try {
            log.debug("接收到查询退住申请详情请求: applyId={}", applyId);
            CheckoutDetailDTO detail = checkoutService.getDetail(applyId);
            return Result.success(detail, "查询成功");
        } catch (Exception e) {
            log.error("查询退住申请详情失败", e);
            return Result.error(e.getMessage());
        }
    }
} 