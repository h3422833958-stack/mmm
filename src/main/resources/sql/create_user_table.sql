USE hupi;
-- 创建用户表，用于人事管理系统登录功能
CREATE TABLE IF NOT EXISTS sys_user (
                                        id              INT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
                                        username        VARCHAR(50)  NOT NULL UNIQUE COMMENT '用户名',
                                        password        VARCHAR(100) NOT NULL COMMENT '密码（加密存储）',
                                        nickname        VARCHAR(50) COMMENT '用户昵称',
                                        email           VARCHAR(100) COMMENT '电子邮箱',
                                        phone           VARCHAR(20) COMMENT '联系电话',
                                        avatar          VARCHAR(255) COMMENT '头像路径',
                                        status          INT      DEFAULT 1 COMMENT '状态（1-启用，0-禁用）',
                                        create_time     DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                        update_time     DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                        last_login_time DATETIME COMMENT '最后登录时间',
                                        remark          VARCHAR(255) COMMENT '备注信息'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
    COMMENT = '系统用户表';

-- 插入管理员用户数据（密码：admin123）
-- 注意：生产环境请使用强密码并确保安全
INSERT INTO sys_user (
    username,
    password,
    nickname,
    email,
    status,
    remark
) VALUES (
             'admin',
             '0192023a7bbd73250516f069df18b500',
             '管理员',
             'admin@example.com',
             1,
             '系统管理员'
         );

-- 查询用户表结构
DESC sys_user;

-- 查询初始用户数据
SELECT * FROM sys_user;
