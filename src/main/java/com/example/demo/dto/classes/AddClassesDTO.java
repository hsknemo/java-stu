package com.example.demo.dto.classes;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class AddClassesDTO {
    @NotBlank(message = "班级不能为空")
    private String classesName;

    @NotBlank(message = "年级不能为空")
    private String classesLevel;


    @NotBlank(message = "辅导员不能为空")
    private String classesMaster;
}
