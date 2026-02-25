package com.hupi.hrms.controller;

import com.hupi.hrms.common.Result;
import com.hupi.hrms.entity.Intern;
import com.hupi.hrms.service.InternService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 实习生管理控制器
 */
@RestController
@RequestMapping("/api/intern")
@CrossOrigin
public class InternController {

    // 注入InternService
    @Autowired
    private InternService internService;

    // 获取所有实习生信息
    @GetMapping
    public Result<List<Intern>> findAll() {
        List<Intern> interns = internService.findAll();
        return Result.success(interns);
    }

    // 根据ID获取实习生信息
    @GetMapping("/{id}")
    public Result<Intern> findById(@PathVariable Integer id) {
        Intern intern = internService.findById(id);
        return Result.success(intern);
    }

    // 添加实习生信息
    @PostMapping
    public Result<?> insert(@RequestBody Intern intern) {
        int result = internService.insert(intern);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("添加失败");
        }
    }

    // 更新实习生信息
    @PutMapping
    public Result<?> update(@RequestBody Intern intern) {
        int result = internService.update(intern);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("更新失败");
        }
    }

    // 删除实习生信息
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        int result = internService.delete(id);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("删除失败");
        }
    }

    // 搜索实习生信息
    @GetMapping("/search")
    public Result<List<Intern>> search(@RequestParam String keyword) {
        List<Intern> interns = internService.search(keyword);
        return Result.success(interns);
    }
}