package com.example.eldercare.service.impl;

import com.example.eldercare.dto.CheckoutApplyRequest;
import com.example.eldercare.dto.CheckoutApplyResponse;
import com.example.eldercare.dto.CheckoutListRequest;
import com.example.eldercare.dto.CheckoutListItemDTO;
import com.example.eldercare.entity.Elderly;
import com.example.eldercare.entity.ElderlyCheckout;
import com.example.eldercare.mapper.ElderlyCheckoutMapper;
import com.example.eldercare.mapper.ElderlyMapper;
import com.example.eldercare.service.ElderlyCheckoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.eldercare.dto.PageResult;
import com.example.eldercare.dto.CheckoutHandleRequest;
import com.example.eldercare.dto.CheckoutDetailDTO;

@Service
public class ElderlyCheckoutServiceImpl implements ElderlyCheckoutService {

    private static final Logger log = LoggerFactory.getLogger(ElderlyCheckoutServiceImpl.class);

    @Autowired
    private ElderlyCheckoutMapper checkoutMapper;
    
    @Autowired
    private ElderlyMapper elderlyMapper;

    @Override
    public CheckoutApplyResponse apply(CheckoutApplyRequest request) {
        // 1. 校验老人是否存在
        Elderly elderly = elderlyMapper.findById(request.getElderlyId());
        if (elderly == null) {
            throw new RuntimeException("老人不存在");
        }
        
        // 2. 校验退住类型
        if (request.getType() < 1 || request.getType() > 3) {
            throw new RuntimeException("无效的退住类型");
        }
        
        // 3. 生成申请编号
        String applyId = generateApplyId();
        
        // 4. 创建退住申请
        ElderlyCheckout checkout = new ElderlyCheckout();
        checkout.setApplyId(applyId);
        checkout.setElderlyId(request.getElderlyId());
        checkout.setCheckoutTime(request.getCheckoutTime());
        checkout.setType(request.getType());
        checkout.setReason(request.getReason());
        checkout.setRemarks(request.getRemarks());
        checkout.setStatus(0); // 待审核
        checkout.setCreateTime(LocalDateTime.now());
        checkout.setUpdateTime(LocalDateTime.now());
        
        // 5. 保存申请
        checkoutMapper.insert(checkout);
        
        // 6. 返回申请编号
        CheckoutApplyResponse response = new CheckoutApplyResponse();
        response.setApplyId(applyId);
        return response;
    }
    
    private String generateApplyId() {
        LocalDateTime now = LocalDateTime.now();
        String datePrefix = "CO" + now.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        
        // 获取当天最大序号
        Integer maxSeq = checkoutMapper.findMaxSeqByDate(datePrefix);
        int nextSeq = (maxSeq == null ? 0 : maxSeq) + 1;
        
        // 格式化为3位数字
        String sequence = String.format("%03d", nextSeq);
        return datePrefix + sequence;
    }

    @Override
    public PageResult<CheckoutListItemDTO> list(CheckoutListRequest request) {
        try {
            // 设置分页
            PageHelper.startPage(request.getPageNum(), request.getPageSize());
            
            // 执行查询
            List<CheckoutListItemDTO> list = checkoutMapper.findByCondition(request);
            Page<CheckoutListItemDTO> page = (Page<CheckoutListItemDTO>) list;
            
            // 返回结果
            return PageResult.of(page.getTotal(), page.getResult());
        } catch (Exception e) {
            log.error("查询退住申请列表失败", e);
            throw new RuntimeException("查询退住申请列表失败: " + e.getMessage());
        }
    }

    @Override
    public void handle(String applyId, CheckoutHandleRequest request) {
        // 1. 查询申请是否存在
        ElderlyCheckout checkout = checkoutMapper.findByApplyId(applyId);
        if (checkout == null) {
            throw new RuntimeException("退住申请不存在");
        }
        
        // 2. 校验申请状态
        if (checkout.getStatus() != 0) {
            throw new RuntimeException("该申请已处理");
        }
        
        // 3. 校验处理结果
        if (request.getStatus() != 1 && request.getStatus() != 2) {
            throw new RuntimeException("无效的处理结果");
        }
        
        // 4. 更新申请状态
        checkout.setStatus(request.getStatus());
        checkout.setHandleOpinion(request.getHandleOpinion());
        checkout.setOperatorId(request.getOperatorId());
        checkout.setHandleTime(LocalDateTime.now());
        checkout.setUpdateTime(LocalDateTime.now());
        
        // 5. 如果通过申请，更新老人状态
        if (request.getStatus() == 1) {
            elderlyMapper.updateStatus(checkout.getElderlyId(), 0); // 0-已退住
        }
        
        // 6. 保存更新
        checkoutMapper.update(checkout);
    }

    @Override
    public CheckoutDetailDTO getDetail(String applyId) {
        // 1. 查询退住申请
        CheckoutDetailDTO detail = checkoutMapper.findDetailByApplyId(applyId);
        if (detail == null) {
            throw new RuntimeException("退住申请不存在");
        }
        
        // 2. 如果已处理，查询处理结果
        if (detail.getStatus() != 0) {
            CheckoutDetailDTO.HandleResult handleResult = checkoutMapper.findHandleResult(applyId);
            detail.setHandleResult(handleResult);
        }
        
        return detail;
    }
} 