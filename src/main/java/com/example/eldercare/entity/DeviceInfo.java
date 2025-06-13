package com.example.eldercare.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("device_info")
public class DeviceInfo {
    
    @TableId(type = IdType.AUTO)
    private Long deviceId;
    
    private String deviceName;
    
    private String deviceType;
    
    private Long elderlyId;
    
    private String status;
    
    private LocalDateTime lastOnlineTime;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
} 