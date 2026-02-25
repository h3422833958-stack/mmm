package com.hupi.hrms.service.impl;

import com.hupi.hrms.entity.User;
import com.hupi.hrms.mapper.UserMapper;
import com.hupi.hrms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(String username, String password) {
        // 1. 根据用户名查询用户
        User user = userMapper.findByUsername(username);
        
        // 2. 验证用户是否存在以及密码是否正确
        if (user == null) {
            // 用户不存在
            return null;
        }
        
        // 密码加密（MD5）并比较
        String encryptedPassword = encryptPassword(password);
        if (!encryptedPassword.equals(user.getPassword())) {
            // 密码不正确
            return null;
        }
        
        // 3. 验证用户状态是否启用
        if (user.getStatus() != 1) {
            // 用户被禁用
            return null;
        }
        
        // 4. 更新最后登录时间
        user.setLastLoginTime(new Date());
        userMapper.updateLastLoginTime(user);
        
        // 为了安全，不返回密码
        user.setPassword(null);
        
        return user;
    }

    @Override
    public List<User> findAll() {
        return userMapper.findAll();
    }

    @Override
    public User findById(Integer id) {
        return userMapper.findById(id);
    }

    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public int addUser(User user) {
        // 密码加密
        user.setPassword(encryptPassword(user.getPassword()));
        user.setCreateTime(new Date());
        user.setUpdateTime(new Date());
        if (user.getStatus() == null) {
            user.setStatus(1); // 默认启用
        }
        return userMapper.insert(user);
    }

    @Override
    public int updateUser(User user) {
        user.setUpdateTime(new Date());
        return userMapper.update(user);
    }

    @Override
    public int deleteUser(Integer id) {
        return userMapper.delete(id);
    }

    @Override
    public int updateStatus(Integer id, Integer status) {
        return userMapper.updateStatus(id, status);
    }

    @Override
    public int updatePassword(Integer id, String oldPassword, String newPassword) {
        // 1. 验证旧密码是否正确
        User user = userMapper.findById(id);
        if (user == null) {
            return 0;
        }
        
        String encryptedOldPassword = encryptPassword(oldPassword);
        if (!encryptedOldPassword.equals(user.getPassword())) {
            return 0;
        }
        
        // 2. 加密新密码并更新
        String encryptedNewPassword = encryptPassword(newPassword);
        return userMapper.updatePassword(id, encryptedNewPassword);
    }

    @Override
    public int register(User user) {
        // 1. 检查用户名是否已存在
        if (userMapper.findByUsername(user.getUsername()) != null) {
            return 0;
        }
        
        // 2. 设置默认值
        if (user.getStatus() == null) {
            user.setStatus(1); // 默认启用
        }
        user.setCreateTime(new Date());
        user.setUpdateTime(new Date());
        
        // 3. 密码加密
        user.setPassword(encryptPassword(user.getPassword()));
        
        return userMapper.insert(user);
    }
    
    // MD5加密方法
    private String encryptPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] bytes = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                String hex = Integer.toHexString(b & 0xff);
                if (hex.length() == 1) sb.append('0');
                sb.append(hex);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }
}