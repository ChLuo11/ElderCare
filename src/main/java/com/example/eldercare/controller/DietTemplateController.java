package com.example.eldercare.controller;

import com.example.eldercare.dto.DietTemplateDTO;
import com.example.eldercare.dto.DietTemplateRequest;
import com.example.eldercare.dto.PageResult;
import com.example.eldercare.dto.Result;
import com.example.eldercare.service.DietTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/diet-templates")
public class DietTemplateController {

    @Autowired
    private DietTemplateService templateService;

    @PostMapping
    public Result<Long> create(@RequestBody DietTemplateRequest request) {
        Long id = templateService.create(request);
        return Result.success(id);
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody DietTemplateRequest request) {
        templateService.update(id, request);
        return Result.success(null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        templateService.delete(id);
        return Result.success(null);
    }

    @GetMapping("/{id}")
    public Result<DietTemplateDTO> getById(@PathVariable Long id) {
        DietTemplateDTO dto = templateService.getById(id);
        return Result.success(dto);
    }

    @GetMapping("/meal-type/{mealType}")
    public Result<List<DietTemplateDTO>> getByMealType(@PathVariable Integer mealType) {
        List<DietTemplateDTO> dtos = templateService.getByMealType(mealType);
        return Result.success(dtos);
    }

    @GetMapping
    public Result<PageResult<DietTemplateDTO>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<DietTemplateDTO> result = templateService.list(pageNum, pageSize);
        return Result.success(result);
    }

    @GetMapping("/default/{mealType}")
    public Result<DietTemplateDTO> getDefaultByMealType(@PathVariable Integer mealType) {
        DietTemplateDTO dto = templateService.getDefaultByMealType(mealType);
        return Result.success(dto);
    }
} 