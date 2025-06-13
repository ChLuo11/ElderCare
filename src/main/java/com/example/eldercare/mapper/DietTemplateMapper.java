package com.example.eldercare.mapper;

import com.example.eldercare.entity.DietTemplate;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface DietTemplateMapper {
    void insert(DietTemplate template);
    void update(DietTemplate template);
    void delete(Long id);
    DietTemplate findById(Long id);
    List<DietTemplate> findByMealType(@Param("mealType") Integer mealType);
    List<DietTemplate> findAll();
    DietTemplate findDefaultByMealType(@Param("mealType") Integer mealType);
} 