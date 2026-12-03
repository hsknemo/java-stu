package com.example.demo.dto.user;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class DelUserDao {
    @NotBlank(message = "id 不能为空")
    private String id;
}
