package com.hupi.hrms.controller;

import com.hupi.hrms.common.Result;
import com.hupi.hrms.entity.SocialSecurity;
import com.hupi.hrms.service.SocialSecurityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 职工社保控制器
 */
@RestController
@RequestMapping("/api/social-security")
@CrossOrigin
public class SocialSecurityController {

    // 注入SocialSecurityService
    @Autowired
    private SocialSecurityService socialSecurityService;

    // 获取所有社保信息
    @GetMapping
    public Result<List<SocialSecurity>> findAll() {
        List<SocialSecurity> socialSecurities = socialSecurityService.findAll();
        return Result.success(socialSecurities);
    }

    // 根据ID获取社保信息
    @GetMapping("/{id}")
    public Result<SocialSecurity> findById(@PathVariable Integer id) {
        SocialSecurity socialSecurity = socialSecurityService.findById(id);
        return Result.success(socialSecurity);
    }

    // 添加社保信息
    @PostMapping
    public Result<?> insert(@RequestBody SocialSecurity socialSecurity) {
        int result = socialSecurityService.insert(socialSecurity);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("添加失败");
        }
    }

    // 更新社保信息
    @PutMapping
    public Result<?> update(@RequestBody SocialSecurity socialSecurity) {
        int result = socialSecurityService.update(socialSecurity);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("更新失败");
        }
    }

    // 删除社保信息
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        int result = socialSecurityService.delete(id);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("删除失败");
        }
    }

    // 搜索社保信息
    @GetMapping("/search")
    public Result<List<SocialSecurity>> search(@RequestParam String keyword) {
        List<SocialSecurity> socialSecurities = socialSecurityService.search(keyword);
        return Result.success(socialSecurities);
    }
}