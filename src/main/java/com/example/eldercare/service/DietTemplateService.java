package com.example.eldercare.service;

import com.example.eldercare.dto.DietTemplateDTO;
import com.example.eldercare.dto.DietTemplateRequest;
import com.example.eldercare.dto.PageResult;
import java.util.List;

public interface DietTemplateService {
    Long create(DietTemplateRequest request);
    void update(Long id, DietTemplateRequest request);
    void delete(Long id);
    DietTemplateDTO getById(Long id);
    List<DietTemplateDTO> getByMealType(Integer mealType);
    PageResult<DietTemplateDTO> list(Integer pageNum, Integer pageSize);
    DietTemplateDTO getDefaultByMealType(Integer mealType);
} 