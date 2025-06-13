package com.example.eldercare.mapper;

import com.example.eldercare.entity.ElderlyCheckout;
import com.example.eldercare.dto.CheckoutListRequest;
import com.example.eldercare.dto.CheckoutListItemDTO;
import com.example.eldercare.dto.CheckoutDetailDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ElderlyCheckoutMapper {
    void insert(ElderlyCheckout checkout);
    ElderlyCheckout findByApplyId(String applyId);
    List<CheckoutListItemDTO> findByCondition(CheckoutListRequest request);
    void update(ElderlyCheckout checkout);
    Integer findMaxSeqByDate(@Param("datePrefix") String datePrefix);
    CheckoutDetailDTO findDetailByApplyId(@Param("applyId") String applyId);
    CheckoutDetailDTO.HandleResult findHandleResult(@Param("applyId") String applyId);
} 