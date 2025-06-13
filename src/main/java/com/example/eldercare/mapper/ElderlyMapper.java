package com.example.eldercare.mapper;

import com.example.eldercare.entity.Elderly;
import com.example.eldercare.dto.ElderlyListRequest;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ElderlyMapper {
    void insert(Elderly elderly);
    Elderly findByIdCard(String idCard);
    Long countByCondition(ElderlyListRequest request);
    Page<Elderly> findByCondition(ElderlyListRequest request);
    Elderly findById(Long id);
    Elderly findDetailById(Long id);
    void updateStatus(@Param("id") Long id, @Param("status") Integer status);
} 