package com.example.eldercare.mapper;

import com.example.eldercare.entity.CareTask;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
import java.util.Map;

@Mapper
public interface CareTaskMapper {
    Long countByCondition(Map<String, Object> params);
    List<CareTask> findByCondition(Map<String, Object> params);
} 