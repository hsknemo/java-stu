package com.example.demo.dto.user;

import lombok.Data;

import javax.validation.constraints.Min;

@Data
public class UserPageQueryDTO {
    @Min(value = 1, message = "页码不能小于1")
    private Long pageNum = 1L;

    @Min(value = 1, message = "每页条数不能小于0")
    private Long pageSize = 0L;

    private String name;

    private String phone;

}
