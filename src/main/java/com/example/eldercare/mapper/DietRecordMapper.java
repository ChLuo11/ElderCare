package com.example.eldercare.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.eldercare.entity.DietRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface DietRecordMapper extends BaseMapper<DietRecord> {
    List<DietRecord> getDietRecordsByDailyRecordId(@Param("dailyRecordId") Long dailyRecordId);
    
    List<DietRecord> getDietRecordsByElderlyIdAndDateRange(
        @Param("elderlyId") Long elderlyId,
        @Param("startDate") String startDate,
        @Param("endDate") String endDate
    );
} 