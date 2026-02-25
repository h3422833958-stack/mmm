package com.hupi.hrms.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 薪资统计实体类
 */
@Data
public class SalaryStatistics {
    private Integer empId;           // 员工ID
    private String empNo;            // 员工工号
    private String empName;          // 员工姓名
    private String deptName;         // 部门名称
    private String posName;          // 岗位名称
    private String gradeName;       // 薪酬级别名称
    private BigDecimal fixedSalary;  // 固定薪资
    private BigDecimal basicSalary;  // 基本工资
    private BigDecimal performanceSalary; // 绩效工资
    private BigDecimal allowance;   // 津贴
    private BigDecimal leaveDeduction; // 请假扣减
    private BigDecimal rewardAmount; // 奖励金额
    private BigDecimal punishAmount; // 处罚金额
    private BigDecimal actualSalary; // 实际应发薪资
    private String salaryMonth;      // 薪酬月份
    private Date salaryStartDate;   // 薪酬生效日期
    private Date salaryEndDate;     // 薪酬失效日期
    private Date createTime;        // 创建时间
    private Date updateTime;        // 更新时间
}
