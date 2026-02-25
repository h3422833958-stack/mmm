package com.hupi.hrms.controller;

import com.hupi.hrms.common.Result;
import com.hupi.hrms.entity.User;
import com.hupi.hrms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

// @RestController：标记这是接口层，返回JSON数据
// @RequestMapping：所有接口的统一前缀
@RestController
@RequestMapping("/api")
@CrossOrigin // 允许跨域访问
public class LoginController {

    @Autowired
    private UserService userService;

    // 用户登录（POST请求）
    @PostMapping("/login")
    public Result<?> login(@RequestBody Map<String, String> loginInfo) {
        // 从请求体中获取用户名和密码
        String username = loginInfo.get("username");
        String password = loginInfo.get("password");
        
        // 参数校验
        if (username == null || username.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            return Result.error("用户名和密码不能为空");
        }
        
        // 调用service层进行登录验证
        User user = userService.login(username, password);
        
        if (user != null) {
            // 登录成功
            return Result.success(user);
        } else {
            // 登录失败（用户名或密码错误，或用户被禁用）
            return Result.error("用户名或密码错误，或用户被禁用");
        }
    }
    
    // 用户登出（POST请求）
    @PostMapping("/logout")
    public Result<?> logout() {
        // 登出逻辑：在实际项目中，这里可能需要处理token失效等操作
        // 本示例中，前端会清除localStorage中的用户信息
        return Result.success("登出成功");
    }
}