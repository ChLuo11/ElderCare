package com.elderly.care.service;

import com.elderly.care.dto.FamilyElderlyDTO;
import com.elderly.care.dto.FamilyElderlyDetailDTO;
import com.elderly.care.dto.FamilyHealthRecordDTO;
import com.elderly.care.dto.FamilyDietRecordDTO;
import com.elderly.care.dto.FamilyCareRecordDTO;
import java.util.List;

public interface FamilyElderlyService {
    List<FamilyElderlyDTO> getFamilyElderlyList(Long familyId);
    
    FamilyElderlyDetailDTO getElderlyDetail(Long familyId, Long elderlyId);
    
    List<FamilyHealthRecordDTO> getHealthRecords(Long familyId, Long elderlyId, String startDate, String endDate);
    
    List<FamilyDietRecordDTO> getDietRecords(Long familyId, Long elderlyId, String startDate, String endDate);
    
    List<FamilyCareRecordDTO> getCareRecords(Long familyId, Long elderlyId, String startDate, String endDate);
} 