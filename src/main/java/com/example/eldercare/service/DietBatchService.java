package com.example.eldercare.service;

import com.example.eldercare.dto.BatchResult;
import com.example.eldercare.dto.DietBatchRequest;

public interface DietBatchService {
    BatchResult batchCreate(DietBatchRequest request);
    
    BatchResult batchUpdate(DietBatchRequest request);
    
    BatchResult batchDelete(DietBatchRequest request);
} 