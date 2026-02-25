// DepartmentController.java
package com.hupi.hrms.controller;

import com.hupi.hrms.common.Result;
import com.hupi.hrms.entity.Department;
import com.hupi.hrms.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/department")
@CrossOrigin
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    // 获取所有部门
    @GetMapping
    public Result<List<Department>> findAll() {
        return Result.success(departmentService.findAll());
    }

    // 根据ID获取部门
    @GetMapping("/{id}")
    public Result<Department> findById(@PathVariable Integer id) {
        Department department = departmentService.findById(id);
        if (department != null) {
            return Result.success(department);
        } else {
            return Result.error("部门不存在");
        }
    }

    // 添加部门
    @PostMapping
    public Result<?> insert(@RequestBody Department department) {
        int result = departmentService.insert(department);
        return result > 0 ? Result.success() : Result.error("添加失败");
    }

    // 更新部门
    @PutMapping
    public Result<?> update(@RequestBody Department department) {
        int result = departmentService.update(department);
        return result > 0 ? Result.success() : Result.error("更新失败");
    }

    // 删除部门
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        int result = departmentService.delete(id);
        return result > 0 ? Result.success() : Result.error("删除失败");
    }
}
