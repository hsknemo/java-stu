package com.example.demo.dto.user;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class AddUserDto {
    @NotBlank(message = "姓名不能为空")
    private String name;

    @NotBlank(message = "联系方式不能为空")
    private String phone;

    @NotBlank(message = "username 用户名不能为空")
    private String username;

    @NotBlank(message = "password 用户名不能为空")
    private String password;

    @NotBlank(message = "所属班级不能为空")
    private String classesId;

}
