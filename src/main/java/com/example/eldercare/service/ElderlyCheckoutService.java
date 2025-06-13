package com.example.eldercare.service;

import com.example.eldercare.dto.CheckoutApplyRequest;
import com.example.eldercare.dto.CheckoutApplyResponse;
import com.example.eldercare.dto.CheckoutListRequest;
import com.example.eldercare.dto.CheckoutListItemDTO;
import com.example.eldercare.dto.PageResult;
import com.example.eldercare.dto.CheckoutHandleRequest;
import com.example.eldercare.dto.CheckoutDetailDTO;

public interface ElderlyCheckoutService {
    CheckoutApplyResponse apply(CheckoutApplyRequest request);
    PageResult<CheckoutListItemDTO> list(CheckoutListRequest request);
    void handle(String applyId, CheckoutHandleRequest request);
    CheckoutDetailDTO getDetail(String applyId);
} 