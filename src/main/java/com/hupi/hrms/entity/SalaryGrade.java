package com.hupi.hrms.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class SalaryGrade {
    private Integer gradeId;        // 薪酬级别ID
    private String gradeName;       // 薪酬级别名称
    private BigDecimal minSalary;   // 该级别最低工资
    private BigDecimal maxSalary;   // 该级别最高工资
    private BigDecimal basicRatio;  // 基本工资占比
    private BigDecimal performanceRatio;  // 绩效工资占比
    private BigDecimal allowanceRatio;    // 津贴占比
    private Integer posId;          // 关联岗位ID
    private String gradeDesc;       // 级别说明
    private Date createTime;        // 创建时间
    private Date updateTime;        // 更新时间
    
    // 关联字段，用于前端显示岗位名称
    private String posName;
}