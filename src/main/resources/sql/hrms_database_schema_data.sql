

-- 创建数据库并指定字符集
CREATE DATABASE IF NOT EXISTS hupi 
DEFAULT CHARACTER SET utf8mb4 
DEFAULT COLLATE utf8mb4_unicode_ci;

USE hupi;

-- 部门表
CREATE TABLE department (
  dept_id INT AUTO_INCREMENT COMMENT '部门ID',
  dept_name VARCHAR(50) NOT NULL COMMENT '部门名称',
  parent_id INT COMMENT '上级部门ID',
  dept_desc VARCHAR(200) COMMENT '部门描述',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (dept_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT '部门信息表';

-- 岗位表（使用反引号处理关键字）
CREATE TABLE `position` (
  pos_id INT AUTO_INCREMENT COMMENT '岗位ID',
  pos_name VARCHAR(50) NOT NULL COMMENT '岗位名称',
  dept_id INT COMMENT '所属部门',
  pos_desc VARCHAR(200) COMMENT '岗位描述',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (pos_id),
  KEY fk_pos_dept (dept_id),
  CONSTRAINT fk_pos_dept FOREIGN KEY (dept_id) REFERENCES department (dept_id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT '岗位信息表';

-- 员工表
CREATE TABLE employee (
  emp_id INT AUTO_INCREMENT COMMENT '员工ID',
  emp_no VARCHAR(20) NOT NULL UNIQUE COMMENT '员工编号',
  emp_name VARCHAR(50) NOT NULL COMMENT '员工姓名',
  gender CHAR(1) COMMENT '性别(男/女)',
  birth_date DATE COMMENT '出生日期',
  id_card VARCHAR(18) UNIQUE COMMENT '身份证号',
  education VARCHAR(20) COMMENT '学历',
  hire_date DATE COMMENT '入职日期',
  leave_date DATE COMMENT '离职日期',
  dept_id INT COMMENT '所属部门',
  pos_id INT COMMENT '所属岗位',
  emp_type TINYINT COMMENT '员工类型(1-正式员工,2-实习生)',
  phone VARCHAR(20) COMMENT '联系电话',
  email VARCHAR(50) COMMENT '邮箱',
  address VARCHAR(200) COMMENT '住址',
  status TINYINT DEFAULT 1 COMMENT '状态(1-在职,2-离职,3-请假)',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (emp_id),
  KEY fk_emp_dept (dept_id),
  KEY fk_emp_pos (pos_id),
  CONSTRAINT fk_emp_dept FOREIGN KEY (dept_id) REFERENCES department (dept_id) ON DELETE SET NULL,
  CONSTRAINT fk_emp_pos FOREIGN KEY (pos_id) REFERENCES `position` (pos_id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT '员工信息表';

-- 员工社保表
CREATE TABLE social_security (
  ss_id INT AUTO_INCREMENT COMMENT '社保ID',
  emp_id INT NOT NULL COMMENT '员工ID',
  ss_type VARCHAR(20) NOT NULL COMMENT '社保类型',
  start_date DATE COMMENT '开始日期',
  end_date DATE COMMENT '结束日期',
  base_amount DECIMAL(10,2) COMMENT '缴费基数',
  company_ratio DECIMAL(5,2) COMMENT '公司缴纳比例',
  personal_ratio DECIMAL(5,2) COMMENT '个人缴纳比例',
  payment_status TINYINT DEFAULT 1 COMMENT '缴费状态(1-正常,2-暂停,3-补缴)',
  remark VARCHAR(200) COMMENT '备注',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (ss_id),
  KEY fk_ss_emp (emp_id),
  CONSTRAINT fk_ss_emp FOREIGN KEY (emp_id) REFERENCES employee (emp_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT '员工社保表';

-- 奖罚登记表
CREATE TABLE reward_punish (
  rp_id INT AUTO_INCREMENT COMMENT '奖罚ID',
  emp_id INT NOT NULL COMMENT '员工ID',
  rp_type TINYINT NOT NULL COMMENT '类型(1-奖励,2-处罚)',
  rp_reason VARCHAR(500) NOT NULL COMMENT '原因',
  rp_amount DECIMAL(10,2) COMMENT '金额',
  rp_date DATE NOT NULL COMMENT '日期',
  rp_desc VARCHAR(500) COMMENT '描述',
  create_by INT COMMENT '操作人',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (rp_id),
  KEY fk_rp_emp (emp_id),
  CONSTRAINT fk_rp_emp FOREIGN KEY (emp_id) REFERENCES employee (emp_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT '奖罚登记表';

-- 员工调动表
CREATE TABLE employee_transfer (
  et_id INT AUTO_INCREMENT COMMENT '调动ID',
  emp_id INT NOT NULL COMMENT '员工ID',
  old_dept_id INT COMMENT '原部门',
  new_dept_id INT NOT NULL COMMENT '新部门',
  old_pos_id INT COMMENT '原岗位',
  new_pos_id INT NOT NULL COMMENT '新岗位',
  transfer_date DATE NOT NULL COMMENT '调动日期',
  transfer_reason VARCHAR(500) COMMENT '调动原因',
  transfer_type TINYINT COMMENT '调动类型(1-内部调动,2-晋升,3-降职,4-轮岗)',
  create_by INT COMMENT '操作人',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (et_id),
  KEY fk_et_emp (emp_id),
  KEY fk_et_old_dept (old_dept_id),
  KEY fk_et_new_dept (new_dept_id),
  KEY fk_et_old_pos (old_pos_id),
  KEY fk_et_new_pos (new_pos_id),
  CONSTRAINT fk_et_emp FOREIGN KEY (emp_id) REFERENCES employee (emp_id) ON DELETE CASCADE,
  CONSTRAINT fk_et_old_dept FOREIGN KEY (old_dept_id) REFERENCES department (dept_id) ON DELETE SET NULL,
  CONSTRAINT fk_et_new_dept FOREIGN KEY (new_dept_id) REFERENCES department (dept_id) ON DELETE RESTRICT,
  CONSTRAINT fk_et_old_pos FOREIGN KEY (old_pos_id) REFERENCES `position` (pos_id) ON DELETE SET NULL,
  CONSTRAINT fk_et_new_pos FOREIGN KEY (new_pos_id) REFERENCES `position` (pos_id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT '员工调动表';

-- 员工证书表
CREATE TABLE employee_certificate (
  ec_id INT AUTO_INCREMENT COMMENT '证书ID',
  emp_id INT NOT NULL COMMENT '员工ID',
  cert_name VARCHAR(100) NOT NULL COMMENT '证书名称',
  cert_no VARCHAR(50) COMMENT '证书编号',
  issue_date DATE NOT NULL COMMENT '发证日期',
  expire_date DATE COMMENT '过期日期',
  issuing_auth VARCHAR(100) COMMENT '发证机构',
  cert_type VARCHAR(50) COMMENT '证书类型',
  cert_pic VARCHAR(200) COMMENT '证书图片路径',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (ec_id),
  KEY fk_ec_emp (emp_id),
  CONSTRAINT fk_ec_emp FOREIGN KEY (emp_id) REFERENCES employee (emp_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT '员工证书表';

-- 请假记录表
CREATE TABLE leave_record (
  lr_id INT AUTO_INCREMENT COMMENT '请假ID',
  emp_id INT NOT NULL COMMENT '员工ID',
  leave_type VARCHAR(20) NOT NULL COMMENT '请假类型(事假/病假/年假等)',
  start_time DATETIME NOT NULL COMMENT '开始时间',
  end_time DATETIME NOT NULL COMMENT '结束时间',
  leave_days DECIMAL(5,1) NOT NULL COMMENT '请假天数',
  reason VARCHAR(500) COMMENT '请假原因',
  status TINYINT DEFAULT 0 COMMENT '状态(0-申请中,1-批准,2-拒绝)',
  approve_by INT COMMENT '审批人',
  approve_time DATETIME COMMENT '审批时间',
  approve_remark VARCHAR(500) COMMENT '审批意见',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (lr_id),
  KEY fk_lr_emp (emp_id),
  CONSTRAINT fk_lr_emp FOREIGN KEY (emp_id) REFERENCES employee (emp_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT '请假记录表';

-- 初始数据插入
INSERT INTO department (dept_name, parent_id, dept_desc) VALUES 
('总经办', 0, '公司最高管理部门'),
('人力资源部', 0, '负责人员招聘、培训、薪酬等'),
('技术部', 0, '负责产品研发和技术支持'),
('市场部', 0, '负责市场推广和销售');

INSERT INTO `position` (pos_name, dept_id, pos_desc) VALUES 
('总经理', 1, '公司最高负责人'),
('人事经理', 2, '人力资源部负责人'),
('招聘专员', 2, '负责人员招聘工作'),
('前端开发工程师', 3, '负责前端开发'),
('后端开发工程师', 3, '负责后端开发'),
('市场经理', 4, '市场部负责人'),
('销售代表', 4, '负责产品销售');

INSERT INTO employee (emp_no, emp_name, gender, birth_date, id_card, education, hire_date, dept_id, pos_id, emp_type, phone, email, status) VALUES 
('EMP001', '张三', '男', '1980-05-15', '110101198005151234', '本科', '2010-03-01', 1, 1, 1, '13800138001', 'zhang@example.com', 1),
('EMP002', '李四', '女', '1985-08-20', '310101198508205678', '硕士', '2015-07-01', 2, 2, 1, '13900139002', 'li@example.com', 1),
('EMP003', '王五', '男', '1990-03-10', '440101199003109012', '本科', '2020-01-15', 3, 4, 1, '13700137003', 'wang@example.com', 1);

-- 1. 补充部门表数据（新增子部门，完善部门层级）
INSERT INTO department (dept_name, parent_id, dept_desc) VALUES 
('技术部-前端组', 3, '负责Web前端与移动端界面开发'),
('技术部-后端组', 3, '负责服务器开发与数据库维护'),
('市场部-华东区域', 4, '负责华东地区市场推广与销售'),
('人力资源部-招聘组', 2, '专项负责全国岗位招聘工作');

-- 2. 补充岗位表数据（新增子部门对应岗位）
INSERT INTO `position` (pos_name, dept_id, pos_desc) VALUES 
('前端组组长', 5, '负责前端组人员管理与任务分配'),
('后端组组长', 6, '负责后端组技术架构设计与开发管控'),
('华东区域销售主管', 7, '负责华东区域销售团队管理'),
('招聘组专员', 8, '负责简历筛选与面试安排');

-- 3. 补充员工表数据（新增不同类型员工，覆盖离职、请假状态）
INSERT INTO employee (emp_no, emp_name, gender, birth_date, id_card, education, hire_date, leave_date, dept_id, pos_id, emp_type, phone, email, address, status) VALUES 
-- 在职-正式员工（子部门岗位）
('EMP004', '赵六', '男', '1992-11-05', '120101199211053456', '本科', '2021-06-01', NULL, 5, 8, 1, '13600136004', 'zhao@example.com', '上海市浦东新区XX路', 1),
('EMP005', '孙七', '女', '1995-02-18', '330101199502186789', '硕士', '2022-03-10', NULL, 6, 9, 1, '13500135005', 'sun@example.com', '杭州市西湖区XX路', 1),
-- 离职员工
('EMP006', '周八', '男', '1988-07-23', '420101198807239012', '本科', '2018-09-01', '2023-12-31', 7, 10, 1, '13400134006', 'zhou@example.com', '南京市秦淮区XX路', 2),
-- 请假员工（实习生）
('EMP007', '吴九', '女', '2002-05-30', '510101200205302345', '大专', '2024-01-15', NULL, 8, 11, 2, '13300133007', 'wu@example.com', '成都市锦江区XX路', 3);

-- 4. 员工社保表数据（覆盖不同社保类型与缴费状态）
INSERT INTO social_security (emp_id, ss_type, start_date, end_date, base_amount, company_ratio, personal_ratio, payment_status, remark) VALUES 
-- EMP001（张三-总经理）- 五险一金（正常缴费）
(1, '养老保险', '2010-03-01', NULL, 15000.00, 16.00, 8.00, 1, '按最高基数缴纳'),
(1, '医疗保险', '2010-03-01', NULL, 15000.00, 9.50, 2.00, 1, '含大病医疗'),
-- EMP003（王五-前端开发）- 社保暂停（离职后恢复）
(3, '失业保险', '2020-01-15', '2023-05-31', 12000.00, 0.50, 0.50, 2, '2023年6月因离职暂停'),
(3, '工伤保险', '2023-07-01', NULL, 12000.00, 0.20, 0.00, 1, '2023年7月复职后重启'),
-- EMP007（吴九-实习生）- 仅缴纳工伤保险
(7, '工伤保险', '2024-01-15', NULL, 6000.00, 0.20, 0.00, 1, '实习生仅缴纳工伤险');

-- 5. 奖罚登记表数据（覆盖奖励、处罚类型）
INSERT INTO reward_punish (emp_id, rp_type, rp_reason, rp_amount, rp_date, rp_desc, create_by) VALUES 
-- 奖励（优秀员工、项目奖金）
(1, 1, '2023年度优秀管理者', 5000.00, '2023-12-25', '带领公司完成年度目标，授予优秀管理者称号', 1),
(3, 1, '前端项目提前交付', 2000.00, '2024-03-10', '负责的XX项目提前10天交付，质量达标', 5),
-- 处罚（迟到、工作失误）
(6, 2, '月度累计迟到3次', 200.00, '2023-11-30', '违反公司考勤制度，按规定扣罚', 2),
(4, 2, '代码提交未走审核流程', 500.00, '2024-01-15', '导致线上bug，扣罚当月绩效', 8);

-- 6. 员工调动表数据（覆盖内部调动、晋升、轮岗类型）
INSERT INTO employee_transfer (emp_id, old_dept_id, new_dept_id, old_pos_id, new_pos_id, transfer_date, transfer_reason, transfer_type, create_by) VALUES 
-- 晋升（前端开发→前端组组长）
(3, 3, 5, 4, 8, '2023-01-01', '工作表现突出，晋升为前端组组长', 2, 1),
-- 内部调动（销售代表→区域主管）
(5, 4, 7, 7, 10, '2024-02-10', '华东区域业务扩张，调任区域主管', 1, 6),
-- 轮岗（招聘专员→人事经理助理）
(7, 8, 2, 11, 2, '2024-04-01', '跨岗位学习，轮岗至人事经理助理', 4, 2);

-- 7. 员工证书表数据（覆盖不同证书类型与有效期）
INSERT INTO employee_certificate (emp_id, cert_name, cert_no, issue_date, expire_date, issuing_auth, cert_type, cert_pic) VALUES 
-- 技术证书（前端、后端）
(3, 'Web前端高级工程师认证', 'FE20220510001', '2022-05-10', '2027-05-09', '中国电子技术标准化研究院', '职业技能证书', '/cert/fe_20220510_001.jpg'),
(5, '数据库系统工程师（中级）', 'DB20211120005', '2021-11-20', '2026-11-19', '工业和信息化部教育与考试中心', '职称证书', '/cert/db_20211120_005.jpg'),
-- 管理证书
(1, '企业高级管理师', 'MGT20190305008', '2019-03-05', NULL, '中国管理科学研究院', '职业资格证书', '/cert/mgt_20190305_008.jpg'),
-- 语言证书
(4, '英语六级证书', 'CET620190615123', '2019-06-15', NULL, '全国大学英语四、六级考试委员会', '语言能力证书', '/cert/cet6_20190615_123.jpg');

-- 8. 请假记录表数据（覆盖不同请假类型与审批状态）
INSERT INTO leave_record (emp_id, leave_type, start_time, end_time, leave_days, reason, status, approve_by, approve_time, approve_remark) VALUES 
-- 年假（已批准）
(3, '年假', '2024-01-20 09:00:00', '2024-01-26 18:00:00', 5.0, '春节前返乡探亲', 1, 8, '2024-01-15 14:30:00', '同意请假，假期期间工作已交接'),
-- 病假（已批准，含半天数）
(5, '病假', '2024-03-05 09:00:00', '2024-03-06 12:00:00', 1.5, '急性肠胃炎就医', 1, 9, '2024-03-04 16:10:00', '同意病假，需提供就医证明'),
-- 事假（申请中）
(4, '事假', '2024-05-10 09:00:00', '2024-05-12 18:00:00', 3.0, '家中装修需监工', 0, 8, NULL, NULL),
-- 事假（已拒绝）
(7, '事假', '2024-04-20 09:00:00', '2024-04-22 18:00:00', 3.0, '朋友婚礼', 2, 2, '2024-04-18 10:20:00', '当前招聘旺季，暂不同意请假，可调整时间');
