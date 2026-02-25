package com.hupi.hrms.entity;

import lombok.Data;
import java.util.Date;

/**
 * 职工生日实体类
 */
@Data
public class EmployeeBirthday {
    private Integer empId;       // 员工ID
    private String empNo;        // 员工工号
    private String empName;      // 员工姓名
    private String department;   // 部门名称
    private String position;     // 职位名称
    private Date birthDate;      // 出生日期
    private String gender;       // 性别
    private String phone;        // 联系电话
    private String email;        // 电子邮箱
}