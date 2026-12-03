package com.example.demo.dto.user;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class AddUserDto {
    @NotBlank(message = "姓名不能为空")
    private String name;

    @NotBlank(message = "联系方式不能为空")
    private String phone;

}
