package com.elderly.care.mapper;

import com.elderly.care.dto.FamilyElderlyDTO;
import com.elderly.care.dto.FamilyElderlyDetailDTO;
import com.elderly.care.dto.FamilyHealthRecordDTO;
import com.elderly.care.dto.FamilyDietRecordDTO;
import com.elderly.care.dto.FamilyCareRecordDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface FamilyElderlyMapper {
    List<FamilyElderlyDTO> getFamilyElderlyList(@Param("familyId") Long familyId);
    
    FamilyElderlyDetailDTO getElderlyDetail(@Param("familyId") Long familyId, @Param("elderlyId") Long elderlyId);
    
    List<FamilyHealthRecordDTO> getHealthRecords(
        @Param("familyId") Long familyId,
        @Param("elderlyId") Long elderlyId,
        @Param("startDate") String startDate,
        @Param("endDate") String endDate
    );
    
    List<FamilyDietRecordDTO> getDietRecords(
        @Param("familyId") Long familyId,
        @Param("elderlyId") Long elderlyId,
        @Param("startDate") String startDate,
        @Param("endDate") String endDate
    );
    
    List<FamilyCareRecordDTO> getCareRecords(
        @Param("familyId") Long familyId,
        @Param("elderlyId") Long elderlyId,
        @Param("startDate") String startDate,
        @Param("endDate") String endDate
    );
} 