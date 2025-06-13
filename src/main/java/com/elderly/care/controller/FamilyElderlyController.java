package com.elderly.care.controller;

import com.elderly.care.dto.FamilyElderlyDTO;
import com.elderly.care.dto.FamilyElderlyDetailDTO;
import com.elderly.care.dto.FamilyHealthRecordDTO;
import com.elderly.care.dto.FamilyDietRecordDTO;
import com.elderly.care.dto.FamilyCareRecordDTO;
import com.elderly.care.service.FamilyElderlyService;
import com.elderly.care.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/family/elderly")
public class FamilyElderlyController {
    
    @Autowired
    private FamilyElderlyService familyElderlyService;
    
    @GetMapping("/list")
    public Result<List<FamilyElderlyDTO>> getFamilyElderlyList(@RequestParam Long familyId) {
        List<FamilyElderlyDTO> list = familyElderlyService.getFamilyElderlyList(familyId);
        return Result.success(list);
    }
    
    @GetMapping("/detail")
    public Result<FamilyElderlyDetailDTO> getElderlyDetail(
        @RequestParam Long familyId,
        @RequestParam Long elderlyId
    ) {
        FamilyElderlyDetailDTO detail = familyElderlyService.getElderlyDetail(familyId, elderlyId);
        return Result.success(detail);
    }
    
    @GetMapping("/health-records")
    public Result<List<FamilyHealthRecordDTO>> getHealthRecords(
        @RequestParam Long familyId,
        @RequestParam Long elderlyId,
        @RequestParam(required = false) String startDate,
        @RequestParam(required = false) String endDate
    ) {
        List<FamilyHealthRecordDTO> records = familyElderlyService.getHealthRecords(
            familyId, elderlyId, startDate, endDate
        );
        return Result.success(records);
    }
    
    @GetMapping("/diet-records")
    public Result<List<FamilyDietRecordDTO>> getDietRecords(
        @RequestParam Long familyId,
        @RequestParam Long elderlyId,
        @RequestParam(required = false) String startDate,
        @RequestParam(required = false) String endDate
    ) {
        List<FamilyDietRecordDTO> records = familyElderlyService.getDietRecords(
            familyId, elderlyId, startDate, endDate
        );
        return Result.success(records);
    }
    
    @GetMapping("/care-records")
    public Result<List<FamilyCareRecordDTO>> getCareRecords(
        @RequestParam Long familyId,
        @RequestParam Long elderlyId,
        @RequestParam(required = false) String startDate,
        @RequestParam(required = false) String endDate
    ) {
        List<FamilyCareRecordDTO> records = familyElderlyService.getCareRecords(
            familyId, elderlyId, startDate, endDate
        );
        return Result.success(records);
    }
} 