package com.hupi.hrms.entity;

import lombok.Data;
import java.util.Date;

/**
 * 奖罚登记实体类
 */
@Data
public class RewardPunish {
    private Integer rpId;        // 主键ID
    private Integer empId;       // 员工ID
    private Integer rpType;      // 类型（1-奖励，2-惩罚）
    private String rpReason;     // 奖罚原因
    private Double rpAmount;     // 金额（奖励为正，惩罚为负）
    private Date rpDate;         // 发生日期
    private String rpDesc;       // 描述
    private Integer createBy;    // 创建人
    private Date createTime;     // 创建时间
    private Date updateTime;     // 更新时间
    
    // 以下是为了兼容前端显示的额外字段
    private String empNo;        // 员工工号
    private String empName;      // 员工姓名
}