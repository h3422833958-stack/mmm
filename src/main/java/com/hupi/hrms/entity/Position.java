// Position.java（岗位实体类）
package com.hupi.hrms.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Position {
    private Integer posId;       // 岗位ID
    private String posName;      // 岗位名称
    private Integer deptId;      // 所属部门ID
    private String posDesc;      // 岗位描述
    private Date createTime;     // 创建时间
    private Date updateTime;     // 更新时间
}