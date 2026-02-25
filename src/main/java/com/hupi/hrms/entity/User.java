package com.hupi.hrms.entity;

import lombok.Data;
import java.util.Date;

// @Data：Lombok注解，自动生成get/set方法、toString方法等
@Data
public class User {
    private Integer id;           // 用户ID
    private String username;      // 用户名
    private String password;      // 密码
    private String nickname;      // 用户昵称
    private String email;         // 电子邮箱
    private String phone;         // 联系电话
    private String avatar;        // 头像路径
    private Integer status;       // 状态（1-启用，0-禁用）
    private Date createTime;      // 创建时间
    private Date updateTime;      // 更新时间
    private Date lastLoginTime;   // 最后登录时间
    private String remark;        // 备注信息
}