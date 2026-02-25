package com.hupi.hrms.entity;

import lombok.Data;
import java.util.Date;

// @Data：Lombok注解，自动生成get/set方法、toString方法等
@Data
public class Employee {
    private Integer empId;       // 员工ID（对应表中emp_id）
    private String empNo;        // 员工编号
    private String empName;      // 员工姓名
    private String gender;       // 性别（男/女）
    private Date birthDate;      // 出生日期
    private String idCard;       // 身份证号
    private String education;    // 学历（如本科、大专）
    private Date hireDate;       // 入职日期
    private Date leaveDate;      // 离职日期（在职为null）
    private Integer deptId;      // 所属部门ID（关联department表）
    private Integer posId;       // 所属岗位ID（关联position表）
    private Integer empType;     // 员工类型（1-正式员工，2-实习生）
    private String phone;        // 联系电话
    private String email;        // 电子邮箱
    private String address;      // 居住地址
    private Integer status;      // 状态（1-在职，2-离职，3-请假）
    private Date createTime;     // 数据创建时间
    private Date updateTime;     // 数据更新时间

    // 关联字段（表中没有，用于前端显示部门/岗位名称，不用存数据库）
    private String deptName;     // 部门名称
    private String posName;      // 岗位名称
}