package com.example.eldercare.mapper;

import com.example.eldercare.entity.Staff;
import com.example.eldercare.dto.StaffListRequest;
import com.example.eldercare.dto.StaffListItemDTO;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface StaffMapper {
    void insert(Staff staff);
    Staff findByUsername(String username);
    Staff findById(Long id);
    Staff selectById(Long id);
    void update(Staff staff);
    Page<StaffListItemDTO> selectStaffList(StaffListRequest request);
} 