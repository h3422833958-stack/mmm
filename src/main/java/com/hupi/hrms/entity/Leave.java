package com.hupi.hrms.entity;

import lombok.Data;
import java.util.Date;

/**
 * 请假管理实体类
 */
@Data
public class Leave {
    private Integer id;          // 主键ID
    private String empNo;        // 员工工号
    private String empName;      // 员工姓名
    private String leaveType;    // 请假类型（年假、病假、事假、产假、婚假等）
    private Date startDate;      // 开始日期
    private Date endDate;        // 结束日期
    private Double days;         // 请假天数
    private String reason;       // 请假原因
    private String status;       // 请假状态（pending-待审批，approved-已批准，rejected-已拒绝，cancelled-已取消）
    private String approver;     // 审批人
    private Date applyTime;      // 申请时间
    private Date approveTime;    // 审批时间
    private String remark;       // 备注
    private Date createTime;     // 创建时间
    private Date updateTime;     // 更新时间
}