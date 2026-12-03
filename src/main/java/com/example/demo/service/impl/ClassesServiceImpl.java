package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.domain.Classes;
import com.example.demo.domain.User;
import com.example.demo.dto.classes.AddClassesDTO;
import com.example.demo.dto.classes.ClassesPageQueryDTO;
import com.example.demo.response.PageResult;
import com.example.demo.service.ClassesService;
import org.springframework.stereotype.Service;
import com.example.demo.mapper.ClassesMapper;

@Service
public class ClassesServiceImpl extends ServiceImpl<ClassesMapper, Classes>
    implements ClassesService {

    @Override
    public PageResult<Classes> getList(ClassesPageQueryDTO queryDTO) {
        // 1. 构建分页条件
        LambdaQueryWrapper<Classes> wrapper = Wrappers.lambdaQuery();
        // 2. 分页
        Page<Classes> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());
        Page<Classes> classesPage = baseMapper.selectPage(page, wrapper);
        PageResult<Classes> pageResult = new PageResult<>();
        pageResult.setRecords(classesPage.getRecords());
        pageResult.setTotal(classesPage.getTotal());
        return pageResult;
    }

    @Override
    public Integer add(AddClassesDTO classesDTO) {
        return 0;
    }

    @Override
    public Integer delete(String id) {
        return 0;
    }
}




