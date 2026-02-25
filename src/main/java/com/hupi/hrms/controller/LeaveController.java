package com.hupi.hrms.controller;

import com.hupi.hrms.common.Result;
import com.hupi.hrms.entity.Leave;
import com.hupi.hrms.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 请假管理控制器
 */
@RestController
@RequestMapping("/api/leave")
@CrossOrigin
public class LeaveController {

    // 注入LeaveService
    @Autowired
    private LeaveService leaveService;

    // 获取所有请假记录
    @GetMapping
    public Result<List<Leave>> findAll() {
        List<Leave> leaves = leaveService.findAll();
        return Result.success(leaves);
    }

    // 根据ID获取请假记录
    @GetMapping("/{id}")
    public Result<Leave> findById(@PathVariable Integer id) {
        Leave leave = leaveService.findById(id);
        return Result.success(leave);
    }

    // 添加请假记录
    @PostMapping
    public Result<?> insert(@RequestBody Leave leave) {
        int result = leaveService.insert(leave);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("添加失败");
        }
    }

    // 更新请假记录
    @PutMapping
    public Result<?> update(@RequestBody Leave leave) {
        int result = leaveService.update(leave);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("更新失败");
        }
    }

    // 删除请假记录
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        int result = leaveService.delete(id);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("删除失败");
        }
    }

    // 搜索请假记录
    @GetMapping("/search")
    public Result<List<Leave>> search(@RequestParam String keyword, @RequestParam(required = false) String status) {
        Map<String, Object> params = new HashMap<>();
        params.put("keyword", keyword);
        params.put("status", status);
        List<Leave> leaves = leaveService.search(params);
        return Result.success(leaves);
    }
}