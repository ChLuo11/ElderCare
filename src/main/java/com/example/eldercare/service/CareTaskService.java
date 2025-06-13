package com.example.eldercare.service;

import com.example.eldercare.dto.PageResult;
import com.example.eldercare.dto.CareTaskDTO;
import java.util.Map;

public interface CareTaskService {
    PageResult<CareTaskDTO> listTasks(Map<String, Object> params);
} 