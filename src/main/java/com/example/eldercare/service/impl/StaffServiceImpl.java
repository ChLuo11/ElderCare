package com.example.eldercare.service.impl;

import com.example.eldercare.dto.StaffLoginRequest;
import com.example.eldercare.dto.StaffRegisterRequest;
import com.example.eldercare.dto.StaffUpdateRequest;
import com.example.eldercare.entity.Staff;
import com.example.eldercare.mapper.StaffMapper;
import com.example.eldercare.service.StaffService;
import com.example.eldercare.util.JwtUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import com.example.eldercare.dto.StaffListRequest;
import com.example.eldercare.dto.StaffListItemDTO;
import com.example.eldercare.dto.PageResult;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;

@Slf4j
@Service
public class StaffServiceImpl implements StaffService {

    @Autowired
    private StaffMapper staffMapper;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public void register(StaffRegisterRequest request) {
        // 1. 检查用户名是否已存在
        Staff existingStaff = staffMapper.findByUsername(request.getUsername());
        if (existingStaff != null) {
            throw new RuntimeException("用户名已存在");
        }

        // 2. 创建员工对象
        Staff staff = new Staff();
        staff.setUsername(request.getUsername());
        // MD5加密密码
        staff.setPassword(DigestUtils.md5DigestAsHex(
            request.getPassword().getBytes(StandardCharsets.UTF_8)));
        staff.setRealName(request.getRealName());
        staff.setPhone(request.getPhone());
        staff.setRole(request.getRole());
        staff.setCreateTime(LocalDateTime.now());
        staff.setUpdateTime(LocalDateTime.now());

        // 3. 保存到数据库
        staffMapper.insert(staff);
    }

    @Override
    public String login(StaffLoginRequest request) {
        // 1. 查询用户
        Staff staff = staffMapper.findByUsername(request.getUsername());
        if (staff == null) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 2. 验证密码
        String encodedPassword = DigestUtils.md5DigestAsHex(
            request.getPassword().getBytes(StandardCharsets.UTF_8));
        if (!staff.getPassword().equals(encodedPassword)) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 3. 生成JWT令牌
        return jwtUtil.generateToken(staff.getUsername(), staff.getRole());
    }

    @Override
    public void update(StaffUpdateRequest request) {
        // 1. 检查用户是否存在
        Staff staff = staffMapper.selectById(request.getId());
        if (staff == null) {
            throw new RuntimeException("用户不存在");
        }

        // 2. 更新用户信息
        Staff updateStaff = new Staff();
        BeanUtils.copyProperties(request, updateStaff);
        updateStaff.setUpdateTime(java.time.LocalDateTime.now());
        
        staffMapper.update(updateStaff);
    }

    @Override
    public PageResult<StaffListItemDTO> list(StaffListRequest request) {
        PageHelper.startPage(request.getPageNum(), request.getPageSize());
        
        Page<StaffListItemDTO> page = staffMapper.selectStaffList(request);
        
        return new PageResult<StaffListItemDTO>(page.getTotal(), page.getResult());
    }
} 