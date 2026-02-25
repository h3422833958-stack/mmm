package com.hupi.hrms.entity;

import lombok.Data;
import java.util.Date;

/**
 * 证书管理实体类
 */
@Data
public class Certificate {
    private Integer ecId;        // 证书ID
    private Integer empId;       // 员工ID
    private String empName;      // 员工姓名
    private String certName;     // 证书名称
    private String certNo;       // 证书编号
    private String certType;     // 证书类型
    private Date issueDate;      // 发证日期
    private Date expireDate;     // 有效期至（长期有效可为null）
    private String issuingAuth;  // 发证机构
    private String certPic;      // 证书图片路径
    private Date createTime;     // 创建时间
    private Date updateTime;     // 更新时间
}