package com.hupi.hrms.entity;

import lombok.Data;
import java.util.Date;

/**
 * 职工调动实体类
 */
@Data
public class EmployeeTransfer {
    private Integer etId;        // 调动ID
    private Integer empId;       // 员工ID
    private Integer oldDeptId;   // 原部门ID
    private Integer newDeptId;   // 新部门ID
    private Integer oldPosId;    // 原岗位ID
    private Integer newPosId;    // 新岗位ID
    private String oldDeptName;  // 原部门名称
    private String newDeptName;  // 新部门名称
    private String oldPosName;   // 原岗位名称
    private String newPosName;   // 新岗位名称
    private String empName;      // 员工姓名
    private String empNo;        // 员工工号
    private Date transferDate;   // 调动日期
    private String transferReason; // 调动原因
    private Integer transferType; // 调动类型(1-内部调动,2-晋升,3-降职,4-轮岗)
    private Integer createBy;    // 操作人
    private Date createTime;     // 创建时间
    private Date updateTime;     // 更新时间
    private String remark;       // 备注
}