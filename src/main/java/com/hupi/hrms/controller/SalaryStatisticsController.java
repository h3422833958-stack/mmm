package com.hupi.hrms.controller;

import com.hupi.hrms.common.Result;
import com.hupi.hrms.entity.SalaryStatistics;
import com.hupi.hrms.entity.SalaryGradeStatistics;
import com.hupi.hrms.entity.DepartmentSalaryStatistics;
import com.hupi.hrms.entity.SalarySummaryStatistics;
import com.hupi.hrms.service.SalaryStatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 薪资统计控制器
 */
@RestController
@RequestMapping("/api/salary-statistics")
@CrossOrigin
public class SalaryStatisticsController {

    @Autowired
    private SalaryStatisticsService salaryStatisticsService;

    /**
     * 获取薪资汇总统计
     * @param salaryMonth 薪资月份，格式：YYYYMM
     * @return 薪资汇总统计
     */
    @GetMapping("/summary")
    public Result<SalarySummaryStatistics> getSalarySummaryStatistics(@RequestParam(defaultValue = "") String salaryMonth) {
        try {
            // 如果没有指定月份，使用当前月份
            if (salaryMonth.isEmpty()) {
                salaryMonth = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMM"));
            }
            SalarySummaryStatistics statistics = salaryStatisticsService.getSalarySummaryStatistics(salaryMonth);
            return Result.success(statistics);
        } catch (Exception e) {
            return Result.error("获取薪资汇总统计失败：" + e.getMessage());
        }
    }

    /**
     * 获取薪资级别统计
     * @param salaryMonth 薪资月份，格式：YYYYMM
     * @return 薪资级别统计列表
     */
    @GetMapping("/grade")
    public Result<List<SalaryGradeStatistics>> getSalaryGradeStatistics(@RequestParam(defaultValue = "") String salaryMonth) {
        try {
            // 如果没有指定月份，使用当前月份
            if (salaryMonth.isEmpty()) {
                salaryMonth = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMM"));
            }
            List<SalaryGradeStatistics> statistics = salaryStatisticsService.getSalaryGradeStatistics(salaryMonth);
            return Result.success(statistics);
        } catch (Exception e) {
            return Result.error("获取薪资级别统计失败：" + e.getMessage());
        }
    }

    /**
     * 获取部门薪资统计
     * @param salaryMonth 薪资月份，格式：YYYYMM
     * @return 部门薪资统计列表
     */
    @GetMapping("/department")
    public Result<List<DepartmentSalaryStatistics>> getDepartmentSalaryStatistics(@RequestParam(defaultValue = "") String salaryMonth) {
        try {
            // 如果没有指定月份，使用当前月份
            if (salaryMonth.isEmpty()) {
                salaryMonth = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMM"));
            }
            List<DepartmentSalaryStatistics> statistics = salaryStatisticsService.getDepartmentSalaryStatistics(salaryMonth);
            return Result.success(statistics);
        } catch (Exception e) {
            return Result.error("获取部门薪资统计失败：" + e.getMessage());
        }
    }

    /**
     * 获取员工薪资详细统计
     * @param salaryMonth 薪资月份，格式：YYYYMM
     * @return 员工薪资详细统计列表
     */
    @GetMapping("/employee")
    public Result<List<SalaryStatistics>> getEmployeeSalaryStatistics(@RequestParam(defaultValue = "") String salaryMonth) {
        try {
            // 如果没有指定月份，使用当前月份
            if (salaryMonth.isEmpty()) {
                salaryMonth = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMM"));
            }
            List<SalaryStatistics> statistics = salaryStatisticsService.getEmployeeSalaryStatistics(salaryMonth);
            return Result.success(statistics);
        } catch (Exception e) {
            return Result.error("获取员工薪资详细统计失败：" + e.getMessage());
        }
    }

    /**
     * 获取薪资趋势统计（最近12个月）
     * @return 薪资趋势统计列表
     */
    @GetMapping("/trend")
    public Result<List<SalarySummaryStatistics>> getSalaryTrendStatistics() {
        try {
            List<SalarySummaryStatistics> statistics = salaryStatisticsService.getSalaryTrendStatistics();
            return Result.success(statistics);
        } catch (Exception e) {
            return Result.error("获取薪资趋势统计失败：" + e.getMessage());
        }
    }

    /**
     * 获取奖罚统计
     * @param salaryMonth 薪资月份，格式：YYYYMM
     * @return 奖罚统计列表
     */
    @GetMapping("/reward-punish")
    public Result<List<SalaryStatistics>> getRewardPunishStatistics(@RequestParam(defaultValue = "") String salaryMonth) {
        try {
            // 如果没有指定月份，使用当前月份
            if (salaryMonth.isEmpty()) {
                salaryMonth = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMM"));
            }
            List<SalaryStatistics> statistics = salaryStatisticsService.getRewardPunishStatistics(salaryMonth);
            return Result.success(statistics);
        } catch (Exception e) {
            return Result.error("获取奖罚统计失败：" + e.getMessage());
        }
    }
}
