package com.hupi.hrms.controller;

import com.hupi.hrms.common.Result;
import com.hupi.hrms.entity.UtilityFee;
import com.hupi.hrms.service.UtilityFeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/utility-fee")
@CrossOrigin
public class UtilityFeeController {

    @Autowired
    private UtilityFeeService utilityFeeService;

    // 获取所有水电费记录（支持分页和搜索）
    @GetMapping
    public Result<?> findAll(@RequestParam(required = false) Integer pageNum, 
                            @RequestParam(required = false) Integer pageSize, 
                            @RequestParam(required = false) Integer empId, 
                            @RequestParam(required = false) String month, 
                            @RequestParam(required = false) Integer paymentStatus) {
        // 这里简单返回所有数据，实际项目中应该实现分页和搜索逻辑
        List<UtilityFee> utilityFees = utilityFeeService.findAll();
        
        // 模拟分页数据结构，以便前端能正确显示
        Map<String, Object> result = new HashMap<>();
        result.put("list", utilityFees);
        result.put("total", utilityFees.size());
        result.put("pageNum", pageNum != null ? pageNum : 1);
        result.put("pageSize", pageSize != null ? pageSize : 10);
        
        return Result.success(result);
    }

    // 根据ID获取水电费记录
    @GetMapping("/{id}")
    public Result<UtilityFee> findById(@PathVariable Integer id) {
        UtilityFee utilityFee = utilityFeeService.findById(id);
        if (utilityFee != null) {
            return Result.success(utilityFee);
        } else {
            return Result.error("水电费记录不存在");
        }
    }

    // 添加水电费记录
    @PostMapping
    public Result<?> insert(@RequestBody UtilityFee utilityFee) {
        try {
            int result = utilityFeeService.insert(utilityFee);
            return result > 0 ? Result.success() : Result.error("添加失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 更新水电费记录
    @PutMapping
    public Result<?> update(@RequestBody UtilityFee utilityFee) {
        try {
            int result = utilityFeeService.update(utilityFee);
            return result > 0 ? Result.success() : Result.error("更新失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 删除水电费记录
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        int result = utilityFeeService.delete(id);
        return result > 0 ? Result.success() : Result.error("删除失败");
    }

    // 根据员工ID获取水电费记录
    @GetMapping("/by-emp/{empId}")
    public Result<List<UtilityFee>> findByEmpId(@PathVariable Integer empId) {
        return Result.success(utilityFeeService.findByEmpId(empId));
    }

    // 根据月份获取水电费记录
    @GetMapping("/by-month/{feeMonth}")
    public Result<List<UtilityFee>> findByMonth(@PathVariable String feeMonth) {
        return Result.success(utilityFeeService.findByMonth(feeMonth));
    }

    // 更新缴费状态
    @PutMapping("/update-status")
    public Result<?> updatePaymentStatus(@RequestParam Integer ufId, @RequestParam Integer paymentStatus, @RequestParam(required = false) Integer deductionId) {
        int result = utilityFeeService.updatePaymentStatus(ufId, paymentStatus, deductionId);
        return result > 0 ? Result.success() : Result.error("更新失败");
    }
}