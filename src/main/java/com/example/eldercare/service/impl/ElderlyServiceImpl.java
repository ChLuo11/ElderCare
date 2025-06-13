package com.example.eldercare.service.impl;

import com.example.eldercare.dto.ElderlyRegisterRequest;
import com.example.eldercare.dto.ElderlyListRequest;
import com.example.eldercare.dto.ElderlyListItemDTO;
import com.example.eldercare.dto.PageResult;
import com.example.eldercare.dto.ElderlyDetailDTO;
import com.example.eldercare.entity.Elderly;
import com.example.eldercare.mapper.ElderlyMapper;
import com.example.eldercare.service.ElderlyService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ElderlyServiceImpl implements ElderlyService {

    @Autowired
    private ElderlyMapper elderlyMapper;

    @Override
    public void register(ElderlyRegisterRequest request) {
        // 1. 参数校验
        validateRegisterRequest(request);

        // 2. 检查身份证是否已存在
        Elderly existElderly = elderlyMapper.findByIdCard(request.getIdCard());
        if (existElderly != null) {
            throw new RuntimeException("该老人已登记入住");
        }

        // 3. 保存老人信息
        Elderly elderly = new Elderly();
        BeanUtils.copyProperties(request, elderly);
        elderly.setStatus(1);  // 1-在住
        elderly.setCreateTime(LocalDateTime.now());
        elderly.setUpdateTime(LocalDateTime.now());

        elderlyMapper.insert(elderly);
    }

    @Override
    public PageResult<ElderlyListItemDTO> list(ElderlyListRequest request) {
        try {
            // 设置分页
            PageHelper.startPage(request.getPageNum(), request.getPageSize());
            
            // 执行查询
            List<Elderly> list = elderlyMapper.findByCondition(request);
            Page<Elderly> page = (Page<Elderly>) list;
            
            // 转换为 DTO
            List<ElderlyListItemDTO> dtoList = page.getResult().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
            
            // 返回结果
            return new PageResult<>(page.getTotal(), dtoList);
        } catch (Exception e) {
            log.error("查询老人列表失败", e);
            throw new RuntimeException("查询老人列表失败: " + e.getMessage());
        }
    }

    @Override
    public ElderlyDetailDTO getDetail(Long id) {
        try {
            // 1. 参数校验
            if (id == null || id <= 0) {
                throw new RuntimeException("老人ID不能为空且必须大于0");
            }

            // 2. 查询老人信息
            Elderly elderly = elderlyMapper.findDetailById(id);
            if (elderly == null) {
                throw new RuntimeException("老人不存在");
            }

            // 3. 转换为DTO
            ElderlyDetailDTO dto = new ElderlyDetailDTO();
            BeanUtils.copyProperties(elderly, dto);
            
            // 4. 格式化时间
            if (elderly.getCreateTime() != null) {
                dto.setCreateTime(elderly.getCreateTime().toString());
            }
            if (elderly.getUpdateTime() != null) {
                dto.setUpdateTime(elderly.getUpdateTime().toString());
            }

            return dto;
        } catch (Exception e) {
            log.error("查询老人详情失败: id={}", id, e);
            throw new RuntimeException("查询老人详情失败: " + e.getMessage());
        }
    }

    private void validateRegisterRequest(ElderlyRegisterRequest request) {
        // 姓名校验：2~10位中文字符
        if (request.getName() == null || 
            !request.getName().matches("^[\\u4e00-\\u9fa5]{2,10}$")) {
            throw new RuntimeException("姓名必须为2~10位中文字符");
        }

        // 性别校验：0或1
        if (request.getGender() == null || 
            (request.getGender() != 0 && request.getGender() != 1)) {
            throw new RuntimeException("性别必须为0(女)或1(男)");
        }

        // 年龄校验：正整数
        if (request.getAge() == null || request.getAge() <= 0) {
            throw new RuntimeException("请输入正确的年龄");
        }

        // 身份证号校验：18位
        if (request.getIdCard() == null || 
            !request.getIdCard().matches("^\\d{17}[0-9X]$")) {
            throw new RuntimeException("请输入正确的18位身份证号");
        }

        // 手机号校验：11位数字
        if (request.getPhone() == null || 
            !request.getPhone().matches("^1\\d{10}$")) {
            throw new RuntimeException("请输入正确的11位手机号");
        }

        // 紧急联系人手机号校验：11位数字
        if (request.getEmergencyPhone() == null || 
            !request.getEmergencyPhone().matches("^1\\d{10}$")) {
            throw new RuntimeException("请输入正确的紧急联系人手机号");
        }

        // 护理等级校验：1-3
        if (request.getCareLevel() == null || 
            request.getCareLevel() < 1 || request.getCareLevel() > 3) {
            throw new RuntimeException("护理等级必须为1-3");
        }
    }

    private void validateListRequest(ElderlyListRequest request) {
        if (request.getPageNum() == null || request.getPageNum() < 0) {
            throw new RuntimeException("页码不能为空且不能小于0");
        }
        if (request.getPageSize() == null || request.getPageSize() <= 0) {
            throw new RuntimeException("每页条数不能为空且必须大于0");
        }
    }

    private ElderlyListItemDTO convertToDTO(Elderly elderly) {
        ElderlyListItemDTO dto = new ElderlyListItemDTO();
        BeanUtils.copyProperties(elderly, dto);
        return dto;
    }
} 