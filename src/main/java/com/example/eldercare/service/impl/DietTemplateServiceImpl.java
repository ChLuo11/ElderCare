package com.example.eldercare.service.impl;

import com.example.eldercare.dto.DietTemplateDTO;
import com.example.eldercare.dto.DietTemplateRequest;
import com.example.eldercare.dto.PageResult;
import com.example.eldercare.entity.DietTemplate;
import com.example.eldercare.mapper.DietTemplateMapper;
import com.example.eldercare.service.DietTemplateService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DietTemplateServiceImpl implements DietTemplateService {

    @Autowired
    private DietTemplateMapper templateMapper;

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public Long create(DietTemplateRequest request) {
        DietTemplate template = new DietTemplate();
        template.setTemplateName(request.getTemplateName());
        template.setMealType(request.getMealType());
        try {
            template.setFoodItems(objectMapper.writeValueAsString(request.getFoodItems()));
        } catch (JsonProcessingException e) {
            throw new RuntimeException("食物清单格式错误");
        }
        template.setIsDefault(request.getIsDefault());
        template.setCreateTime(LocalDateTime.now());
        template.setUpdateTime(LocalDateTime.now());

        templateMapper.insert(template);
        return template.getId();
    }

    @Override
    public void update(Long id, DietTemplateRequest request) {
        DietTemplate template = templateMapper.findById(id);
        if (template == null) {
            throw new RuntimeException("模板不存在");
        }

        template.setTemplateName(request.getTemplateName());
        template.setMealType(request.getMealType());
        try {
            template.setFoodItems(objectMapper.writeValueAsString(request.getFoodItems()));
        } catch (JsonProcessingException e) {
            throw new RuntimeException("食物清单格式错误");
        }
        template.setIsDefault(request.getIsDefault());
        template.setUpdateTime(LocalDateTime.now());

        templateMapper.update(template);
    }

    @Override
    public void delete(Long id) {
        DietTemplate template = templateMapper.findById(id);
        if (template == null) {
            throw new RuntimeException("模板不存在");
        }
        templateMapper.delete(id);
    }

    @Override
    public DietTemplateDTO getById(Long id) {
        DietTemplate template = templateMapper.findById(id);
        if (template == null) {
            throw new RuntimeException("模板不存在");
        }
        return convertToDTO(template);
    }

    @Override
    public List<DietTemplateDTO> getByMealType(Integer mealType) {
        List<DietTemplate> templates = templateMapper.findByMealType(mealType);
        return templates.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PageResult<DietTemplateDTO> list(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<DietTemplate> templates = templateMapper.findAll();
        Page<DietTemplate> page = (Page<DietTemplate>) templates;
        
        List<DietTemplateDTO> dtos = page.getResult().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
                
        return PageResult.of(page.getTotal(), dtos);
    }

    @Override
    public DietTemplateDTO getDefaultByMealType(Integer mealType) {
        DietTemplate template = templateMapper.findDefaultByMealType(mealType);
        if (template == null) {
            throw new RuntimeException("未找到默认模板");
        }
        return convertToDTO(template);
    }

    private DietTemplateDTO convertToDTO(DietTemplate template) {
        DietTemplateDTO dto = new DietTemplateDTO();
        dto.setId(template.getId());
        dto.setTemplateName(template.getTemplateName());
        dto.setMealType(template.getMealType());
        try {
            dto.setFoodItems(objectMapper.readValue(template.getFoodItems(), List.class));
        } catch (JsonProcessingException e) {
            throw new RuntimeException("食物清单格式错误");
        }
        dto.setIsDefault(template.getIsDefault());
        dto.setCreateTime(template.getCreateTime());
        dto.setUpdateTime(template.getUpdateTime());
        return dto;
    }
} 