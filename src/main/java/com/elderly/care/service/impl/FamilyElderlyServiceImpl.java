package com.elderly.care.service.impl;

import com.elderly.care.dto.FamilyElderlyDTO;
import com.elderly.care.dto.FamilyElderlyDetailDTO;
import com.elderly.care.dto.FamilyHealthRecordDTO;
import com.elderly.care.dto.FamilyDietRecordDTO;
import com.elderly.care.dto.FamilyCareRecordDTO;
import com.elderly.care.mapper.FamilyElderlyMapper;
import com.elderly.care.service.FamilyElderlyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.time.LocalDateTime;

@Service
public class FamilyElderlyServiceImpl implements FamilyElderlyService {
    
    @Autowired
    private FamilyElderlyMapper familyElderlyMapper;
    
    @Override
    public List<FamilyElderlyDTO> getFamilyElderlyList(Long familyId) {
        return familyElderlyMapper.getFamilyElderlyList(familyId);
    }
    
    @Override
    public FamilyElderlyDetailDTO getElderlyDetail(Long familyId, Long elderlyId) {
        return familyElderlyMapper.getElderlyDetail(familyId, elderlyId);
    }
    
    @Override
    public List<FamilyHealthRecordDTO> getHealthRecords(Long familyId, Long elderlyId, String startDate, String endDate) {
        return familyElderlyMapper.getHealthRecords(familyId, elderlyId, startDate, endDate);
    }
    
    @Override
    public List<FamilyDietRecordDTO> getDietRecords(Long familyId, Long elderlyId, String startDate, String endDate) {
        return familyElderlyMapper.getDietRecords(familyId, elderlyId, startDate, endDate);
    }
    
    @Override
    public List<FamilyCareRecordDTO> getCareRecords(Long familyId, Long elderlyId, String startDate, String endDate) {
        return familyElderlyMapper.getCareRecords(familyId, elderlyId, startDate, endDate);
    }
} 