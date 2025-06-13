package com.example.eldercare.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class FamilyRegisterRequest {
    @NotBlank(message = "用户名不能为空")
    private String username;
    
    @NotBlank(message = "密码不能为空")
    private String password;
    
    @NotBlank(message = "真实姓名不能为空")
    private String realName;
    
    @NotBlank(message = "手机号不能为空")
    @Pattern(regexp = "^1\\d{10}$", message = "请输入正确的11位手机号")
    private String phone;
    
    @NotBlank(message = "老人姓名不能为空")
    private String elderlyName;
    
    @NotBlank(message = "老人身份证号不能为空")
    @Pattern(regexp = "^\\d{17}[0-9X]$", message = "请输入正确的18位身份证号")
    private String elderlyIdCard;
    
    @NotBlank(message = "老人手机号不能为空")
    @Pattern(regexp = "^1\\d{10}$", message = "请输入正确的11位手机号")
    private String elderlyPhone;
    
    @NotBlank(message = "与老人关系不能为空")
    private String relationship;
} 