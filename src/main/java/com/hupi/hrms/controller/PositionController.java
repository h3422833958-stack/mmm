
package com.hupi.hrms.controller;

import com.hupi.hrms.common.Result;
import com.hupi.hrms.entity.Position;
import com.hupi.hrms.service.PositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/position")
@CrossOrigin
public class PositionController {
    @Autowired
    private PositionService positionService;

    // 获取所有岗位
    @GetMapping
    public Result<List<Position>> findAll() {
        return Result.success(positionService.findAll());
    }

    // 根据ID获取岗位
    @GetMapping("/{id}")
    public Result<Position> findById(@PathVariable Integer id) {
        Position position = positionService.findById(id);
        if (position != null) {
            return Result.success(position);
        } else {
            return Result.error("岗位不存在");
        }
    }

    // 根据部门ID获取岗位
    @GetMapping("/byDept/{deptId}")
    public Result<List<Position>> findByDeptId(@PathVariable Integer deptId) {
        return Result.success(positionService.findByDeptId(deptId));
    }

    // 添加岗位
    @PostMapping
    public Result<?> insert(@RequestBody Position position) {
        int result = positionService.insert(position);
        return result > 0 ? Result.success() : Result.error("添加失败");
    }

    // 更新岗位
    @PutMapping
    public Result<?> update(@RequestBody Position position) {
        int result = positionService.update(position);
        return result > 0 ? Result.success() : Result.error("更新失败");
    }

    // 删除岗位
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        int result = positionService.delete(id);
        return result > 0 ? Result.success() : Result.error("删除失败");
    }
}