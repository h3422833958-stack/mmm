package com.hupi.hrms.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class UtilityFee {
    private Integer ufId;           // 水电费记录ID
    private Integer empId;          // 员工ID
    private String feeMonth;        // 费用月份（格式：YYYYMM）
    private BigDecimal waterFee;    // 当月水费
    private BigDecimal electricityFee;  // 当月电费
    private BigDecimal totalFee;    // 当月水电费合计
    private Integer paymentType;    // 缴费方式（1-薪资代扣，2-自行缴纳）
    private Integer paymentStatus;  // 缴费状态（0-未缴，1-已缴，2-已代扣）
    private Integer deductionId;    // 关联薪酬代扣记录ID
    private String remark;          // 备注
    private Date createTime;        // 创建时间
    private Date updateTime;        // 更新时间
    
    // 关联字段，用于前端显示员工信息
    private String empName;
    private String empNo;
}