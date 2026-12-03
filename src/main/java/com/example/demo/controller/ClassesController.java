package com.example.demo.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.domain.Classes;
import com.example.demo.domain.User;
import com.example.demo.dto.classes.AddClassesDTO;
import com.example.demo.dto.classes.ClassesPageQueryDTO;
import com.example.demo.dto.classes.DelClassesDTO;
import com.example.demo.dto.user.AddUserDto;
import com.example.demo.dto.user.DelUserDao;
import com.example.demo.response.PageResult;
import com.example.demo.response.Result;
import com.example.demo.service.ClassesService;
import lombok.NonNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("classes")
@Validated // ✅ 这个类注解必须加上！单个参数校验的开关
public class ClassesController {

    @Resource
    ClassesService classesService;


    @PostMapping("list")
    public Result<PageResult<Classes>> getUserList(@Validated @RequestBody ClassesPageQueryDTO queryDTO) throws Exception {
        PageResult<Classes> pageResult = classesService.getList(queryDTO);
        return Result.success(pageResult);
    }

    @PostMapping("add")
    public Result<String> addUser(@Validated @RequestBody AddClassesDTO classesDTO) {
        System.out.println("传递的user 数据是" + classesDTO);
        Integer result = classesService.add(classesDTO);
        if (result.equals(1)) {
            return Result.success("添加成功");
        } else {
            return Result.fail(400, "添加失败");
        }
    }

    @PostMapping("del")
    public Result<String> deleteUser(@Validated @RequestBody @NonNull DelClassesDTO form) {
        String id = form.getId();
        Integer result = classesService.delete(id);
        if (result.equals(1)) {
            return Result.success("删除成功");
        } else {
            return Result.fail(400, "删除失败");
        }
    }
}
