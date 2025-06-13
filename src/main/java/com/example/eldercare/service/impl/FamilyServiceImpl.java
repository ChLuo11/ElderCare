package com.example.eldercare.service.impl;

import com.example.eldercare.dto.FamilyLoginRequest;
import com.example.eldercare.dto.FamilyRegisterRequest;
import com.example.eldercare.entity.Elderly;
import com.example.eldercare.entity.FamilyElderlyAssignment;
import com.example.eldercare.entity.User;
import com.example.eldercare.mapper.ElderlyMapper;
import com.example.eldercare.mapper.FamilyElderlyAssignmentMapper;
import com.example.eldercare.mapper.UserMapper;
import com.example.eldercare.service.FamilyService;
import com.example.eldercare.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;

@Slf4j
@Service
public class FamilyServiceImpl implements FamilyService {

    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private ElderlyMapper elderlyMapper;
    
    @Autowired
    private FamilyElderlyAssignmentMapper assignmentMapper;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;

    @Override
    @Transactional
    public void register(FamilyRegisterRequest request) {
        // 1. 检查用户名是否已存在
        if (userMapper.existsByUsername(request.getUsername())) {
            throw new RuntimeException("用户名已存在");
        }

        // 2. 检查老人是否存在
        Elderly elderly = elderlyMapper.findByIdCard(request.getElderlyIdCard());
        if (elderly == null) {
            throw new RuntimeException("未找到该老人信息，请联系管理员");
        }

        // 3. 创建家属用户
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRealName(request.getRealName());
        user.setPhone(request.getPhone());
        user.setRole("FAMILY"); // 家属角色
        user.setStatus(1); // 启用状态
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        userMapper.insert(user);

        // 4. 创建家属老人关联
        FamilyElderlyAssignment assignment = new FamilyElderlyAssignment();
        assignment.setFamilyId(user.getId());
        assignment.setElderlyId(elderly.getId());
        assignment.setRelationship(request.getRelationship());
        assignment.setIsPrimary(false); // 默认非主要联系人
        assignment.setCreateTime(LocalDateTime.now());
        assignment.setUpdateTime(LocalDateTime.now());
        assignmentMapper.insert(assignment);
    }

    @Override
    public String login(FamilyLoginRequest request) {
        // 1. 查询用户
        User user = userMapper.findByUsername(request.getUsername());
        if (user == null) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 2. 验证密码
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 3. 验证用户角色
        if (!"FAMILY".equals(user.getRole())) {
            throw new RuntimeException("该账号不是家属账号");
        }

        // 4. 验证用户状态
        if (user.getStatus() != 1) {
            throw new RuntimeException("账号已被禁用");
        }

        // 5. 生成JWT令牌
        return jwtUtil.generateToken(user.getUsername(), user.getRole());
    }
} 