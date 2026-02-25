package com.hupi.hrms.mapper;

import com.hupi.hrms.entity.SalaryStatistics;
import com.hupi.hrms.entity.SalaryGradeStatistics;
import com.hupi.hrms.entity.DepartmentSalaryStatistics;
import com.hupi.hrms.entity.SalarySummaryStatistics;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 薪资统计Mapper接口
 */
@Mapper
public interface SalaryStatisticsMapper {
    
    /**
     * 获取薪资汇总统计
     * @param salaryMonth 薪资月份
     * @return 薪资汇总统计
     */
    SalarySummaryStatistics getSalarySummaryStatistics(@Param("salaryMonth") String salaryMonth);
    
    /**
     * 获取薪资级别统计
     * @param salaryMonth 薪资月份
     * @return 薪资级别统计列表
     */
    List<SalaryGradeStatistics> getSalaryGradeStatistics(@Param("salaryMonth") String salaryMonth);
    
    /**
     * 获取部门薪资统计
     * @param salaryMonth 薪资月份
     * @return 部门薪资统计列表
     */
    List<DepartmentSalaryStatistics> getDepartmentSalaryStatistics(@Param("salaryMonth") String salaryMonth);
    
    /**
     * 获取员工薪资详细统计
     * @param salaryMonth 薪资月份
     * @return 员工薪资详细统计列表
     */
    List<SalaryStatistics> getEmployeeSalaryStatistics(@Param("salaryMonth") String salaryMonth);
    
    /**
     * 获取薪资趋势统计（最近12个月）
     * @return 薪资趋势统计列表
     */
    List<SalarySummaryStatistics> getSalaryTrendStatistics();
    
    /**
     * 获取奖罚统计
     * @param salaryMonth 薪资月份
     * @return 奖罚统计列表
     */
    List<SalaryStatistics> getRewardPunishStatistics(@Param("salaryMonth") String salaryMonth);
}
