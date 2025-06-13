package com.example.eldercare.mapper;

import com.example.eldercare.entity.FamilyElderlyAssignment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
 
@Mapper
public interface FamilyElderlyAssignmentMapper {
    void insert(FamilyElderlyAssignment assignment);
    FamilyElderlyAssignment findByFamilyIdAndElderlyId(@Param("familyId") Long familyId, @Param("elderlyId") Long elderlyId);
} 