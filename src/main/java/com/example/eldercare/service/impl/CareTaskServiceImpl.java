package com.example.eldercare.service.impl;

import com.example.eldercare.dto.CareTaskDTO;
import com.example.eldercare.dto.PageResult;
import com.example.eldercare.entity.CareTask;
import com.example.eldercare.entity.Elderly;
import com.example.eldercare.mapper.CareTaskMapper;
import com.example.eldercare.mapper.ElderlyMapper;
import com.example.eldercare.service.CareTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class CareTaskServiceImpl implements CareTaskService {

    @Autowired
    private CareTaskMapper careTaskMapper;

    @Autowired
    private ElderlyMapper elderlyMapper;

    @Override
    public PageResult<CareTaskDTO> listTasks(Map<String, Object> params) {
        try {
            // 1. 查询总数
            Long total = careTaskMapper.countByCondition(params);
            log.debug("查询到护理任务总数: {}", total);

            if (total == 0) {
                return PageResult.of(0L, new ArrayList<>());
            }

            // 2. 查询任务列表
            List<CareTask> tasks = careTaskMapper.findByCondition(params);
            log.debug("查询到护理任务列表: size={}", tasks.size());

            // 3. 转换为DTO
            List<CareTaskDTO> dtoList = new ArrayList<>();
            for (CareTask task : tasks) {
                CareTaskDTO dto = convertToDTO(task);
                dtoList.add(dto);
            }

            return PageResult.of(total, dtoList);
        } catch (Exception e) {
            log.error("查询护理任务列表失败", e);
            throw new RuntimeException("查询护理任务列表失败: " + e.getMessage());
        }
    }

    private CareTaskDTO convertToDTO(CareTask task) {
        CareTaskDTO dto = new CareTaskDTO();
        dto.setTaskId(task.getTaskId());
        dto.setCareType(task.getCareType());
        dto.setStatus(task.getStatus());
        dto.setScheduledTime(task.getScheduledTime().toString());
        
        // 修改：正确处理 requiredActions 的转换
        if (task.getRequiredActions() != null && !task.getRequiredActions().isEmpty()) {
            // 将逗号分隔的字符串正确转换为字符串数组
            dto.setRequiredActions(task.getRequiredActions().split(","));
        } else {
            dto.setRequiredActions(new String[0]);
        }

        // 设置老人信息
        Elderly elderly = elderlyMapper.findById(task.getElderlyId());
        if (elderly != null) {
            CareTaskDTO.ElderInfo elderInfo = new CareTaskDTO.ElderInfo();
            elderInfo.setId(elderly.getId());
            elderInfo.setName(elderly.getName());
            elderInfo.setRoom(elderly.getRoomId().toString());
            elderInfo.setCareLevel(elderly.getCareLevel());
            dto.setElderInfo(elderInfo);
        }

        return dto;
    }
} 