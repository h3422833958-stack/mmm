package com.hupi.hrms.mapper;

import com.hupi.hrms.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {
    // 根据用户名查询用户
    User findByUsername(String username);
    
    // 根据ID查询用户
    User findById(Integer id);
    
    // 查询所有用户
    List<User> findAll();
    
    // 插入用户
    int insert(User user);
    
    // 更新用户信息
    int update(User user);
    
    // 删除用户
    int delete(Integer id);
    
    // 更新用户最后登录时间
    int updateLastLoginTime(User user);
    
    // 更新用户状态
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);
    
    // 更新用户密码
    int updatePassword(@Param("id") Integer id, @Param("password") String password);
}