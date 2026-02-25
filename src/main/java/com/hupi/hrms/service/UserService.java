package com.hupi.hrms.service;

import com.hupi.hrms.entity.User;

import java.util.List;

public interface UserService {
    // 用户登录
    User login(String username, String password);
    
    // 获取所有用户
    List<User> findAll();
    
    // 根据ID获取用户
    User findById(Integer id);
    
    // 根据用户名获取用户
    User findByUsername(String username);
    
    // 添加新用户
    int addUser(User user);
    
    // 更新用户信息
    int updateUser(User user);
    
    // 删除用户
    int deleteUser(Integer id);
    
    // 更新用户状态
    int updateStatus(Integer id, Integer status);
    
    // 修改密码
    int updatePassword(Integer id, String oldPassword, String newPassword);
    
    // 用户注册
    int register(User user);
}