package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.config.PasswordConfig;
import com.example.demo.domain.User;
import com.example.demo.domain.vo.UserListVO;
import com.example.demo.dto.user.AddUserDto;
import com.example.demo.dto.user.LoginDTO;
import com.example.demo.dto.user.UserPageQueryDTO;
import com.example.demo.response.PageResult;
import com.example.demo.service.UserService;
import com.example.demo.mapper.UserMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
* @author qinkai
* @description 针对表【user】的数据库操作Service实现
* @createDate 2026-10-16 15:54:54
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService{

    @Resource
    private PasswordEncoder passwordEncoder;

    @Override
    public Page<UserListVO> getUserByName(Page page, UserPageQueryDTO queryDTO) {
        return baseMapper.getUserByName(page, queryDTO);
    }

    @Override
    public PageResult<User> getUserList(UserPageQueryDTO queryDTO) {
        // 1. 构建分页条件
        LambdaQueryWrapper<User> wrapper = Wrappers.lambdaQuery();
        System.out.println("queryDTO.getName() = " + queryDTO.getName());
        // 动态拼接查询条件：不为空才拼接（Mybatis-Plus常用写法）
        if (queryDTO.getName() != null && !queryDTO.getName().trim().isEmpty()) {
            wrapper.like(User::getName, queryDTO.getName());
        }
        // 2. 分页
        Page<User> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());
        Page<User> userPage = baseMapper.selectPage(page, wrapper);

        PageResult<User> pageResult = new PageResult<>();
        pageResult.setRecords(userPage.getRecords());
        pageResult.setTotal(userPage.getTotal());
        return pageResult;
    }

    @Override
    public PageResult<User> getUserList2(Page page, UserPageQueryDTO queryDTO) {
        System.out.println("入参"+ queryDTO.getName());
        IPage<User> userPage = baseMapper.getUserList2(page, queryDTO);

        PageResult<User> pageResult = new PageResult<>();
        pageResult.setRecords(userPage.getRecords());
        pageResult.setTotal(userPage.getTotal());

        return pageResult;
    }

    @Override
    public Integer addUser(AddUserDto user) {
        User u = new User();
        u.setName(user.getName());
        u.setPhone(user.getPhone());
        LocalDateTime now = LocalDateTime.now();
        u.setCreateDate(now);
        Integer result = baseMapper.addUser(u);
        return result;
    }

    @Override
    public Integer deleteUser(String id) {
        return baseMapper.deleteUser(id);
    }

    @Override
    public Map<String, Object> getUsernameAndPassword(LoginDTO loginDTO) {
        Map<String, Object> result = baseMapper.getUsernameAndPassword(loginDTO);
        return result;
    }

    @Override
    public Boolean saveUser(AddUserDto addUserDto) {
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setUsername(addUserDto.getUsername());
        Map result = this.getUsernameAndPassword(loginDTO);

        if (result == null) {
            User u = new User();
            u.setPhone(addUserDto.getPhone());
            u.setName(addUserDto.getName());
              u.setCreateDate(LocalDateTime.now());
            u.setExitUser("0");
            u.setUsername(addUserDto.getUsername());
            u.setPassword(passwordEncoder.encode(addUserDto.getPassword()));
            u.setClassesId(addUserDto.getClassesId());
            this.save(u);
            return true;
        }
        return false;
    }

}




