package com.example.eldercare.service;

import com.example.eldercare.dto.ElderlyRegisterRequest;
import com.example.eldercare.dto.ElderlyListRequest;
import com.example.eldercare.dto.PageResult;
import com.example.eldercare.dto.ElderlyListItemDTO;
import com.example.eldercare.dto.ElderlyDetailDTO;

public interface ElderlyService {
    void register(ElderlyRegisterRequest request);
    PageResult<ElderlyListItemDTO> list(ElderlyListRequest request);
    ElderlyDetailDTO getDetail(Long id);
} 