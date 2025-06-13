package com.example.eldercare.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "员工注册请求")
public class StaffRegisterRequest {
    
    @NotBlank(message = "用户名不能为空")
    @Size(min = 5, max = 16, message = "用户名长度必须在5-16位之间")
    @Schema(description = "用户名", required = true, example = "zhangsan")
    private String username;
    
    @NotBlank(message = "密码不能为空")
    @Size(min = 5, max = 16, message = "密码长度必须在5-16位之间")
    @Schema(description = "密码", required = true, example = "123456")
    private String password;
    
    @NotBlank(message = "真实姓名不能为空")
    @Size(min = 2, max = 10, message = "真实姓名长度必须在2-10位之间")
    @Pattern(regexp = "^[\\u4e00-\\u9fa5]+$", message = "真实姓名必须是中文")
    @Schema(description = "真实姓名", required = true, example = "张三")
    private String realName;
    
    @NotBlank(message = "手机号不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    @Schema(description = "手机号", required = true, example = "13800138000")
    private String phone;
    
    @NotBlank(message = "角色不能为空")
    @Pattern(regexp = "^(admin|nurse|doctor)$", message = "角色必须是admin、nurse或doctor")
    @Schema(description = "角色", required = true, example = "nurse", allowableValues = {"admin", "nurse", "doctor"})
    private String role;
} 