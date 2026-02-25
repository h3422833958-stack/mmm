package com.hupi.hrms.controller;

import com.hupi.hrms.common.Result;
import com.hupi.hrms.entity.SalaryGrade;
import com.hupi.hrms.service.SalaryGradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/salary-grade")
@CrossOrigin
public class SalaryGradeController {

    @Autowired
    private SalaryGradeService salaryGradeService;

    // 获取所有薪酬级别
    @GetMapping
    public Result<List<SalaryGrade>> findAll() {
        return Result.success(salaryGradeService.findAll());
    }

    // 根据ID获取薪酬级别
    @GetMapping("/{id}")
    public Result<SalaryGrade> findById(@PathVariable Integer id) {
        SalaryGrade salaryGrade = salaryGradeService.findById(id);
        if (salaryGrade != null) {
            return Result.success(salaryGrade);
        } else {
            return Result.error("薪酬级别不存在");
        }
    }

    // 添加薪酬级别
    @PostMapping
    public Result<?> insert(@RequestBody SalaryGrade salaryGrade) {
        try {
            int result = salaryGradeService.insert(salaryGrade);
            return result > 0 ? Result.success() : Result.error("添加失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 更新薪酬级别
    @PutMapping
    public Result<?> update(@RequestBody SalaryGrade salaryGrade) {
        try {
            int result = salaryGradeService.update(salaryGrade);
            return result > 0 ? Result.success() : Result.error("更新失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 删除薪酬级别
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        int result = salaryGradeService.delete(id);
        return result > 0 ? Result.success() : Result.error("删除失败");
    }

    // 根据岗位ID获取薪酬级别
    @GetMapping("/by-pos/{posId}")
    public Result<List<SalaryGrade>> findByPosId(@PathVariable Integer posId) {
        return Result.success(salaryGradeService.findByPosId(posId));
    }
}