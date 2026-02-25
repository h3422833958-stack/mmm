package com.hupi.hrms.entity;

import lombok.Data;
import java.util.Date;

/**
 * 实习生管理实体类
 */
@Data
public class Intern {
    private Integer id;          // 主键ID
    private String studentId;    // 学号
    private String internName;   // 实习生姓名
    private String gender;       // 性别
    private String department;   // 实习部门
    private String supervisor;   // 导师姓名
    private Date startDate;      // 开始日期
    private Date endDate;        // 结束日期
    private String status;       // 状态（ongoing-实习中，completed-已结束，regular-已转正）
    private String school;       // 毕业院校
    private String major;        // 专业
    private String expectedSalary; // 期望薪资
    private String phone;        // 联系电话
    private String email;        // 电子邮箱
    private Date createTime;     // 创建时间
    private Date updateTime;     // 更新时间
}