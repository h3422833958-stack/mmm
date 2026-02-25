package com.hupi.hrms.controller;

import com.hupi.hrms.common.Result;
import com.hupi.hrms.entity.User;
import com.hupi.hrms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 用户管理控制器
 * 处理用户相关的CRUD操作和权限管理
 */
@RestController
@RequestMapping("/api/user")
@CrossOrigin
public class UserController {

    @Autowired
    private UserService userService;

    // 获取所有用户列表
    @GetMapping
    public Result<List<User>> findAll() {
        List<User> users = userService.findAll();
        // 不返回密码
        users.forEach(user -> user.setPassword(null));
        return Result.success(users);
    }

    // 根据ID获取用户信息
    @GetMapping("/{id}")
    public Result<User> findById(@PathVariable Integer id) {
        User user = userService.findById(id);
        if (user != null) {
            user.setPassword(null); // 不返回密码
            return Result.success(user);
        } else {
            return Result.error("用户不存在");
        }
    }

    // 添加新用户（管理员使用）
    @PostMapping
    public Result<?> add(@RequestBody User user) {
        // 参数校验
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            return Result.error("用户名不能为空");
        }
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            return Result.error("密码不能为空");
        }
        
        // 检查用户名是否已存在
        if (userService.findByUsername(user.getUsername()) != null) {
            return Result.error("用户名已存在");
        }
        
        int result = userService.addUser(user);
        return result > 0 ? Result.success() : Result.error("添加失败");
    }

    // 更新用户信息
    @PutMapping
    public Result<?> update(@RequestBody User user) {
        // 参数校验
        if (user.getId() == null) {
            return Result.error("用户ID不能为空");
        }
        
        // 不允许直接修改密码，密码修改需要单独接口
        user.setPassword(null);
        
        int result = userService.updateUser(user);
        return result > 0 ? Result.success() : Result.error("更新失败");
    }

    // 删除用户
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        // 不允许删除管理员账户
        User user = userService.findById(id);
        if (user != null && "admin".equals(user.getUsername())) {
            return Result.error("管理员账户不允许删除");
        }
        
        int result = userService.deleteUser(id);
        return result > 0 ? Result.success() : Result.error("删除失败");
    }

    // 修改用户状态（启用/禁用）
    @PutMapping("/status")
    public Result<?> updateStatus(@RequestBody Map<String, Object> params) {
        Integer id = (Integer) params.get("id");
        Integer status = (Integer) params.get("status");
        
        if (id == null || status == null) {
            return Result.error("参数不能为空");
        }
        
        // 不允许禁用管理员账户
        User user = userService.findById(id);
        if (user != null && "admin".equals(user.getUsername()) && status == 0) {
            return Result.error("管理员账户不允许禁用");
        }
        
        int result = userService.updateStatus(id, status);
        return result > 0 ? Result.success() : Result.error("更新失败");
    }

    // 修改密码
    @PutMapping("/password")
    public Result<?> updatePassword(@RequestBody Map<String, Object> params) {
        Integer id = (Integer) params.get("id");
        String oldPassword = (String) params.get("oldPassword");
        String newPassword = (String) params.get("newPassword");
        
        if (id == null || oldPassword == null || newPassword == null) {
            return Result.error("参数不能为空");
        }
        
        if (oldPassword.trim().isEmpty() || newPassword.trim().isEmpty()) {
            return Result.error("密码不能为空");
        }
        
        // 密码长度校验
        if (newPassword.length() < 6) {
            return Result.error("新密码长度不能少于6位");
        }
        
        // 检查旧密码是否正确并更新
        int result = userService.updatePassword(id, oldPassword, newPassword);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("旧密码错误或更新失败");
        }
    }

    // 用户注册
    @PostMapping("/register")
    public Result<?> register(@RequestBody User user) {
        // 参数校验
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            return Result.error("用户名不能为空");
        }
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            return Result.error("密码不能为空");
        }
        
        // 密码长度校验
        if (user.getPassword().length() < 6) {
            return Result.error("密码长度不能少于6位");
        }
        
        // 调用注册服务
        int result = userService.register(user);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("用户名已存在或注册失败");
        }
    }
}