package com.example.demo.dto.classes;

import lombok.Data;

import javax.validation.constraints.Min;

@Data
public class ClassesPageQueryDTO {
    @Min(value = 1, message = "页码不能小于1")
    private Long pageNum = 1L;

    @Min(value = 1, message = "每页条数不能小于0")
    private Long pageSize = 0L;


}
