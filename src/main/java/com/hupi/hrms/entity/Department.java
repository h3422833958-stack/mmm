// Department.java（部门实体类）
package com.hupi.hrms.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Department {
    private Integer deptId;      // 部门ID
    private String deptName;     // 部门名称
    private Integer parentId;    // 上级部门ID（默认0，无上级）
    private String deptDesc;     // 部门描述
    private Date createTime;     // 创建时间
    private Date updateTime;     // 更新时间
}

