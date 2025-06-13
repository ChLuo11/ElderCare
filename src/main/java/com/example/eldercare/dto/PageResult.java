package com.example.eldercare.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> {
    private Long total;      // 总记录数
    private List<T> items;   // 当前页数据列表

    public static <T> PageResult<T> of(Long total, List<T> items) {
        PageResult<T> result = new PageResult<>();
        result.setTotal(total);
        result.setItems(items);
        return result;
    }
} 