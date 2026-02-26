# HRMS 后端系统

## 项目简介
人力资源管理系统（HRMS）后端是基于Spring Boot框架开发的RESTful API服务，为前端系统提供数据支持和业务逻辑处理.

## 技术栈
- **后端框架**: Spring Boot 2.6.13
- **ORM框架**: MyBatis 2.2.2
- **数据库**: MySQL
- **编程语言**: Java 1.8
- **构建工具**: Maven

## 环境要求
- JDK 1.8 或更高版本
- Maven 3.6.0 或更高版本
- MySQL 5.7 或更高版本

## 安装和运行步骤

### 1. 克隆项目
```bash
# 克隆项目到本地
```

### 2. 配置数据库
- 创建MySQL数据库：
  ```sql
  CREATE DATABASE hupi;
  ```
- 修改 `src/main/resources/application.properties` 文件中的数据库配置：
  ```properties
  spring.datasource.url=jdbc:mysql://localhost:3306/hupi
  spring.datasource.username=root
  spring.datasource.password=123456
  ```

### 3. 初始化数据库表结构和数据
项目提供了完整的SQL脚本用于初始化数据库，位于 `src/main/resources/sql/` 文件夹下：
- `hrms_database_schema_data.sql` - 创建整个数据库和主要表结构（部门表、岗位表、员工表等）
- `hrms_salary_module_schema.sql` - 创建薪资模块相关表结构和初始数据
- `create_user_table.sql` - 创建用户表并插入管理员用户数据

可以使用MySQL客户端（如MySQL Workbench、Navicat等）或命令行工具执行这些SQL脚本。

**管理员默认账号：**
- 用户名：admin
- 密码：admin123

> 注意：生产环境请务必修改默认密码并确保安全。

### 4. 构建项目
```bash
cd hrms-backend
mvn clean install
```

### 5. 运行项目
```bash
# 方式一：使用Maven运行
mvn spring-boot:run

# 方式二：运行生成的jar包
java -jar target/hrms-backend-0.0.1-SNAPSHOT.jar
```

## 项目结构
```
src/main/
├── java/com/hupi/hrms/      # Java源码目录
│   ├── controller/          # 控制器层，处理HTTP请求
│   ├── service/             # 服务层，包含业务逻辑
│   ├── mapper/              # MyBatis映射器，操作数据库
│   ├── entity/              # 实体类，对应数据库表
│   ├── common/              # 公共类，如Result结果封装
│   └── HrmsBackendApplication.java # 应用启动类
└── resources/               # 资源文件目录
    ├── application.properties # 应用配置文件
    └── mapper/              # MyBatis XML映射文件
```

## 主要功能模块
- **员工管理**: 员工信息的增删改查、搜索、统计等
- **用户管理**: 系统用户的管理，包括登录、注册、权限控制等
- **社保管理**: 员工社保信息的管理
- **薪资管理**: 薪资级别、薪资统计等功能
- **请假管理**: 员工请假记录的管理
- **实习生管理**: 实习生信息的管理
- **证书管理**: 员工证书信息的管理
- **奖惩管理**: 员工奖惩记录的管理
- **水电费管理**: 员工水电费信息的管理

## API接口说明
所有API接口均以`http://localhost:8081/api/`为前缀，主要接口包括：

### 员工管理
- `GET /api/employee` - 获取所有员工
- `GET /api/employee/{id}` - 获取指定ID的员工
- `POST /api/employee` - 添加员工
- `PUT /api/employee` - 更新员工
- `DELETE /api/employee/{id}` - 删除员工
- `GET /api/employee/search` - 搜索员工

### 用户管理
- `POST /api/login` - 用户登录
- `POST /api/logout` - 用户登出
- `GET /api/user` - 获取用户列表
- `POST /api/user` - 添加用户
- `PUT /api/user` - 更新用户
- `DELETE /api/user/{id}` - 删除用户

### 其他模块接口
请参考各Controller类中的具体实现。

## 配置说明
主要配置文件为`application.properties`，包含以下关键配置：
- 服务器端口（默认8081）
- 数据库连接信息
- MyBatis配置

## 开发建议
1. 开发前确保本地环境配置正确
2. 遵循RESTful API设计规范
3. 新增功能时保持代码风格一致性
4. 为关键业务逻辑编写单元测试

## 常见问题
1. **数据库连接失败**: 检查数据库服务是否启动，以及配置的用户名和密码是否正确
2. **端口冲突**: 可修改`application.properties`中的`server.port`配置