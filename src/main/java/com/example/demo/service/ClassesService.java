package com.example.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.domain.Classes;
import com.example.demo.dto.classes.AddClassesDTO;
import com.example.demo.dto.classes.ClassesPageQueryDTO;
import com.example.demo.response.PageResult;

public interface ClassesService extends IService<Classes> {


    PageResult<Classes> getList(ClassesPageQueryDTO queryDTO);

    Integer add(AddClassesDTO classesDTO);

    Integer delete(String id);
}
