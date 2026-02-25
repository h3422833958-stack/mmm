package com.hupi.hrms.entity;

import lombok.Data;
import java.util.Date;

/**
 * 职工社保实体类
 */
@Data
public class SocialSecurity {
    private Integer id;          // 主键ID
    private Integer empId;       // 员工ID
    private String empNo;        // 员工工号
    private String empName;      // 员工姓名
    private String ssType;       // 社保类型
    private Date startDate;      // 开始日期
    private Date endDate;        // 结束日期
    private Double baseAmount;   // 缴费基数
    private Double companyRatio; // 公司缴纳比例
    private Double personalRatio; // 个人缴纳比例
    private Integer paymentStatus; // 缴费状态(1-正常,2-暂停,3-补缴)
    private Date createTime;     // 创建时间
    private Date updateTime;     // 更新时间
    private String remark;       // 备注
}