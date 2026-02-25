package com.hupi.hrms.entity;

import lombok.Data;
import java.math.BigDecimal;

/**
 * 薪资汇总统计实体类
 */
@Data
public class SalarySummaryStatistics {
    private Integer totalEmployees;     // 总员工数
    private BigDecimal totalSalary;     // 总薪资
    private BigDecimal avgSalary;       // 平均薪资
    private BigDecimal minSalary;       // 最低薪资
    private BigDecimal maxSalary;       // 最高薪资
    private BigDecimal totalReward;     // 总奖励金额
    private BigDecimal totalPunish;     // 总处罚金额
    private BigDecimal totalLeaveDeduction; // 总请假扣减
    private String salaryMonth;         // 统计月份
}
