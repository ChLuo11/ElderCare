package com.example.eldercare.dto;

import lombok.Data;

@Data
public class ElderlyListRequest {
    private Integer pageNum;
    private Integer pageSize;
    private String name;
    private Integer roomId;
    private Integer careLevel;
    private Integer status;

    public Integer getOffset() {
        return pageNum * pageSize;
    }
} 