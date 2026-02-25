package com.hupi.hrms.dto;

import lombok.Data;
import java.util.Date;

@Data
public class EmployeeTransferRequest {
    private Integer etId;
    private Integer empId;
    private Integer oldDeptId;
    private Integer newDeptId;
    private Integer oldPosId;
    private Integer newPosId;
    private String oldDeptName;
    private String newDeptName;
    private String oldPosName;
    private String newPosName;
    private String empName;
    private String empNo;
    private Date transferDate;
    private String transferReason;
    private Integer transferType;
    private String createBy; // 允许姓名/工号/数字字符串
    private Date createTime;
    private Date updateTime;
    private String remark;
}
