package com.hupi.hrms.entity;

import lombok.Data;
import java.math.BigDecimal;

/**
 * 薪资级别统计实体类
 */
@Data
public class SalaryGradeStatistics {
    private String gradeName;       // 薪酬级别名称
    private Integer employeeCount;  // 该级别员工数量
    private BigDecimal avgSalary;   // 平均薪资
    private BigDecimal minSalary;    // 最低薪资
    private BigDecimal maxSalary;    // 最高薪资
    private BigDecimal totalSalary; // 总薪资
    private Double percentage;      // 占比
}
