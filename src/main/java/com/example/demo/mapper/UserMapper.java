package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.domain.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.domain.vo.UserListVO;
import com.example.demo.dto.user.LoginDTO;
import com.example.demo.dto.user.UserPageQueryDTO;

import java.util.List;
import java.util.Map;

/**
* @author qinkai
* @description 针对表【user】的数据库操作Mapper
* @createDate 2026-10-16 15:54:54
* @Entity generator.domain.User
*/
public interface UserMapper extends BaseMapper<User> {

    Page<UserListVO> getUserByName(Page<UserListVO> page, UserPageQueryDTO query);

    /**
     * 自定义xml分页查询
     * @param page MP分页对象，必须放在第一个参数
     * @param query 查询条件
     * @return IPage<Demo>
     */
    IPage<User> getUserList2(Page<User> page, UserPageQueryDTO query);

    Integer addUser(User user);

    Integer deleteUser(String id);

    Map<String, Object> getUsernameAndPassword(LoginDTO loginDTO);
}




