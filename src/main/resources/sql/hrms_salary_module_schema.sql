-- 薪酬级别表（salary_grade）
CREATE TABLE salary_grade (
                              grade_id INT AUTO_INCREMENT COMMENT '薪酬级别ID',
                              grade_name VARCHAR(50) NOT NULL COMMENT '薪酬级别名称（如：P1-初级、P2-中级）',
                              min_salary DECIMAL(10,2) NOT NULL COMMENT '该级别最低工资',
                              max_salary DECIMAL(10,2) NOT NULL COMMENT '该级别最高工资',
                              basic_ratio DECIMAL(5,2) DEFAULT 0.6 COMMENT '基本工资占比（如0.6代表基本工资=薪资*60%）',
                              performance_ratio DECIMAL(5,2) DEFAULT 0.3 COMMENT '绩效工资占比',
                              allowance_ratio DECIMAL(5,2) DEFAULT 0.1 COMMENT '津贴占比',
                              pos_id INT COMMENT '关联岗位ID（为空则表示该级别适用于多个岗位）',
                              grade_desc VARCHAR(200) COMMENT '级别说明（如：适用于3年以内工作经验的技术岗）',
                              create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
                              update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                              PRIMARY KEY (grade_id),
                              KEY fk_grade_pos (pos_id),
    -- 关联岗位表，岗位删除时该级别仍保留（避免历史薪酬数据失效）
                              CONSTRAINT fk_grade_pos FOREIGN KEY (pos_id) REFERENCES `position` (pos_id) ON DELETE SET NULL,
    -- 确保同一岗位的薪酬级别名称不重复
                              UNIQUE KEY uk_pos_grade (pos_id, grade_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT '薪酬级别表';

-- 插入初始薪酬级别数据（匹配现有岗位）
INSERT INTO salary_grade (grade_name, min_salary, max_salary, basic_ratio, performance_ratio, allowance_ratio, pos_id, grade_desc) VALUES
-- 技术岗级别
('P1-初级', 8000.00, 12000.00, 0.6, 0.3, 0.1, 4, '适用于前端开发工程师（1-2年经验）'),
('P2-中级', 12000.00, 18000.00, 0.6, 0.3, 0.1, 5, '适用于后端开发工程师（3-5年经验）'),
('P3-管理级', 18000.00, 25000.00, 0.5, 0.35, 0.15, 8, '适用于前端组组长（带团队经验）'),
-- 管理岗级别
('M1-部门经理', 25000.00, 35000.00, 0.5, 0.4, 0.1, 2, '适用于人事经理（5年以上管理经验）'),
('M2-高管级', 35000.00, 50000.00, 0.4, 0.45, 0.15, 1, '适用于总经理（公司核心管理岗）');

-- 员工薪酬关联表（employee_salary）
CREATE TABLE employee_salary (
                                 es_id INT AUTO_INCREMENT COMMENT '员工薪酬ID',
                                 emp_id INT NOT NULL COMMENT '员工ID（关联员工表）',
                                 grade_id INT COMMENT '薪酬级别ID（关联薪酬级别表，允许NULL，适配实习生等无级别场景）',
                                 fixed_salary DECIMAL(10,2) NOT NULL COMMENT '员工固定薪资（在对应级别薪资范围内）',
                                 basic_salary DECIMAL(10,2) NOT NULL COMMENT '基本工资（根据级别占比计算）',
                                 performance_salary DECIMAL(10,2) NOT NULL COMMENT '绩效工资（根据级别占比计算）',
                                 allowance DECIMAL(10,2) NOT NULL COMMENT '津贴（根据级别占比计算）',
                                 salary_start_date DATE NOT NULL COMMENT '该薪酬标准生效日期',
                                 salary_end_date DATE COMMENT '该薪酬标准失效日期（为空表示当前生效）',
                                 leave_deduction DECIMAL(10,2) DEFAULT 0.00 COMMENT '当月请假扣减金额（关联请假记录表计算）',
                                 reward_amount DECIMAL(10,2) DEFAULT 0.00 COMMENT '当月奖励金额（关联奖罚登记表）',
                                 punish_amount DECIMAL(10,2) DEFAULT 0.00 COMMENT '当月处罚金额（关联奖罚登记表）',
                                 actual_salary DECIMAL(10,2) DEFAULT 0.00 COMMENT '当月实际应发薪资（固定薪资+奖励-处罚-请假扣减）',
                                 salary_month VARCHAR(6) NOT NULL COMMENT '薪酬核算月份（格式：YYYYMM，如202405）',
                                 create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
                                 update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                 PRIMARY KEY (es_id),
    -- 关联员工表：员工删除时同步删除其薪酬记录
                                 KEY fk_es_emp (emp_id),
                                 CONSTRAINT fk_es_emp FOREIGN KEY (emp_id) REFERENCES employee (emp_id) ON DELETE CASCADE,
    -- 关联薪酬级别表：级别删除时将grade_id设为NULL（需grade_id允许NULL）
                                 KEY fk_es_grade (grade_id),
                                 CONSTRAINT fk_es_grade FOREIGN KEY (grade_id) REFERENCES salary_grade (grade_id) ON DELETE SET NULL,
    -- 确保同一员工同一月份只存在一条薪酬记录
                                 UNIQUE KEY uk_emp_month (emp_id, salary_month)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT '员工薪酬关联表（含薪酬核算）';

-- 插入初始员工薪酬数据（匹配现有员工，实习生grade_id为NULL）
INSERT INTO employee_salary (emp_id, grade_id, fixed_salary, basic_salary, performance_salary, allowance, salary_start_date, salary_month, leave_deduction, reward_amount, punish_amount, actual_salary) VALUES
-- 张三（总经理-M2级，2024年5月薪酬，无扣罚）
(1, 5, 40000.00, 16000.00, 18000.00, 6000.00, '2023-01-01', '202405', 0.00, 0.00, 0.00, 40000.00),
-- 王五（前端组组长-P3级，2024年5月薪酬：含年假扣减+项目奖励）
(3, 3, 22000.00, 11000.00, 7700.00, 3300.00, '2023-01-01', '202405', 1623.00, 2000.00, 0.00, 22377.00),
-- 吴九（实习生-无固定级别，grade_id为NULL）
(7, NULL, 6000.00, 4000.00, 1500.00, 500.00, '2024-01-15', '202405', 0.00, 0.00, 0.00, 6000.00);

-- 水电费登记表（utility_fee）
CREATE TABLE utility_fee (
                             uf_id INT AUTO_INCREMENT COMMENT '水电费记录ID',
                             emp_id INT NOT NULL COMMENT '员工ID（关联员工表）',
                             fee_month VARCHAR(6) NOT NULL COMMENT '费用月份（格式：YYYYMM，如202405）',
                             water_fee DECIMAL(8,2) DEFAULT 0.00 COMMENT '当月水费',
                             electricity_fee DECIMAL(8,2) DEFAULT 0.00 COMMENT '当月电费',
                             total_fee DECIMAL(8,2) NOT NULL COMMENT '当月水电费合计（水费+电费）',
                             payment_type TINYINT DEFAULT 1 COMMENT '缴费方式（1-薪资代扣，2-自行缴纳）',
                             payment_status TINYINT DEFAULT 0 COMMENT '缴费状态（0-未缴，1-已缴，2-已代扣）',
                             deduction_id INT COMMENT '关联薪酬代扣记录ID（关联员工薪酬表，代扣成功后赋值）',
                             remark VARCHAR(200) COMMENT '备注（如：本月空调使用频繁，电费偏高）',
                             create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
                             update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                             PRIMARY KEY (uf_id),
    -- 关联员工表：员工删除时同步删除其水电费记录
                             KEY fk_uf_emp (emp_id),
                             CONSTRAINT fk_uf_emp FOREIGN KEY (emp_id) REFERENCES employee (emp_id) ON DELETE CASCADE,
    -- 关联员工薪酬表：薪酬记录删除时，水电费记录仍保留（SET NULL）
                             KEY fk_uf_salary (deduction_id),
                             CONSTRAINT fk_uf_salary FOREIGN KEY (deduction_id) REFERENCES employee_salary (es_id) ON DELETE SET NULL,
    -- 确保同一员工同一月份只存在一条水电费记录
                             UNIQUE KEY uk_emp_fee_month (emp_id, fee_month)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT '员工水电费登记表';

-- 插入初始水电费数据（2024年5月数据，部分员工选择薪资代扣）
INSERT INTO utility_fee (emp_id, fee_month, water_fee, electricity_fee, total_fee, payment_type, payment_status, deduction_id, remark) VALUES
-- 张三（自行缴纳，已缴）
(1, '202509', 85.50, 210.30, 295.80, 2, 1, NULL, '家庭用水用电，自行通过支付宝缴纳'),
-- 王五（薪资代扣，已代扣，关联5月薪酬记录）
(3, '202509', 62.80, 156.20, 219.00, 1, 2, 2, '公司宿舍住宿，从5月薪资中代扣'),
-- 吴九（薪资代扣，未代扣，待核算）
(7, '202509', 45.00, 98.50, 143.50, 1, 0, NULL, '实习生宿舍，待5月薪资核算时代扣');

