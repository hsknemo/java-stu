package com.example.demo.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.domain.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.domain.vo.UserListVO;
import com.example.demo.dto.user.AddUserDto;
import com.example.demo.dto.user.LoginDTO;
import com.example.demo.dto.user.UserPageQueryDTO;
import com.example.demo.response.PageResult;

import java.util.Map;

/**
* @author qinkai
* @description 针对表【user】的数据库操作Service
* @createDate 2026-10-16 15:54:54
*/
public interface UserService extends IService<User> {


    Page<UserListVO> getUserByName(Page page, UserPageQueryDTO queryDTO);

    PageResult<User> getUserList(UserPageQueryDTO queryDTO);

    PageResult<User> getUserList2(Page page, UserPageQueryDTO queryDTO);

    Integer addUser(AddUserDto user);

    Integer deleteUser(String id);

    Map getUsernameAndPassword(LoginDTO loginDTO);

    Boolean saveUser(AddUserDto addUserDto);
}
