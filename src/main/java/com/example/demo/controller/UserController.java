package com.example.demo.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.domain.User;
import com.example.demo.domain.vo.UserListVO;
import com.example.demo.dto.user.AddUserDto;
import com.example.demo.dto.user.DelUserDao;
import com.example.demo.dto.user.LoginDTO;
import com.example.demo.dto.user.UserPageQueryDTO;
import com.example.demo.response.PageResult;
import com.example.demo.response.Result;
import com.example.demo.service.UserService;
import com.example.demo.utils.JwtUtil;
import lombok.NonNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("user")
@Validated // ✅ 这个类注解必须加上！单个参数校验的开关
public class UserController {
    @Resource
    private JwtUtil jwtUtil;

    @Resource
    UserService userService;

    @PostMapping("/regis")
    public Result regis(@Validated @RequestBody AddUserDto dto) {
        Boolean bool = userService.saveUser(dto);
        if (bool) {
            String token = jwtUtil.generateToken(1L, dto.getUsername().toString());
            return Result.success(token);
        } else {
            return Result.fail(401, "注册失败");
        }
    }

    @PostMapping("/login")
    public Result login(@Validated @RequestBody LoginDTO dto) {
        Map result = userService.getUsernameAndPassword(dto);
        if (result == null) {
            return Result.fail(401, "账号密码错误");
        }
        if (result.get("username") == null) {
            return Result.fail(401, "账号密码错误");
        }

        if (result.get("username").equals(dto.getUsername()) && result.get("password").equals(dto.getPassword())) {
            String token = jwtUtil.generateToken(1L, result.get("username").toString());
            return Result.success(token);
        }
        return Result.fail(401, "账号密码错误");
    }

    @PostMapping("/getUserByName")
    public Result<Page<UserListVO>> getUserByName(@Validated @RequestBody UserPageQueryDTO queryDTO) {
        Page page = new Page();
        page.setCurrent(queryDTO.getPageNum());
        page.setSize(queryDTO.getPageSize());
        return Result.success(userService.getUserByName(page, queryDTO));
    }

    @PostMapping("getUserList")
    public Result<PageResult<User>> getUserList(@Validated @RequestBody UserPageQueryDTO queryDTO) throws Exception {
        PageResult<User> pageResult = userService.getUserList(queryDTO);
        return Result.success(pageResult);
    }

    @PostMapping("getUserList2")
    public Result<PageResult<User>> getUserList2(
            @Validated @RequestBody UserPageQueryDTO queryDTO) throws Exception {
        Page page = new Page();
        page.setCurrent(queryDTO.getPageNum());
        page.setSize(queryDTO.getPageSize());
        System.out.println( "分页的输出" + queryDTO.getPageNum() + "**** "+ queryDTO.getPageSize());
        PageResult<User> pageResult = userService.getUserList2(page, queryDTO);
        return Result.success(pageResult);
    }

    @PostMapping("addUser")
    public Result<String> addUser(@Validated @RequestBody AddUserDto user) {
        System.out.println("传递的user 数据是" + user);
        Integer result = userService.addUser(user);
        if (result.equals(1)) {
            return Result.success("添加成功");
        } else {
            return Result.fail(400, "添加失败");
        }
    }

    @PostMapping("delUser")
    public Result<String> deleteUser(@Validated @RequestBody @NonNull DelUserDao form) {
        String id = form.getId();
        Integer result = userService.deleteUser(id);
        if (result.equals(1)) {
            return Result.success("删除成功");
        } else {
            return Result.fail(400, "删除失败");
        }
    }
}
