package com.hupi.hrms.entity;

import lombok.Data;
import java.math.BigDecimal;

/**
 * 部门薪资统计实体类
 */
@Data
public class DepartmentSalaryStatistics {
    private String deptName;         // 部门名称
    private Integer employeeCount;   // 员工数量
    private BigDecimal avgSalary;    // 平均薪资
    private BigDecimal minSalary;    // 最低薪资
    private BigDecimal maxSalary;    // 最高薪资
    private BigDecimal totalSalary;  // 总薪资
    private Double percentage;       // 占比
}
